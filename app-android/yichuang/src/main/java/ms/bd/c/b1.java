package ms.bd.c;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class b1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        String str2 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        String[] split = str.split((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1ebb2e", new byte[]{28, 123}), String.class, "com.byted.broadcast.lite"));
        String str3 = split[0];
        String str4 = split[1];
        SharedPreferences.Editor edit = context.getSharedPreferences(str3, 0).edit();
        edit.putString(str4, str2);
        edit.commit();
        return null;
    }
}
