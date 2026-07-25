package com.example.utils

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.model.SillokArticle

object SnsShareManager {

    /**
     * Formats a Sillok article into an elegant text snippet for social sharing.
     */
    fun createShareText(article: SillokArticle): String {
        val locationInfo = if (article.locations.isNotEmpty()) {
            val mainLoc = article.locations.first()
            "\n\n📍 [관련 장소]: ${mainLoc.name} (${mainLoc.address})\n🗺️ 지도 보기: ${mainLoc.getGoogleMapsUrl()}"
        } else ""

        return """
[조선왕조실록 📜]
■ ${article.title}
■ 왕대: ${article.king} (${article.gregorianYear}년 / ${article.kingReignYear})

" ${article.excerpt} "$locationInfo

🔗 실록 공식 원문:
${article.url}

#조선왕조실록 #${article.king} #${article.gregorianYear}년 #한국사 #역사탐방
        """.trimIndent()
    }

    /**
     * Share to KakaoTalk (카카오톡 연동 공유)
     */
    fun shareToKakaoTalk(context: Context, article: SillokArticle) {
        val text = createShareText(article)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
            setPackage("com.kakao.talk")
        }

        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            // KakaoTalk not installed -> Fallback to general chooser
            Toast.makeText(context, "카카오톡 앱이 설치되어 있지 않아 일반 공유로 연결합니다.", Toast.LENGTH_SHORT).show()
            shareToGeneral(context, article)
        }
    }

    /**
     * Share to Facebook (페이스북 연동 공유)
     */
    fun shareToFacebook(context: Context, article: SillokArticle) {
        val articleUrl = article.url
        val fbAppIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, "${article.title}\n${article.url}")
            setPackage("com.facebook.katana")
        }

        try {
            context.startActivity(fbAppIntent)
        } catch (e: Exception) {
            // Facebook app not installed -> Web share dialog
            val webUrl = "https://www.facebook.com/sharer/sharer.php?u=${Uri.encode(articleUrl)}"
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(webUrl))
            try {
                context.startActivity(browserIntent)
            } catch (ex: Exception) {
                shareToGeneral(context, article)
            }
        }
    }

    /**
     * Share to Instagram (인스타그램 연동 공유)
     */
    fun shareToInstagram(context: Context, article: SillokArticle) {
        val text = createShareText(article)
        copyToClipboard(context, text)

        val instaIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
            setPackage("com.instagram.android")
        }

        try {
            Toast.makeText(context, "실록 내용이 클립보드에 복사되었습니다! 인스타그램에 붙여넣어 공유해보세요.", Toast.LENGTH_LONG).show()
            context.startActivity(instaIntent)
        } catch (e: Exception) {
            shareToGeneral(context, article)
        }
    }

    /**
     * General Share Sheet (전체 공유 chooser)
     */
    fun shareToGeneral(context: Context, article: SillokArticle) {
        val text = createShareText(article)
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "[조선왕조실록] ${article.king} - ${article.title}")
            putExtra(Intent.EXTRA_TEXT, text)
        }
        val chooser = Intent.createChooser(sendIntent, "조선왕조실록 기사 공유하기")
        context.startActivity(chooser)
    }

    /**
     * Copy share text to clipboard
     */
    fun copyToClipboard(context: Context, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("조선왕조실록", text)
        clipboard.setPrimaryClip(clip)
    }

    /**
     * Open location in external Google Maps app
     */
    fun openInGoogleMapsApp(context: Context, latitude: Double, longitude: Double, label: String) {
        val geoUri = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude($label)")
        val mapIntent = Intent(Intent.ACTION_VIEW, geoUri).apply {
            setPackage("com.google.android.apps.maps")
        }

        try {
            context.startActivity(mapIntent)
        } catch (e: Exception) {
            // Fallback to browser Google Maps URL
            val webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=$latitude,$longitude")
            val browserIntent = Intent(Intent.ACTION_VIEW, webUri)
            context.startActivity(browserIntent)
        }
    }
}
