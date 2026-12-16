package android.support.v4.media.session;

import android.media.session.MediaSession;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaSessionCompatApi22 {
    public static void setRatingType(Object obj, int i) {
        ((MediaSession) ZeusTransformUtils.preCheckCast(obj, MediaSession.class, "com.byted.broadcast.lite")).setRatingType(i);
    }

    private MediaSessionCompatApi22() {
    }
}
