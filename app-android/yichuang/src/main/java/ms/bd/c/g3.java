package ms.bd.c;

import android.text.TextUtils;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g3 {
    private static final String a = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "10db50", new byte[]{16, 32, 24, 21, 15, 52, 33, 30, 39}), String.class, "com.byted.broadcast.lite");
    private static final String b = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "85ff65", new byte[]{1, 54, 7, 22, 30, 35, 41, 17}), String.class, "com.byted.broadcast.lite");
    private static final String c = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "bc5049", new byte[]{85, 100, 71, 80, 30, 60, 100, 81}), String.class, "com.byted.broadcast.lite");

    /* renamed from: d, reason: collision with root package name */
    private static final String f1780d = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "618b0a", new byte[]{55, 48}), String.class, "com.byted.broadcast.lite");

    /* renamed from: e, reason: collision with root package name */
    private static final String f1781e = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "71d65a", new byte[]{46, 36}), String.class, "com.byted.broadcast.lite");

    /* renamed from: f, reason: collision with root package name */
    private static final String f1782f = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "6ea47c", new byte[]{33, 115}), String.class, "com.byted.broadcast.lite");

    /* renamed from: g, reason: collision with root package name */
    private static final String f1783g = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "62e910", new byte[]{42, 49, 14}), String.class, "com.byted.broadcast.lite");
    private static final String h = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "42fb6d", new byte[]{40, 57, 27}), String.class, "com.byted.broadcast.lite");
    private static final String i = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "2e6a39", new byte[]{32, 104, 87, 16}), String.class, "com.byted.broadcast.lite");
    private static final FileFilter j = new a();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7f4c81", new byte[]{37, 116, 82, 44, 87, 107, 109, 122}), String.class, "com.byted.broadcast.lite"), file.getName());
        }
    }

    public static String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, String> b2 = b();
            jSONObject.put(i, c());
            jSONObject.put(f1780d, a(b2, a));
            jSONObject.put(f1781e, a(b2, b));
            jSONObject.put(f1783g, a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "49390c", new byte[]{106, 40, 89, 94, 64, 112, 50, 14, 107, 106, 32, 40, 15, 94, 22, 103, 35, 29, 111, 38, 38, 43, 85, 2, 12, 100, 34, 72, 45, 106, 53, 46, 70, 95, 10, 101, 120, 27, 114, 124, 44, 53, 70, 66, 48, 121, 54, 0, 93, 111, 55, 62, 81}), String.class, "com.byted.broadcast.lite")));
            jSONObject.put(h, a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "811986", new byte[]{102, 32, 91, 94, 72, 37, 62, 6, 105, 106, 44, 32, 13, 94, 30, 50, 47, 21, 109, 38, 42, 35, 87, 2, 4, 49, 46, 64, 47, 106, 57, 38, 68, 95, 2, 48, 116, 19, 112, 124, 32, 61, 68, 66, 56, 44, 50, 30, 95, 111, 59, 54, 83}), String.class, "com.byted.broadcast.lite")));
            jSONObject.put(f1782f, a(b2, c));
        } catch (Throwable unused) {
        }
        String jSONObject2 = jSONObject.toString();
        return TextUtils.isEmpty(jSONObject2) ? (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "008758", new byte[]{58, 47}), String.class, "com.byted.broadcast.lite") : jSONObject2.trim();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
    
        if (r11 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(java.lang.String r11) {
        /*
            java.lang.String r0 = "com.byted.broadcast.lite"
            r1 = 0
            r2 = 1
            r3 = 0
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L41
            r4.<init>(r11)     // Catch: java.lang.Throwable -> L41
            boolean r11 = r4.exists()     // Catch: java.lang.Throwable -> L41
            if (r11 != 0) goto L2b
            r5 = 16777217(0x1000001, float:2.350989E-38)
            r6 = 0
            r7 = 0
            java.lang.String r9 = "f942e9"
            byte[] r10 = new byte[r2]     // Catch: java.lang.Throwable -> L41
            r11 = 39
            r10[r1] = r11     // Catch: java.lang.Throwable -> L41
            java.lang.Object r11 = ms.bd.c.l.a(r5, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> L41
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r4, r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> L41
            return r11
        L2b:
            java.io.FileReader r11 = new java.io.FileReader     // Catch: java.lang.Throwable -> L41
            r11.<init>(r4)     // Catch: java.lang.Throwable -> L41
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3f
            r4.<init>(r11)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = r4.readLine()     // Catch: java.lang.Throwable -> L3d
            r4.close()     // Catch: java.lang.Throwable -> L4c
            goto L4c
        L3d:
            goto L43
        L3f:
            r4 = r3
            goto L43
        L41:
            r11 = r3
            r4 = r11
        L43:
            if (r4 == 0) goto L4a
            r4.close()     // Catch: java.lang.Throwable -> L49
            goto L4a
        L49:
        L4a:
            if (r11 == 0) goto L51
        L4c:
            r11.close()     // Catch: java.lang.Throwable -> L50
            goto L51
        L50:
        L51:
            if (r3 != 0) goto L6e
            byte[] r9 = new byte[r2]
            r11 = 121(0x79, float:1.7E-43)
            r9[r1] = r11
            r4 = 16777217(0x1000001, float:2.350989E-38)
            r5 = 0
            r6 = 0
            java.lang.String r8 = "846a70"
            java.lang.Object r11 = ms.bd.c.l.a(r4, r5, r6, r8, r9)
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r1, r0)
            java.lang.String r11 = (java.lang.String) r11
            goto L72
        L6e:
            java.lang.String r11 = r3.trim()
        L72:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.g3.a(java.lang.String):java.lang.String");
    }

    private static String a(HashMap<String, String> hashMap, String str) {
        String str2;
        try {
            str2 = (String) ZeusTransformUtils.preCheckCast(hashMap.get(str), String.class, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            str2 = null;
        }
        return str2 == null ? "" : str2.trim();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        if (r3 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.HashMap<java.lang.String, java.lang.String> b() {
        /*
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> Lb5
            r4 = 16777217(0x1000001, float:2.350989E-38)
            r5 = 0
            r6 = 0
            java.lang.String r8 = "704bcf"
            r9 = 13
            byte[] r9 = new byte[r9]     // Catch: java.lang.Throwable -> Lb5
            r10 = 105(0x69, float:1.47E-43)
            r11 = 0
            r9[r11] = r10     // Catch: java.lang.Throwable -> Lb5
            r10 = 34
            r12 = 1
            r9[r12] = r10     // Catch: java.lang.Throwable -> Lb5
            r10 = 85
            r13 = 2
            r9[r13] = r10     // Catch: java.lang.Throwable -> Lb5
            r10 = 3
            r14 = 25
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 4
            r14 = 95
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 5
            r14 = 62
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 6
            r14 = 55
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 7
            r9[r10] = r12     // Catch: java.lang.Throwable -> Lb5
            r10 = 8
            r14 = 112(0x70, float:1.57E-43)
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 9
            r14 = 59
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 10
            r14 = 40
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 11
            r14 = 52
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            r10 = 12
            r14 = 72
            r9[r10] = r14     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r4 = ms.bd.c.l.a(r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> Lb5
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> Lb5
            r3.<init>(r4)     // Catch: java.lang.Throwable -> Lb5
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lb3
            r4.<init>(r3)     // Catch: java.lang.Throwable -> Lb3
        L6e:
            java.lang.String r2 = r4.readLine()     // Catch: java.lang.Throwable -> Lb1
            if (r2 != 0) goto L78
            r4.close()     // Catch: java.lang.Throwable -> Lbf
            goto Lbf
        L78:
            r5 = 16777217(0x1000001, float:2.350989E-38)
            r6 = 0
            r7 = 0
            java.lang.String r9 = "e241c2"
            byte[] r10 = new byte[r12]     // Catch: java.lang.Throwable -> Lb1
            r14 = 46
            r10[r11] = r14     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r5 = ms.bd.c.l.a(r5, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> Lb1
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r0)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> Lb1
            java.lang.String[] r2 = r2.split(r5, r13)     // Catch: java.lang.Throwable -> Lb1
            int r5 = r2.length     // Catch: java.lang.Throwable -> Lb1
            if (r5 >= r13) goto L9a
            goto L6e
        L9a:
            r5 = r2[r11]     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = r5.trim()     // Catch: java.lang.Throwable -> Lb1
            r2 = r2[r12]     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r6 = r1.get(r5)     // Catch: java.lang.Throwable -> Lb1
            if (r6 == 0) goto Lad
            goto L6e
        Lad:
            r1.put(r5, r2)     // Catch: java.lang.Throwable -> Lb1
            goto L6e
        Lb1:
            r2 = r4
            goto Lb6
        Lb3:
            goto Lb6
        Lb5:
            r3 = r2
        Lb6:
            if (r2 == 0) goto Lbd
            r2.close()     // Catch: java.lang.Throwable -> Lbc
            goto Lbd
        Lbc:
        Lbd:
            if (r3 == 0) goto Lc2
        Lbf:
            r3.close()     // Catch: java.lang.Throwable -> Lc2
        Lc2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.g3.b():java.util.HashMap");
    }

    private static int c() {
        try {
            return new File((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "92d2d9", new byte[]{103, 35, 14, 85, 20, 42, 63, 5, 60, 97, 45, 35, 88, 85, 66, 61, 46, 22, 56, 45, 43, 32, 2, 9}), String.class, "com.byted.broadcast.lite")).listFiles(j).length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
