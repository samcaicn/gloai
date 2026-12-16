package ms.bd.c;

import android.text.TextUtils;
import android.view.Display;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class r3 {
    private static r3 a;
    private long b;
    private long c;

    /* renamed from: d, reason: collision with root package name */
    private long f1785d;

    /* renamed from: e, reason: collision with root package name */
    private int f1786e = 1;

    /* renamed from: f, reason: collision with root package name */
    private long f1787f;

    /* renamed from: g, reason: collision with root package name */
    private String f1788g;
    private String h;
    private boolean i;

    private r3() {
    }

    public static Object a(Object obj, String str) {
        Field field;
        try {
            Method declaredMethod = Class.class.getDeclaredMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "61ffc6", new byte[]{32, 54, 1, 54, 89, 34, 57, 17, 37, 51, 35, 21, 28, 23, 80, 37}), String.class, "com.byted.broadcast.lite"), String.class);
            if (declaredMethod == null || (field = (Field) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(obj.getClass(), str), Field.class, "com.byted.broadcast.lite")) == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static r3 a() {
        if (a == null) {
            a = new r3();
        }
        return a;
    }

    public String a(Display[] displayArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Display display : displayArr) {
                Object a2 = a(display, (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2e987d", new byte[]{46, 72, 93, 66, 13, 97, 1, 69, 107, 99, 34, 96, 79, 98, 9, 126, 52}), String.class, "com.byted.broadcast.lite"));
                if (a2 != null && !sb.toString().contains(a2.toString())) {
                    sb.append(a2);
                    sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "feaf12", new byte[]{44}), String.class, "com.byted.broadcast.lite"));
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(int i) {
        if (this.f1786e != i) {
            this.f1787f = System.currentTimeMillis() / 1000;
        }
        this.f1786e = i;
    }

    public void a(long j) {
        this.b = j;
        this.f1788g = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7c6972", new byte[]{39, 101, 65}), String.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        this.h = str;
    }

    public void a(boolean z) {
        this.i = z;
    }

    public JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "dae4ba", new byte[]{116, 119}), String.class, "com.byted.broadcast.lite"), this.b);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "64aaa7", new byte[]{53, 34}), String.class, "com.byted.broadcast.lite"), this.c);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2d2aa6", new byte[]{39, 107}), String.class, "com.byted.broadcast.lite"), this.f1786e);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "809557", new byte[]{45, 38}), String.class, "com.byted.broadcast.lite"), this.f1787f);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "43e4f0", new byte[]{38, 48, 18}), String.class, "com.byted.broadcast.lite"), this.i ? 1 : 0);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "cce249", new byte[]{Byte.MAX_VALUE, 101}), String.class, "com.byted.broadcast.lite"), this.f1788g);
            if (!TextUtils.isEmpty(this.h)) {
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7beeea", new byte[]{54, 107}), String.class, "com.byted.broadcast.lite"), this.h);
            }
            this.f1785d = System.currentTimeMillis();
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d8e0a7", new byte[]{118, 46}), String.class, "com.byted.broadcast.lite"), this.f1785d / 1000);
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void b(long j) {
        this.c = j;
        this.f1788g = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "73e225", new byte[]{52, 52, 27, 73, 27, 39}), String.class, "com.byted.broadcast.lite");
    }

    public boolean c() {
        return this.b > 0 || this.c > 0 || this.f1787f > 0;
    }
}
