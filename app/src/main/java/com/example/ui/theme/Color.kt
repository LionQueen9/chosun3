package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Elegant Dark Palette (조선왕조 실록 엘레강트 다크 테마)
val DarkBackground = Color(0xFF1A1C1E)        // 메인 어두운 배경색 (#1A1C1E)
val DarkSurface = Color(0xFF2F3033)           // 카드 및 표면 색상 (#2F3033)
val DarkSurfaceVariant = Color(0xFF384954)    // 강조 카드 / 슬레이트 색상 (#384954)
val DarkBorder = Color(0xFF45474F)            // 카드 은은한 테두리 (#45474F)
val DarkBorderVariant = Color(0xFF4F5B66)     // 강조 테두리 (#4F5B66)

val AccentBlue = Color(0xFFD1E4FF)            // 파스텔 로열 블루 하이라이트 (#D1E4FF)
val OnAccentBlue = Color(0xFF003355)          // 블루 태그 내부 텍스트 (#003355)

val TextPrimary = Color(0xFFE2E2E6)           // 주 텍스트 색상 (#E2E2E6)
val TextSecondary = Color(0xFFC4C6CF)         // 보조 텍스트 색상 (#C4C6CF)
val TextMuted = Color(0xFF909094)             // 흐린 텍스트 색상 (#909094)

val JoseonRedPrimary = AccentBlue             // 메인 포인트 액센트 (Elegant Dark Soft Blue #D1E4FF)
val JoseonRedSecondary = Color(0xFFFFB4AB)    // 로열 단청 서브 액센트 (#FFB4AB)
val JoseonGold = Color(0xFFE5C17C)            // 왕실 황금색 (#E5C17C)
val JoseonGoldDark = Color(0xFF4F5B66)        // 테두리 겸용 놋쇠색

val HanjiBackground = DarkBackground          // 호환성을 위한 엘레강트 다크 배경
val HanjiSurface = DarkSurface                // 호환성을 위한 표면색
val HanjiCardBorder = DarkBorder              // 호환성을 위한 테두리색

val JoseonInk = TextPrimary                   // 주 텍스트
val JoseonInkSecondary = TextSecondary        // 보조 텍스트
val JoseonBadgeBg = DarkSurfaceVariant        // 태그 배경
