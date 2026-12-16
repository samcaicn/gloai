package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class t1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) {
        try {
            return (String) ZeusTransformUtils.preCheckCast(m.a().a(str) ? l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "45e570", new byte[]{116}) : l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "280587", new byte[]{115}), String.class, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            return (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a5ab87", new byte[]{33}), String.class, "com.byted.broadcast.lite");
        }
    }
}
