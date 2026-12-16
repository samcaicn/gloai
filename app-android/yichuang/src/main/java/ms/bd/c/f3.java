package ms.bd.c;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f3 {
    public static int a(Context context) {
        try {
            return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(b(), HashMap.class, "com.byted.broadcast.lite");
            Iterator it = hashMap.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                jSONObject.put(str, hashMap.get(str));
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1a68b7", new byte[]{59, 126}), String.class, "com.byted.broadcast.lite");
        }
    }

    private static int b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        PowerManager powerManager = (PowerManager) ZeusTransformUtils.preCheckCast(context2.getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "62cf91", new byte[]{55, 63, 7, 23, 20}), String.class, "com.byted.broadcast.lite")), PowerManager.class, "com.byted.broadcast.lite");
        if (powerManager == null) {
            return 0;
        }
        if (!(Build.VERSION.SDK_INT >= 20 ? powerManager.isInteractive() : powerManager.isScreenOn())) {
            return 1;
        }
        KeyguardManager keyguardManager = (KeyguardManager) ZeusTransformUtils.preCheckCast(context2.getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1b1099", new byte[]{43, 101, 91, 67, 19, 47, 32, 71}), String.class, "com.byted.broadcast.lite")), KeyguardManager.class, "com.byted.broadcast.lite");
        if (keyguardManager == null) {
            return 0;
        }
        return keyguardManager.inKeyguardRestrictedInputMode() ? 2 : 3;
    }

    private static Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "6fcebd", new byte[]{118}), String.class, "com.byted.broadcast.lite"), Build.MODEL);
        hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "410a8e", new byte[]{119}), String.class, "com.byted.broadcast.lite"), Build.BRAND);
        hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "9358c1", new byte[]{123}), String.class, "com.byted.broadcast.lite"), Build.BOARD);
        hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "14311d", new byte[]{116}), String.class, "com.byted.broadcast.lite"), Build.VERSION.RELEASE);
        hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5cbbbc", new byte[]{113}), String.class, "com.byted.broadcast.lite"), Build.DISPLAY);
        hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1ea0a1", new byte[]{118}), String.class, "com.byted.broadcast.lite"), Build.HARDWARE);
        hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "898b3b", new byte[]{126}), String.class, "com.byted.broadcast.lite"), Build.FINGERPRINT);
        return hashMap;
    }
}
