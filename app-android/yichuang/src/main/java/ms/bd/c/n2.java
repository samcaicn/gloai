package ms.bd.c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class n2 {
    private final a a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(String str);
    }

    public n2(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            Class forName = ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "36469c", new byte[]{35, 58, 67, 80, 9, 125, 52, 89, 106, 117, 108, 7, 94, 81, 18, 113, 61, 39, 119, 105, 50, 49, 85, 86, 15, 113, 35}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            Method method = forName.getMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "4a363f", new byte[]{34, 102, 84}), String.class, "com.byted.broadcast.lite"), String.class, String.class);
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "ac0360", new byte[]{101, 111, 72, 73, 6, 48, 108}), String.class, "com.byted.broadcast.lite");
            return (String) ZeusTransformUtils.preCheckCast(method.invoke(forName, objArr), String.class, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(n2 n2Var) {
        n2Var.getClass();
        return Build.MANUFACTURER.toUpperCase();
    }

    public boolean a() {
        String a2 = a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "c1072b", new byte[]{96, 60, 13, 65, 24, 124, 108, 20, 47, 97, 96, 54, 70, 78, 8, 59, 108, 17, 99, 98, 126}), String.class, "com.byted.broadcast.lite"));
        return !TextUtils.isEmpty(a2) && a2.equalsIgnoreCase((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "fd0b22", new byte[]{81, 84, 102, 51, 32, 0, 74, 118}), String.class, "com.byted.broadcast.lite"));
    }

    public boolean b() {
        String a2 = a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d7a695", new byte[]{103, 58, 92, 81, 21, 55, 110, 88, 32, 116, 122, 49, 7, 65, 18}), String.class, "com.byted.broadcast.lite"));
        return (TextUtils.isEmpty(a2) || a2.equalsIgnoreCase((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "4279d2", new byte[]{48, 62, 79, 67, 84, 50, 57}), String.class, "com.byted.broadcast.lite"))) ? false : true;
    }

    public void a(Context context) {
        new Thread(new m2(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"))).start();
    }
}
