package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class PlaybackStateCompatApi21 {
    public static int getState(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getState();
    }

    public static long getPosition(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getPosition();
    }

    public static long getBufferedPosition(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getBufferedPosition();
    }

    public static float getPlaybackSpeed(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getPlaybackSpeed();
    }

    public static long getActions(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getActions();
    }

    public static CharSequence getErrorMessage(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getErrorMessage();
    }

    public static long getLastPositionUpdateTime(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getLastPositionUpdateTime();
    }

    public static List<Object> getCustomActions(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getCustomActions();
    }

    public static long getActiveQueueItemId(Object obj) {
        return ((PlaybackState) ZeusTransformUtils.preCheckCast(obj, PlaybackState.class, "com.byted.broadcast.lite")).getActiveQueueItemId();
    }

    public static Object newInstance(int i, long j, long j2, float f, long j3, CharSequence charSequence, long j4, List<Object> list, long j5) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        PlaybackState.Builder builder = new PlaybackState.Builder();
        builder.setState(i, j, f, j4);
        builder.setBufferedPosition(j2);
        builder.setActions(j3);
        builder.setErrorMessage(charSequence2);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            builder.addCustomAction((PlaybackState.CustomAction) ZeusTransformUtils.preCheckCast(it.next(), PlaybackState.CustomAction.class, "com.byted.broadcast.lite"));
        }
        builder.setActiveQueueItemId(j5);
        return builder.build();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class CustomAction {
        public static String getAction(Object obj) {
            return ((PlaybackState.CustomAction) ZeusTransformUtils.preCheckCast(obj, PlaybackState.CustomAction.class, "com.byted.broadcast.lite")).getAction();
        }

        public static CharSequence getName(Object obj) {
            return ((PlaybackState.CustomAction) ZeusTransformUtils.preCheckCast(obj, PlaybackState.CustomAction.class, "com.byted.broadcast.lite")).getName();
        }

        public static int getIcon(Object obj) {
            return ((PlaybackState.CustomAction) ZeusTransformUtils.preCheckCast(obj, PlaybackState.CustomAction.class, "com.byted.broadcast.lite")).getIcon();
        }

        public static Bundle getExtras(Object obj) {
            return ((PlaybackState.CustomAction) ZeusTransformUtils.preCheckCast(obj, PlaybackState.CustomAction.class, "com.byted.broadcast.lite")).getExtras();
        }

        public static Object newInstance(String str, CharSequence charSequence, int i, Bundle bundle) {
            PlaybackState.CustomAction.Builder builder = new PlaybackState.CustomAction.Builder(str, (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"), i);
            builder.setExtras(bundle);
            return builder.build();
        }

        private CustomAction() {
        }
    }

    private PlaybackStateCompatApi21() {
    }
}
