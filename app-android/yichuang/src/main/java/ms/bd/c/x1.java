package ms.bd.c;

import android.content.Context;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class x1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        double d2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        try {
            Class forName = ZeusTransformUtils.forName(new String(d0.a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7e18df", new byte[]{112, 52, 20, 74, 13, 117, 102, 65, 54, 57, 112, 98, 20, 24, 12, 35, 98, 66, 54, 49, 112, 51, 16, 73, 13, 40, 98, 65, 55, 60, 112, 50, 21, 30, 13, 116, 98, 21, 54, 107, 116, 98, 20, 74, 12, 34, 102, 65, 53, 56, 112, 97, 21, 27, 13, 36, 99, 22, 53, 56, 113, 53, 20, 74, 13, 39, 98, 29, 54, 107, 112, 50}), String.class, "com.byted.broadcast.lite"))), "com.byted.broadcast.lite");
            Object newInstance = forName.getConstructor(Context.class).newInstance(context);
            Method declaredMethod = forName.getDeclaredMethod(new String(d0.a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0599e5", new byte[]{119, 96, 28, 24, 13, 118, 103, 69, 63, 63, 119, 98, 29, 31, 12, 115, 101, 67, 62, 60, 116, 103, 28, 75, 13, 117, 101, 65, 63, 59}), String.class, "com.byted.broadcast.lite"))), String.class);
            declaredMethod.setAccessible(true);
            Object[] objArr = new Object[1];
            objArr[0] = new String(d0.a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "62b5f6", new byte[]{113, 98, 71, 16, 14, 117, 98, 71, 101, 48, 112, 98, 70, 24, 11, 36, 99, 64, 101, 52, 112, 96, 71, 16, 15, 114, 99, 74, 100, 49, 112, 105}), String.class, "com.byted.broadcast.lite")));
            d2 = ((Double) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(newInstance, objArr), Double.class, "com.byted.broadcast.lite")).doubleValue();
        } catch (Throwable unused) {
            d2 = 0.0d;
        }
        return Integer.toString((int) d2);
    }
}
