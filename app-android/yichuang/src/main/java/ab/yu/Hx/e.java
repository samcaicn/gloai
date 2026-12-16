package ab.yu.Hx;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.tiny.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class e {
    private static ab.yu.yu.yu.e b;
    private ScheduledExecutorService d;
    private boolean e;
    private Context f;
    private b g;
    private String h = "";
    BroadcastReceiver i = new c(this);
    private volatile boolean j;
    private String k;
    private String l;
    private String m;
    private static final e a = new e();
    private static Map<String, String> c = new HashMap();

    private e() {
    }

    public void c(String str) {
        this.m = str;
    }

    public void d(String str, String str2) {
        a(3349, false, 0L, "before", str, "after", str2);
    }

    public static e a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        a(3300, 86400000L, 100, "id", Integer.valueOf(ab.yu.yu.z.b.a()));
    }

    public void c(String str, String str2) {
        a(3347, false, 0L, "before", str, "after", str2);
    }

    public void a(Context context, boolean z) {
        if (z) {
            this.k = "2000000004";
            this.l = "YTRiYjdjMDlmYjhjYjYwMQ==";
        } else {
            this.k = "10719";
            this.l = "YjRkNTViNWVhYjZjMzU0OQ==";
        }
    }

    public void b(String str) {
        a(3354, false, 0L, "detail", str);
    }

    public void b(String str, String str2) {
        a(3348, false, 0L, "before", str, "after", str2);
    }

    public void a(Context context, boolean z, b bVar) {
        if (this.j || context == null || bVar == null) {
            return;
        }
        boolean z2 = true;
        this.j = true;
        this.f = context;
        this.g = bVar;
        ab.yu.yu.c.g(context);
        b = ab.yu.yu.yu.e.a(context, "roo_report_sp");
        String a2 = ab.yu.yu.c.a(context);
        ab.yu.yu.ab.a.c("Reporter", "channel : " + a2);
        String f = ab.yu.yu.c.f();
        if (TextUtils.isEmpty(f)) {
            f = ab.yu.yu.c.d(context);
        }
        String str = f;
        String c2 = ab.yu.yu.c.c(context);
        if (a2.startsWith(BuildConfig.SDK_CHANNEL) && !TextUtils.isEmpty(this.m)) {
            c.put("rv", this.m);
        }
        if (!TextUtils.isEmpty(context.getPackageName())) {
            c.put("hpn", context.getPackageName());
        }
        c.put("type", ab.yu.yu.c.k() ? "SDK" : "APP");
        c.put("sv", Build.VERSION.RELEASE);
        c.put("mac", ab.yu.yu.c.b());
        c.put("uuid", ab.yu.yu.c.e(context));
        c.put("cuid", this.h);
        c.put("version", ab.yu.yu.c.d(context));
        c.put("f_version", ab.yu.yu.c.f());
        if (!TextUtils.isEmpty(c2)) {
            c.put("ssp", c2);
        }
        String str2 = "default";
        if (a2.startsWith(BuildConfig.SDK_CHANNEL)) {
            str2 = ab.yu.yu.c.e(context);
        } else {
            try {
                str2 = Settings.System.getString(this.f.getContentResolver(), "android_id");
            } catch (Exception e) {
                ab.yu.yu.ab.a.b("Reporter", e.toString());
            }
        }
        Map<String, String> map = c;
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        map.put("adid", str2);
        String d = TextUtils.isEmpty(ab.yu.yu.c.d()) ? "tvsafe" : ab.yu.yu.c.d();
        if (TextUtils.isEmpty(this.k)) {
            ab.yu.yu.ab.a.c("report", "set url");
            ab.yu.z.yu.b.a(TextUtils.isEmpty(ab.yu.yu.c.e()) ? "aHR0cHM6Ly9vdGEuYmFpZHUuY29tL2FwaS9yZXBvcnQ=" : ab.yu.yu.c.e(), context.getCacheDir().getAbsolutePath());
        } else {
            ab.yu.z.yu.b.a("MjAyLjk5LjExNC42Mg==", context.getCacheDir().getAbsolutePath());
            ab.yu.yu.ab.a.c("report", "set ip");
        }
        this.g.a(context, d, str, a2, a2.contains("test"));
        if (!TextUtils.isEmpty(this.k)) {
            ab.yu.z.yu.b.b(this.k, this.l);
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(this.i, intentFilter);
        } catch (Exception e2) {
            ab.yu.yu.ab.a.b("Reporter", e2.toString());
        }
        this.g.a();
        if (!a2.contains("test") && !ab.yu.yu.c.j() && ((!ab.yu.yu.b.b(context) || !ab.yu.yu.Vb.a.a().contains("rootv")) && !ab.yu.yu.Vb.a.a().contains("roosdkdemo"))) {
            z2 = false;
        }
        this.e = z2;
        this.d = Executors.newSingleThreadScheduledExecutor();
        this.d.scheduleAtFixedRate(new d(this), 0L, 1L, TimeUnit.HOURS);
        a(context);
    }

    public void a(String str) {
        a(3353, false, 0L, "detail", str);
    }

    public void a(String str, String str2) {
        a(3376, false, 0L, "detail", str, "reason", str2);
    }

    private void a(Context context) {
        a(3350, true, 604800000L, "wlan_mac", ab.yu.yu.c.f(context), "eth_mac", ab.yu.yu.c.a());
    }

    private Map<String, String> a(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue() == null ? "" : entry.getValue().toString());
            }
        }
        hashMap.putAll(c);
        hashMap.put("tm", new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", Locale.ROOT).format(Calendar.getInstance().getTime()));
        return hashMap;
    }

    private void a(int i, boolean z, long j, Map<String, Object> map) {
        Map<String, String> a2 = a(map);
        if (z) {
            long longValue = ((Long) b.a(String.valueOf(i), (String) 0L)).longValue();
            long time = Calendar.getInstance().getTime().getTime();
            if (time - longValue > j) {
                b.b(String.valueOf(i), Long.valueOf(time));
                a(i, a2);
                this.g.a(i, a2);
                return;
            }
            ab.yu.yu.ab.a.c("Reporter", "ignore the report, exceeding the reporting frequency limit");
            return;
        }
        a(i, a2);
        this.g.a(i, a2);
    }

    private void a(int i, boolean z, long j, Object... objArr) {
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < objArr.length; i2 += 2) {
            hashMap.put((String) objArr[i2], objArr[i2 + 1]);
        }
        a(i, z, j, hashMap);
    }

    private void a(int i, long j, int i2, Object... objArr) {
        HashMap hashMap = new HashMap();
        for (int i3 = 0; i3 < objArr.length; i3 += 2) {
            hashMap.put((String) objArr[i3], objArr[i3 + 1]);
        }
        a(i, j, i2, hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(int r10, long r11, int r13, java.util.Map<java.lang.String, java.lang.Object> r14) {
        /*
            r9 = this;
            java.util.Map r14 = r9.a(r14)
            ab.yu.yu.yu.e r0 = ab.yu.Hx.e.b
            java.lang.String r1 = java.lang.String.valueOf(r10)
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.a(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L48
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3e
            r1.<init>(r0)     // Catch: java.lang.Exception -> L3e
            java.lang.String r0 = "time"
            boolean r0 = r1.has(r0)     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L2f
            java.lang.String r0 = "time"
            long r5 = r1.getLong(r0)     // Catch: java.lang.Exception -> L3e
            r3 = r5
        L2f:
            java.lang.String r0 = "count"
            boolean r0 = r1.has(r0)     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L48
            java.lang.String r0 = "count"
            int r0 = r1.getInt(r0)     // Catch: java.lang.Exception -> L3e
            goto L49
        L3e:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Reporter"
            ab.yu.yu.ab.a.b(r1, r0)
        L48:
            r0 = 0
        L49:
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            java.util.Date r1 = r1.getTime()
            long r5 = r1.getTime()
            long r7 = r5 - r3
            int r1 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            r11 = 1
            if (r1 <= 0) goto L5f
            r12 = 1
        L5d:
            r2 = 1
            goto L6b
        L5f:
            if (r0 >= r13) goto L63
            r12 = 0
            goto L5d
        L63:
            java.lang.String r12 = "Reporter"
            java.lang.String r13 = "ignore the report, exceeding the reporting frequency limit"
            ab.yu.yu.ab.a.c(r12, r13)
            r12 = 0
        L6b:
            if (r2 == 0) goto La0
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8d
            r13.<init>()     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = "time"
            if (r12 == 0) goto L77
            r3 = r5
        L77:
            r13.put(r1, r3)     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = "count"
            if (r12 == 0) goto L7f
            goto L80
        L7f:
            int r11 = r11 + r0
        L80:
            r13.put(r1, r11)     // Catch: java.lang.Exception -> L8d
            ab.yu.yu.yu.e r11 = ab.yu.Hx.e.b     // Catch: java.lang.Exception -> L8d
            java.lang.String r12 = java.lang.String.valueOf(r10)     // Catch: java.lang.Exception -> L8d
            r11.b(r12, r13)     // Catch: java.lang.Exception -> L8d
            goto L97
        L8d:
            r11 = move-exception
            java.lang.String r11 = r11.toString()
            java.lang.String r12 = "Reporter"
            ab.yu.yu.ab.a.b(r12, r11)
        L97:
            r9.a(r10, r14)
            ab.yu.Hx.b r11 = r9.g
            r12 = 0
            r11.a(r10, r14, r12)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.Hx.e.a(int, long, int, java.util.Map):void");
    }

    private void a(int i, Map<String, String> map) {
        if (this.e) {
            ab.yu.yu.ab.a.c("Reporter", i + "begin-----------");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                ab.yu.yu.ab.a.a("Reporter", "Reporting %s:%s", entry.getKey(), entry.getValue());
            }
            ab.yu.yu.ab.a.c("Reporter", i + "end-------------");
        }
    }
}
