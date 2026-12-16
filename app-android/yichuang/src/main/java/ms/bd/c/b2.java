package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.TimeZone;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class b2 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        String str2;
        int i2;
        TimeZone timeZone;
        try {
            timeZone = TimeZone.getDefault();
            str2 = timeZone.getID();
        } catch (Throwable unused) {
            str2 = null;
        }
        try {
            i2 = ((timeZone.getRawOffset() / 60) / 60) / 1000;
        } catch (Throwable unused2) {
            i2 = 0;
            return str2 + ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2cf92b", new byte[]{111}), String.class, "com.byted.broadcast.lite")) + i2;
        }
        return str2 + ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2cf92b", new byte[]{111}), String.class, "com.byted.broadcast.lite")) + i2;
    }
}
