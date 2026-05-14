# Retrofit / Moshi
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn okhttp3.**
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }

# Firebase
-keepclassmembers class * {
  @com.google.firebase.** *;
}
