package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.SillokArticle
import com.example.ui.theme.*
import com.example.utils.SnsShareManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SnsShareDialog(
    article: SillokArticle,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = DarkSurface,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = null,
                        tint = AccentBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "SNS로 내보내기 & 공유",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        fontFamily = FontFamily.Serif
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "닫기", tint = TextPrimary)
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "'${article.title}' 기사를 SNS로 공유해보세요.",
                fontSize = 12.sp,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- SNS Sharing Target Options ---

            // 1. KakaoTalk (카카오톡)
            SnsShareItem(
                iconText = "톡",
                iconBgColor = Color(0xFFFEE500),
                iconTextColor = Color(0xFF000000),
                title = "카카오톡 (KakaoTalk)",
                description = "카카오톡 친구 및 채팅방으로 실록 기사 발송",
                onClick = {
                    SnsShareManager.shareToKakaoTalk(context, article)
                    onDismiss()
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 2. Facebook (페이스북)
            SnsShareItem(
                iconText = "f",
                iconBgColor = Color(0xFF1877F2),
                iconTextColor = Color.White,
                title = "페이스북 (Facebook)",
                description = "페이스북 피드 및 게시물에 실록 링크 공유",
                onClick = {
                    SnsShareManager.shareToFacebook(context, article)
                    onDismiss()
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 3. Instagram (인스타그램)
            SnsShareItem(
                iconText = "인스타",
                iconBrush = Brush.linearGradient(
                    colors = listOf(Color(0xFF833AB4), Color(0xFFFD1D1D), Color(0xFFFCB045))
                ),
                iconTextColor = Color.White,
                title = "인스타그램 (Instagram)",
                description = "실록 내용 복사 및 인스타그램 스토어/피드 연결",
                onClick = {
                    SnsShareManager.shareToInstagram(context, article)
                    onDismiss()
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 4. General Share (기타 앱 / 메시지 / 커뮤니티)
            SnsShareItem(
                iconText = "공유",
                iconBgColor = AccentBlue,
                iconTextColor = OnAccentBlue,
                title = "기타 앱 & 메시지 공유",
                description = "안드로이드 기본 시스템 공유창 열기",
                onClick = {
                    SnsShareManager.shareToGeneral(context, article)
                    onDismiss()
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 5. Copy Text to Clipboard
            SnsShareItem(
                iconText = "복사",
                iconBgColor = JoseonGold,
                iconTextColor = DarkBackground,
                title = "클립보드에 텍스트 복사",
                description = "전체 내용 및 구글맵 링크를 클립보드에 복사",
                onClick = {
                    val shareText = SnsShareManager.createShareText(article)
                    SnsShareManager.copyToClipboard(context, shareText)
                    android.widget.Toast.makeText(context, "실록 기사 내용이 클립보드에 복사되었습니다!", android.widget.Toast.LENGTH_SHORT).show()
                    onDismiss()
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SnsShareItem(
    iconText: String,
    iconBgColor: Color = Color.Gray,
    iconBrush: Brush? = null,
    iconTextColor: Color = Color.White,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(10.dp),
        color = DarkBackground,
        border = androidx.compose.foundation.BorderStroke(1.dp, DarkBorder)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .then(
                        if (iconBrush != null) Modifier.background(iconBrush)
                        else Modifier.background(iconBgColor)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = iconText,
                    color = iconTextColor,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = description,
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }
        }
    }
}
