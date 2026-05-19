# Namma Pustaka ProGuard Rules
-keep class com.nammapustaka.data.db.entities.** { *; }
-keep class com.nammapustaka.data.db.dao.** { *; }
-keepattributes *Annotation*
-dontwarn okhttp3.**
-dontwarn okio.**
