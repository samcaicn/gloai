package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaDescriptionCompatApi21 {
    public static String getMediaId(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getMediaId();
    }

    public static CharSequence getTitle(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getTitle();
    }

    public static CharSequence getSubtitle(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getSubtitle();
    }

    public static CharSequence getDescription(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getDescription();
    }

    public static Bitmap getIconBitmap(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getIconBitmap();
    }

    public static Uri getIconUri(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getIconUri();
    }

    public static Bundle getExtras(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getExtras();
    }

    public static void writeToParcel(Object obj, Parcel parcel, int i) {
        ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).writeToParcel(parcel, i);
    }

    public static Object fromParcel(Parcel parcel) {
        return MediaDescription.CREATOR.createFromParcel(parcel);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class Builder {
        public static Object newInstance() {
            return new MediaDescription.Builder();
        }

        public static void setMediaId(Object obj, String str) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setMediaId(str);
        }

        public static void setTitle(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setTitle((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
        }

        public static void setSubtitle(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setSubtitle((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
        }

        public static void setDescription(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setDescription((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
        }

        public static void setIconBitmap(Object obj, Bitmap bitmap) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setIconBitmap(bitmap);
        }

        public static void setIconUri(Object obj, Uri uri) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setIconUri(uri);
        }

        public static void setExtras(Object obj, Bundle bundle) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setExtras(bundle);
        }

        public static Object build(Object obj) {
            return ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).build();
        }

        private Builder() {
        }
    }

    private MediaDescriptionCompatApi21() {
    }
}
