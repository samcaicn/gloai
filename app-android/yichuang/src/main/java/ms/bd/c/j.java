package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class j extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        try {
            Class forName = ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "49be1c", new byte[]{38, 52, 28, 95, 29, 103, 121, 25, 61, 49, 55, 52, 24, 21, 64, 97, 48, 27, 125, 36, 48, 52, 5, 16, 64, 86, 19, 54, 54, 33, 50, 52, 3, 26, 58, 117, 48, 59, 60, 59, 49, 62, 9, 5, 62, 102, 56, 14, 58, 49, 32, 41, 48, 21, 15, 100, 35, 29, 33}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            Method declaredMethod = forName.getDeclaredMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1bf6ce", new byte[]{45, 97, 7, 73, 125, 97, 28, 70, 32, 83, 51, 101, 7}), String.class, "com.byted.broadcast.lite"), new Class[0]);
            declaredMethod.setAccessible(true);
            Object newInstance = forName.newInstance();
            if (newInstance != null ? ((Boolean) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(newInstance, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false) {
                return (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "99e71b", new byte[]{38, 62, 1, 118, 29, 112, 40}), String.class, "com.byted.broadcast.lite");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
