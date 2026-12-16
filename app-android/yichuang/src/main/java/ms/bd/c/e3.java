package ms.bd.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e3 {

    /* renamed from: d, reason: collision with root package name */
    private static e3 f1768d;

    /* renamed from: f, reason: collision with root package name */
    private SharedPreferences f1770f;

    /* renamed from: g, reason: collision with root package name */
    private List<a> f1771g;
    public static final String a = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "eac517", new byte[]{59, 96, 17, 81, 26, 35, 110, 65, 125, 115, 113, 113, 25, 71, 23}), String.class, "com.byted.broadcast.lite");
    public static final String b = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "8676d1", new byte[]{102, 36, 69, 81, 72, 54, 52, 5, 114, 41, 36, 59, 70, 75, 87, 35, 116, 26, 105, 100, 32, 56, 65, 125, 88, 39, 41, 19, 89, 106, 38, 51, 77, 76, 20}), String.class, "com.byted.broadcast.lite");
    public static final String c = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "653ca4", new byte[]{104, 39, 65, 4, 77, 51, 58, 6, 118, 124, 42, 56, 66, 30, 82, 38, 122, 7, 111, 32, 24, 59, 79, 16, 87, 45, 122}), String.class, "com.byted.broadcast.lite");

    /* renamed from: e, reason: collision with root package name */
    private static final String f1769e = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "74173d", new byte[]{52, 51, 69, 70, 20, 76, 57, 26, 100, 98, 25, 58, 75, 80, 24}), String.class, "com.byted.broadcast.lite");

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private String a;
        private String b;

        private a() {
            throw new RuntimeException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f64601", new byte[]{94, 58, 79, 75, 13, 47, 113, 18, 97, 39}), String.class, "com.byted.broadcast.lite"));
        }

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    private e3(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f1771g = new ArrayList(10);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
        this.f1770f = defaultSharedPreferences;
        a(defaultSharedPreferences.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a4a0f4", new byte[]{98, 51, 21, 65, 65, 28, 111, 26, 52, 101, 79, 58, 27, 87, 77}), String.class, "com.byted.broadcast.lite"), ""), false);
        if (this.f1771g.size() < 1) {
            Object a2 = b.a(33554445, 3, 0L, null, null);
            Object a3 = b.a(33554445, 2, 0L, null, null);
            Object a4 = b.a(33554445, 1, 0L, null, null);
            if (a2 != null && ((Integer) ZeusTransformUtils.preCheckCast(a2, Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
                this.f1771g.add(new a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0fa19c", new byte[]{110, 103, 19, 85, 18, 119, 59, 70, Byte.MAX_VALUE, 119, 36, 118, 27, 67, 31}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f2bebf", new byte[]{100, 41, 31, 18}), String.class, "com.byted.broadcast.lite")));
            }
            if (a3 != null && ((Integer) ZeusTransformUtils.preCheckCast(a3, Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                this.f1771g.add(new a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2655e9", new byte[]{108, 36, 71, 82, 73, 62, 62, 5, 112, 42, 46, 59, 68, 72, 86, 43, 126, 26, 107, 103, 42, 56, 67, 126, 89, 47, 35, 19, 91, 105, 44, 51, 79, 79, 21}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d52c4b", new byte[]{102, 46, 79, 20}), String.class, "com.byted.broadcast.lite")));
            }
            if (a4 == null || ((Integer) ZeusTransformUtils.preCheckCast(a4, Integer.class, "com.byted.broadcast.lite")).intValue() != 1) {
                return;
            }
            this.f1771g.add(new a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "6d846b", new byte[]{104, 118, 74, 83, 26, 101, 58, 87, 125, 43, 42, 105, 73, 73, 5, 112, 122, 86, 100, 119, 24, 106, 68, 71, 0, 123, 122}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "fac479", new byte[]{100, 122, 30, 67}), String.class, "com.byted.broadcast.lite")));
        }
    }

    public static synchronized e3 a(Context context) {
        e3 e3Var;
        synchronized (e3.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (f1768d == null) {
                f1768d = new e3(context2);
            }
            e3Var = f1768d;
        }
        return e3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078 A[Catch: all -> 0x00c9, TryCatch #0 {, blocks: (B:9:0x000e, B:11:0x0018, B:15:0x002c, B:17:0x003a, B:20:0x004d, B:22:0x005b, B:25:0x006c, B:26:0x0072, B:28:0x0078, B:32:0x0095, B:36:0x00a4, B:40:0x00b3), top: B:8:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized ms.bd.c.e3.a a(java.lang.String r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            r0 = 0
            if (r12 != 0) goto L6
            monitor-exit(r11)
            return r0
        L6:
            r1 = 33554445(0x200000d, float:9.403969E-38)
            r2 = 3
            r3 = 0
            r5 = 0
            r6 = 0
            int r7 = ms.bd.c.b.a     // Catch: java.lang.Throwable -> Lc9
            java.lang.Object r1 = ms.bd.c.l.a(r1, r2, r3, r5, r6)     // Catch: java.lang.Throwable -> Lc9
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2b
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r5)     // Catch: java.lang.Throwable -> Lc9
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> Lc9
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> Lc9
            if (r1 == 0) goto L29
            goto L2b
        L29:
            r1 = 0
            goto L2c
        L2b:
            r1 = 1
        L2c:
            r4 = 33554445(0x200000d, float:9.403969E-38)
            r5 = 2
            r6 = 0
            r8 = 0
            r9 = 0
            java.lang.Object r4 = ms.bd.c.l.a(r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> Lc9
            if (r4 == 0) goto L4c
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            java.lang.String r6 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r6)     // Catch: java.lang.Throwable -> Lc9
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> Lc9
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> Lc9
            if (r4 != r3) goto L4c
            r4 = 1
            goto L4d
        L4c:
            r4 = 0
        L4d:
            r5 = 33554445(0x200000d, float:9.403969E-38)
            r6 = 1
            r7 = 0
            r9 = 0
            r10 = 0
            java.lang.Object r5 = ms.bd.c.l.a(r5, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> Lc9
            if (r5 == 0) goto L6c
            java.lang.Class<java.lang.Integer> r6 = java.lang.Integer.class
            java.lang.String r7 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r7)     // Catch: java.lang.Throwable -> Lc9
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Throwable -> Lc9
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> Lc9
            if (r5 != r3) goto L6c
            r2 = 1
        L6c:
            java.util.List<ms.bd.c.e3$a> r3 = r11.f1771g     // Catch: java.lang.Throwable -> Lc9
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> Lc9
        L72:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> Lc9
            if (r5 == 0) goto Lc7
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> Lc9
            java.lang.Class<ms.bd.c.e3$a> r6 = ms.bd.c.e3.a.class
            java.lang.String r7 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r7)     // Catch: java.lang.Throwable -> Lc9
            ms.bd.c.e3$a r5 = (ms.bd.c.e3.a) r5     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r6 = r5.a()     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r7 = ms.bd.c.e3.c     // Catch: java.lang.Throwable -> Lc9
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> Lc9
            if (r6 == 0) goto L95
            if (r2 != 0) goto L95
            goto L72
        L95:
            java.lang.String r6 = r5.a()     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r7 = ms.bd.c.e3.b     // Catch: java.lang.Throwable -> Lc9
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> Lc9
            if (r6 == 0) goto La4
            if (r4 != 0) goto La4
            goto L72
        La4:
            java.lang.String r6 = r5.a()     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r7 = ms.bd.c.e3.a     // Catch: java.lang.Throwable -> Lc9
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> Lc9
            if (r6 == 0) goto Lb3
            if (r1 != 0) goto Lb3
            goto L72
        Lb3:
            java.lang.String r6 = r5.a()     // Catch: java.lang.Throwable -> Lc9
            java.util.regex.Pattern r6 = java.util.regex.Pattern.compile(r6)     // Catch: java.lang.Throwable -> Lc9
            java.util.regex.Matcher r6 = r6.matcher(r12)     // Catch: java.lang.Throwable -> Lc9
            boolean r6 = r6.find()     // Catch: java.lang.Throwable -> Lc9
            if (r6 == 0) goto L72
            monitor-exit(r11)
            return r5
        Lc7:
            monitor-exit(r11)
            return r0
        Lc9:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.e3.a(java.lang.String):ms.bd.c.e3$a");
    }

    public synchronized void a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList(20);
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "dde498", new byte[]{99, 99, 4, 83, 15, 32, 105}), String.class, "com.byted.broadcast.lite"));
        String string2 = jSONObject.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "3cf6c6", new byte[]{48, 116, 25, 71, 79}), String.class, "com.byted.broadcast.lite"));
        if (((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "77415f", new byte[]{119}), String.class, "com.byted.broadcast.lite")).equals(string) && string2 != null) {
            for (String str2 : string2.split((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5563d1", new byte[]{24, 43}), String.class, "com.byted.broadcast.lite"))) {
                String[] split = str2.split((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "849935", new byte[]{115}), String.class, "com.byted.broadcast.lite"));
                if (split != null && split.length >= 2) {
                    arrayList.add(new a(new String(c0.c(split[0])), split[1]));
                }
            }
        }
        this.f1771g = arrayList;
        if (z) {
            this.f1770f.edit().putString(f1769e, str).apply();
        }
    }
}
