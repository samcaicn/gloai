package f.d.b.w;

import android.content.Context;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {
    public Context a;
    public HashMap<String, Long> b;

    /* renamed from: c, reason: collision with root package name */
    public int f1000c = 50;

    /* renamed from: d, reason: collision with root package name */
    public int f1001d = 100;

    public j(Context context) {
        this.b = null;
        this.a = context;
        this.b = e();
        d();
    }

    public void a() {
        HashMap<String, Long> hashMap = this.b;
        Long remove = hashMap.remove("time");
        if (remove == null) {
            f.d.b.d.a().c("NPTH_CATCH", new RuntimeException("err times, no time"));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(remove);
        sb.append('\n');
        for (Map.Entry<String, Long> entry : hashMap.entrySet()) {
            sb.append(entry.getKey());
            sb.append(' ');
            sb.append(entry.getValue());
            sb.append('\n');
        }
        try {
            f.d.b.u.i.k(f.d.b.u.n.C(this.a), sb.toString(), false);
        } catch (IOException unused) {
        }
    }

    public final void b(File file) {
        File z = f.d.b.u.n.z(this.a);
        file.renameTo(new File(z, String.valueOf(System.currentTimeMillis())));
        String[] list = z.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            new File(z, list[0]).delete();
        }
    }

    public boolean c(String str) {
        if (str == null) {
            str = "default";
        }
        return f.d.b.u.q.c(this.b, str, 1L).longValue() < ((long) this.f1000c) && f.d.b.u.q.c(this.b, "all", 1L).longValue() < ((long) this.f1001d);
    }

    public final void d() {
        this.f1000c = b.a(this.f1000c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.f1001d = b.a(this.f1001d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    public final HashMap<String, Long> e() {
        JSONArray v;
        File C = f.d.b.u.n.C(this.a);
        HashMap<String, Long> hashMap = new HashMap<>();
        hashMap.put("time", Long.valueOf(System.currentTimeMillis()));
        try {
            v = f.d.b.u.i.v(C.getAbsolutePath());
        } catch (IOException unused) {
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
        }
        if (f.d.b.u.l.f(v)) {
            return hashMap;
        }
        Long decode = Long.decode(v.optString(0, null));
        if (System.currentTimeMillis() - decode.longValue() > 86400000) {
            b(C);
            return hashMap;
        }
        hashMap.put("time", decode);
        for (int i = 1; i < v.length(); i++) {
            String[] split = v.optString(i, BuildConfig.FLAVOR).split(" ");
            if (split.length == 2) {
                hashMap.put(split[0], Long.decode(split[1]));
            }
        }
        return hashMap;
    }
}
