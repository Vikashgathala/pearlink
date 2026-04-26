-optimizationpasses 5
-dontusemixedcaseclassnames
-dontskipnonpubliclibraryclasses
-verbose

# gRPC
-keep class io.grpc.** { *; }
-keep class com.google.protobuf.** { *; }
-keepclassmembers class * extends com.google.protobuf.GeneratedMessageLite { *; }

# Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }

# Trilead SSH
-keep class com.trilead.ssh2.** { *; }

# WireGuard
-keep class com.wireguard.** { *; }

# ML Kit
-keep class com.google.mlkit.** { *; }

# Lottie
-keep class com.airbnb.lottie.** { *; }

# Proto generated classes
-keep class com.pearlink.app.proto.** { *; }

# Coroutines
-keepclassmembers class kotlinx.coroutines.** { *; }
-keepclassmembernames class kotlinx.** { volatile <fields>; }

# Keep data classes
-keep class com.pearlink.app.data.model.** { *; }
