package ms.bd.c;

import android.content.Context;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class h0 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        String str2;
        try {
            Locale locale = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getConfiguration().locale;
            String language = locale.getLanguage();
            String country = locale.getCountry();
            StringBuilder sb = new StringBuilder();
            sb.append(language);
            sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a31b8f", new byte[]{79}), String.class, "com.byted.broadcast.lite"));
            sb.append(country);
            str2 = sb.toString();
        } catch (Throwable unused) {
            str2 = null;
        }
        return o3.a(str2);
    }
}
