package com.thmanyah.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.thmanyah.R

val IbmPlexSansArabicFont = FontFamily(
    Font(R.font.ibm_plex_sans_arabic_bold, weight = FontWeight.Bold),
    Font(R.font.ibm_plex_sans_arabic_semibold, weight = FontWeight.SemiBold),
    Font(R.font.ibm_plex_sans_arabic_medium, weight = FontWeight.Medium),
    Font(R.font.ibm_plex_sans_arabic_regular, weight = FontWeight.Normal),
    Font(R.font.ibm_plex_sans_arabic_light, weight = FontWeight.Light),
    Font(R.font.ibm_plex_sans_arabic_extralight, weight = FontWeight.ExtraLight),
    Font(R.font.ibm_plex_sans_arabic_thin, weight = FontWeight.Thin),
)


// Set of Material typography styles to start with
val Typography = Typography().run {
    copy(
        bodyLarge = bodyLarge.copy(fontFamily = IbmPlexSansArabicFont),
        bodyMedium = bodyMedium.copy(fontFamily = IbmPlexSansArabicFont),
        bodySmall = bodySmall.copy(fontFamily = IbmPlexSansArabicFont),
        displayLarge = displayLarge.copy(fontFamily = IbmPlexSansArabicFont),
        displayMedium = displayMedium.copy(fontFamily = IbmPlexSansArabicFont),
        displaySmall = displaySmall.copy(fontFamily = IbmPlexSansArabicFont),
        headlineLarge = headlineLarge.copy(fontFamily = IbmPlexSansArabicFont),
        headlineMedium = headlineMedium.copy(fontFamily = IbmPlexSansArabicFont),
        headlineSmall = headlineSmall.copy(fontFamily = IbmPlexSansArabicFont),
        labelLarge = labelLarge.copy(fontFamily = IbmPlexSansArabicFont),
        labelMedium = labelMedium.copy(fontFamily = IbmPlexSansArabicFont),
        labelSmall = labelSmall.copy(fontFamily = IbmPlexSansArabicFont),
        titleLarge = titleLarge.copy(fontFamily = IbmPlexSansArabicFont),
        titleMedium = titleMedium.copy(fontFamily = IbmPlexSansArabicFont),
        titleSmall = titleSmall.copy(fontFamily = IbmPlexSansArabicFont),
    )
}