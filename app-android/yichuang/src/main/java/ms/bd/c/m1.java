package ms.bd.c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class m1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "01d82c", new byte[]{34, 60, 25, 66, 8, 119, 39, 25, 35, 97, 53, 42}), String.class, "com.byted.broadcast.lite")), ConnectivityManager.class, "com.byted.broadcast.lite");
                return (String) ZeusTransformUtils.preCheckCast(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).hasTransport(4) ? l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f8f489", new byte[]{38}) : l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7d5b82", new byte[]{118}), String.class, "com.byted.broadcast.lite");
            } catch (Throwable unused) {
            }
        }
        return (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "32427e", new byte[]{114}), String.class, "com.byted.broadcast.lite");
    }
}
