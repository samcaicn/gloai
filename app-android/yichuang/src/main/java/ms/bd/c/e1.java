package ms.bd.c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class e1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(context.getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5479d0", new byte[]{39, 57, 74, 67, 94, 36, 34, 28, 112, 96, 48, 47}), String.class, "com.byted.broadcast.lite")), ConnectivityManager.class, "com.byted.broadcast.lite");
                Method declaredMethod = connectivityManager.getClass().getDeclaredMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2ac1b0", new byte[]{36, 102, 4, 100, 94, 51, 56, 86, 55, 79, 38, 119, 7, 74, 79, 44, 24, 78, 52, 110}), String.class, "com.byted.broadcast.lite"), new Class[0]);
                declaredMethod.setAccessible(true);
                NetworkInfo networkInfo = (NetworkInfo) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(connectivityManager, new Object[0]), NetworkInfo.class, "com.byted.broadcast.lite");
                if (networkInfo != null) {
                    Method declaredMethod2 = networkInfo.getClass().getDeclaredMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "e2f109", new byte[]{125, 35, 52, 83, 14, 39, 106, 18, 53, 109, 113}), String.class, "com.byted.broadcast.lite"), new Class[0]);
                    declaredMethod2.setAccessible(true);
                    return Boolean.valueOf(((Boolean) ZeusTransformUtils.preCheckCast(declaredMethod2.invoke(networkInfo, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                }
            } catch (Throwable unused) {
            }
        }
        return Boolean.FALSE;
    }
}
