package android.support.v4.media.session;

import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaControllerCompatApi24 {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class TransportControls {
        public static void prepare(Object obj) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).prepare();
        }

        public static void prepareFromMediaId(Object obj, String str, Bundle bundle) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).prepareFromMediaId(str, bundle);
        }

        public static void prepareFromSearch(Object obj, String str, Bundle bundle) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).prepareFromSearch(str, bundle);
        }

        public static void prepareFromUri(Object obj, Uri uri, Bundle bundle) {
            ((MediaController.TransportControls) ZeusTransformUtils.preCheckCast(obj, MediaController.TransportControls.class, "com.byted.broadcast.lite")).prepareFromUri(uri, bundle);
        }

        private TransportControls() {
        }
    }

    private MediaControllerCompatApi24() {
    }
}
