package f.d.b.t;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import f.d.b.u.q;
import f.d.b.w.r;
import f.d.b.w.t;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile e b;
    public volatile Context a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ JSONObject a;

        public a(e eVar, JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            String t = com.apm.insight.k.f.t();
            try {
                this.a.put("upload_scene", "direct");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            com.apm.insight.k.f.d(t, this.a.toString(), false);
        }
    }

    public e(@NonNull Context context) {
        this.a = context;
    }

    public static e a() {
        if (b == null) {
            b = new e(f.d.b.n.x());
        }
        return b;
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String y = com.apm.insight.k.f.y();
            File file = new File(f.d.b.u.n.b(this.a), f.d.b.u.n.s());
            f.d.b.u.i.g(file, file.getName(), y, jSONObject, com.apm.insight.k.f.q());
            if (com.apm.insight.k.f.c(y, jSONObject.toString()).a()) {
                f.d.b.u.i.s(file);
            }
        } catch (Throwable th) {
            f.d.b.u.p.h(th);
        }
    }

    public void c(JSONObject jSONObject, long j, boolean z) {
        File[] fileArr;
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String t = com.apm.insight.k.f.t();
                int i = 0;
                File file = new File(f.d.b.u.n.b(this.a), f.d.b.n.c(j, CrashType.ANR, false, false));
                f.d.b.u.i.g(file, file.getName(), t, jSONObject, com.apm.insight.k.f.q());
                if (z && !Npth.isStopUpload()) {
                    jSONObject.put("upload_scene", "direct");
                    jSONObject.put("crash_uuid", file.getName());
                    q.d(jSONObject);
                    if (f.d.b.w.b.v()) {
                        HashMap<String, t.b> b2 = t.b(j, "anr_trace");
                        fileArr = new File[b2.size() + 2];
                        for (Map.Entry<String, t.b> entry : b2.entrySet()) {
                            if (!entry.getKey().equals(f.d.b.u.a.j(this.a))) {
                                fileArr[i] = f.d.b.u.n.c(this.a, entry.getValue().a);
                                i++;
                            }
                        }
                    } else {
                        fileArr = new File[2];
                    }
                    fileArr[fileArr.length - 1] = f.d.b.u.n.c(this.a, f.d.b.n.w());
                    fileArr[fileArr.length - 2] = t.a(j);
                    if (!com.apm.insight.k.f.f(t, jSONObject.toString(), fileArr).a()) {
                        return;
                    }
                    f.d.b.u.i.s(file);
                    if (!Npth.hasCrash()) {
                        f.d.b.u.i.s(f.d.b.u.n.t(f.d.b.n.x()));
                    }
                    f.d.b.w.i.a(f.d.b.u.n.I(f.d.b.n.x()), CrashType.ANR, file.getName());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public boolean d(long j, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String t = com.apm.insight.k.f.t();
                File file = new File(f.d.b.u.n.b(this.a), f.d.b.u.n.f(f.d.b.n.u()));
                f.d.b.u.i.g(file, file.getName(), t, jSONObject, com.apm.insight.k.f.j());
                jSONObject.put("upload_scene", "direct");
                q.d(jSONObject);
                if (!com.apm.insight.k.f.d(t, jSONObject.toString(), true).a()) {
                    return false;
                }
                f.d.b.u.i.s(file);
                return true;
            } catch (Throwable th) {
                f.d.b.u.p.h(th);
            }
        }
        return false;
    }

    public boolean e(String str, String str2, String str3, List<String> list) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && list != null && list.size() != 0) {
            try {
                return com.apm.insight.k.f.k(com.apm.insight.k.f.w(), str, str2, str3, list);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public boolean f(JSONObject jSONObject, File file, File file2) {
        try {
            String z = com.apm.insight.k.f.z();
            q.d(jSONObject);
            return com.apm.insight.k.f.f(z, jSONObject.toString(), file, file2, t.a(System.currentTimeMillis())).a();
        } catch (Throwable th) {
            f.d.b.u.p.h(th);
            return false;
        }
    }

    public void g(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        r.b().e(new a(this, jSONObject));
    }
}
