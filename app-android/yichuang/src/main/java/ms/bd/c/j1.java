package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class j1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        try {
            Method method = ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5b8bac", new byte[]{39, 111, 70, 88, 92, 109, 34, 70, 109, 51, 42, 99, 78, 88, 83, 123, 52, 80, 108, 49, 106, 115, 78, 24, 77, 123, 36, 13, 100, 62, 106, 77, 120, 52}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "90bd52", new byte[]{41}), String.class, "com.byted.broadcast.lite"), new Class[0]);
            if (method != null) {
                return (Long) ZeusTransformUtils.preCheckCast(method.invoke(null, new Object[0]), Long.class, "com.byted.broadcast.lite");
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
