package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.os.Parcel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaMetadataCompatApi21 {
    public static Set<String> keySet(Object obj) {
        return ((MediaMetadata) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.class, "com.byted.broadcast.lite")).keySet();
    }

    public static Bitmap getBitmap(Object obj, String str) {
        return ((MediaMetadata) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.class, "com.byted.broadcast.lite")).getBitmap(str);
    }

    public static long getLong(Object obj, String str) {
        return ((MediaMetadata) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.class, "com.byted.broadcast.lite")).getLong(str);
    }

    public static Object getRating(Object obj, String str) {
        return ((MediaMetadata) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.class, "com.byted.broadcast.lite")).getRating(str);
    }

    public static CharSequence getText(Object obj, String str) {
        return ((MediaMetadata) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.class, "com.byted.broadcast.lite")).getText(str);
    }

    public static void writeToParcel(Object obj, Parcel parcel, int i) {
        ((MediaMetadata) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.class, "com.byted.broadcast.lite")).writeToParcel(parcel, i);
    }

    public static Object createFromParcel(Parcel parcel) {
        return MediaMetadata.CREATOR.createFromParcel(parcel);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Builder {
        public static Object newInstance() {
            return new MediaMetadata.Builder();
        }

        public static void putBitmap(Object obj, String str, Bitmap bitmap) {
            ((MediaMetadata.Builder) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.Builder.class, "com.byted.broadcast.lite")).putBitmap(str, bitmap);
        }

        public static void putLong(Object obj, String str, long j) {
            ((MediaMetadata.Builder) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.Builder.class, "com.byted.broadcast.lite")).putLong(str, j);
        }

        public static void putRating(Object obj, String str, Object obj2) {
            ((MediaMetadata.Builder) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.Builder.class, "com.byted.broadcast.lite")).putRating(str, (Rating) ZeusTransformUtils.preCheckCast(obj2, Rating.class, "com.byted.broadcast.lite"));
        }

        public static void putText(Object obj, String str, CharSequence charSequence) {
            ((MediaMetadata.Builder) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.Builder.class, "com.byted.broadcast.lite")).putText(str, (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
        }

        public static void putString(Object obj, String str, String str2) {
            ((MediaMetadata.Builder) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.Builder.class, "com.byted.broadcast.lite")).putString(str, str2);
        }

        public static Object build(Object obj) {
            return ((MediaMetadata.Builder) ZeusTransformUtils.preCheckCast(obj, MediaMetadata.Builder.class, "com.byted.broadcast.lite")).build();
        }

        private Builder() {
        }
    }

    private MediaMetadataCompatApi21() {
    }
}
