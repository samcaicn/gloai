package ms.bd.c;

import android.os.Build;
import android.util.Base64;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g2 {
    private static final String a = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "6ca1ff", new byte[]{51}), String.class, "com.byted.broadcast.lite");
    private static final String b = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "f88bc2", new byte[]{101}), String.class, "com.byted.broadcast.lite");
    private static final String c = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "d0559a", new byte[]{102}), String.class, "com.byted.broadcast.lite");

    /* renamed from: d, reason: collision with root package name */
    private static final String f1776d = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "500474", new byte[]{34}), String.class, "com.byted.broadcast.lite");

    /* renamed from: e, reason: collision with root package name */
    private static final String f1777e = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "0aab4f", new byte[]{34}), String.class, "com.byted.broadcast.lite");

    /* renamed from: f, reason: collision with root package name */
    private int f1778f;

    /* renamed from: g, reason: collision with root package name */
    private String f1779g;
    private String h;
    private Throwable i;

    public g2(int i, String str, String str2) {
        this(i, str, str2, null);
    }

    private g2(int i, String str, String str2, Throwable th) {
        this.f1778f = i;
        this.f1779g = str;
        this.h = str2;
        this.i = th;
    }

    public static g2 a(int i) {
        return new g2(i, "", "", null);
    }

    public static g2 a(int i, Throwable th) {
        return new g2(i, "", "", th);
    }

    public String[] a() {
        String str;
        String[] strArr = new String[2];
        int i = 0;
        strArr[0] = String.valueOf(this.f1778f);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(a, System.currentTimeMillis());
            jSONObject.put(b, this.f1778f);
            if (this.i != null) {
                String str2 = c;
                StringBuilder sb = new StringBuilder();
                sb.append(this.i.getMessage());
                StackTraceElement[] stackTrace = this.i.getStackTrace();
                int length = stackTrace.length;
                int i2 = 0;
                while (i < length) {
                    StackTraceElement stackTraceElement = stackTrace[i];
                    int i3 = i2 + 1;
                    if (i2 >= 3) {
                        break;
                    }
                    sb.append("\n");
                    sb.append(stackTraceElement.toString());
                    i++;
                    i2 = i3;
                }
                jSONObject.put(str2, sb.toString());
            } else {
                jSONObject.put(f1776d, this.f1779g);
                jSONObject.put(f1777e, this.h);
            }
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT >= 19) {
            str = Base64.encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 2);
            strArr[1] = str;
            return strArr;
        }
        str = "";
        strArr[1] = str;
        return strArr;
    }
}
