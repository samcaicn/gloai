package ms.bd.c;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import ms.bd.c.b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class i extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        String str2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        String str3 = applicationInfo.sourceDir;
        if (str3 == null) {
            str3 = applicationInfo.publicSourceDir;
        }
        Map<Integer, String> a = b0.a(str3);
        String str4 = "";
        String str5 = (a == null || !a.containsKey(1903654775)) ? "" : (String) ZeusTransformUtils.preCheckCast(a.get(1903654775), String.class, "com.byted.broadcast.lite");
        if (str5 != null && str5.length() > 0) {
            JSONObject jSONObject = new JSONObject(str5);
            try {
                str2 = jSONObject.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "be0a5e", new byte[]{126, 98, 87, 20, 53, 103, 108, 65, 111, 54, 76, 100, 75, 20, 4, 124, 100, 72}), String.class, "com.byted.broadcast.lite"));
            } catch (JSONException unused) {
                str2 = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "66a3dd", new byte[]{124}), String.class, "com.byted.broadcast.lite"));
            try {
                str4 = jSONObject.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d74a91", new byte[]{103, 48, 75, 16, 7, 53, 98, 41, 103, 36, 124, 57, 67}), String.class, "com.byted.broadcast.lite"));
            } catch (JSONException unused2) {
            }
            sb.append(str4);
            str4 = sb.toString();
        }
        return str4.length() == 0 ? (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "058630", new byte[]{15, 56, 69, 71}), String.class, "com.byted.broadcast.lite") : str4;
    }
}
