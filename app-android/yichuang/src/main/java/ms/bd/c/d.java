package ms.bd.c;

import android.content.Context;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class d extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        try {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), MainDexIgnore.IGNORE_METHODS_STATIC).metaData.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1aca02", new byte[]{19, 80, 47, 35, 42, 23, 1, 105, 29, 31, 31, 77, 49, 56, 42}), String.class, "com.byted.broadcast.lite"));
        } catch (Throwable unused) {
            return "";
        }
    }
}
