package ms.bd.c;

import android.text.TextUtils;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class i1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        Object a;
        if (c3.c() != 1) {
            a = l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "b1ffa7", new byte[]{35});
        } else {
            try {
                d0.a();
            } catch (Throwable unused) {
            }
            if (!TextUtils.isEmpty(null)) {
                throw null;
            }
            a = l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "35ab98", new byte[]{114});
        }
        return (String) ZeusTransformUtils.preCheckCast(a, String.class, "com.byted.broadcast.lite");
    }
}
