package ms.bd.c;

import android.text.TextUtils;
import com.bytedance.mobsec.metasec.ml.MSConfig;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class n {
    private static final n a = new n();
    private static boolean b;
    private MSConfig.Builder.c c;

    public static n a() {
        return a;
    }

    public void a(MSConfig.Builder.c cVar) {
        this.c = (MSConfig.Builder.c) ZeusTransformUtils.wrapperContextForParams(cVar, MSConfig.Builder.c.class, "com.byted.broadcast.lite");
    }

    public String b() {
        MSConfig.Builder.c cVar = this.c;
        if (cVar == null || b) {
            return null;
        }
        try {
            b = true;
            String a2 = cVar.a();
            if (TextUtils.isEmpty(a2) || a2.trim().length() <= 3) {
                return null;
            }
            return a2.contains((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "e2c31d", new byte[]{119, 63, 30, 83, 11, 125, 114}), String.class, "com.byted.broadcast.lite")) ? new JSONObject(a2).getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "fba86c", new byte[]{116, 111, 28, 88, 12, 122, 113}), String.class, "com.byted.broadcast.lite")) : a2.trim();
        } catch (Exception unused) {
            return null;
        }
    }
}
