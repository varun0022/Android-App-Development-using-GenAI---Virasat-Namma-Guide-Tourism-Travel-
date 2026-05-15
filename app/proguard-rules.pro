# Room components
-keepclassmembers class * extends androidx.room.RoomDatabase {
    <init>(...);
}
-keep class * extends androidx.room.Entity
-keep class * extends androidx.room.Dao

# ML Kit Barcode Scanning
-keep class com.google.mlkit.vision.barcode.** { *; }
-keep class com.google.android.gms.internal.ml.** { *; }

# Gson
-keep class com.google.gson.** { *; }
-keep class com.virasat.namma.data.model.** { *; }

# Dagger Hilt
-keep class dagger.hilt.** { *; }
-keep class com.virasat.namma.di.** { *; }
