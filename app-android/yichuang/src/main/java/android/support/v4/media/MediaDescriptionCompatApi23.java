package android.support.v4.media;

import android.media.MediaDescription;
import android.net.Uri;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaDescriptionCompatApi23 {
    public static Uri getMediaUri(Object obj) {
        return ((MediaDescription) ZeusTransformUtils.preCheckCast(obj, MediaDescription.class, "com.byted.broadcast.lite")).getMediaUri();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class Builder {
        public static void setMediaUri(Object obj, Uri uri) {
            ((MediaDescription.Builder) ZeusTransformUtils.preCheckCast(obj, MediaDescription.Builder.class, "com.byted.broadcast.lite")).setMediaUri(uri);
        }

        private Builder() {
        }
    }

    private MediaDescriptionCompatApi23() {
    }
}
