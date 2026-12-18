package glide.h_.b.a.b;

import android.content.Context;
import glide.h_.b.a.b.h.d;
import glide.h_.b.a.b.j.f;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LogReportManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements glide.h_.b.a.b.i.b {

    /* renamed from: d, reason: collision with root package name */
    public c f1307d;

    /* renamed from: e, reason: collision with root package name */
    public String f1308e;

    /* renamed from: f, reason: collision with root package name */
    public Context f1309f;
    public JSONObject g;
    public long j;
    public long k;
    public long a = 0;
    public int b = 120;

    /* renamed from: c, reason: collision with root package name */
    public int f1306c = 100;
    public volatile boolean h = true;
    public volatile boolean i = false;

    public b(Context context, String str) {
        this.f1309f = context;
        this.f1307d = c.d(context);
        this.f1308e = str;
    }

    public final List<glide.h_.b.a.b.g.a> a(int i) {
        return this.f1307d.e(Integer.parseInt(this.f1308e), i);
    }

    public void b() {
        glide.h_.b.a.b.i.c.a().b(this);
        String str = this.f1308e;
        d.b(str, new glide.h_.b.a.b.h.a(this.f1309f, str));
    }

    public void c(long j) {
        this.h = false;
        this.j = System.currentTimeMillis();
        this.k = j;
    }

    public final void d(JSONObject jSONObject) {
        this.g = jSONObject;
    }

    public final boolean e(JSONArray jSONArray, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (glide.h_.b.a.b.j.e.a(jSONArray)) {
                return false;
            }
            jSONObject.put("data", jSONArray);
            JSONObject jSONObject2 = this.g;
            if (jSONObject2 == null) {
                return true;
            }
            jSONObject.put("header", jSONObject2);
            return d.d(this.f1308e, jSONObject.toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean f(boolean z) {
        if (!this.h || this.i) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long o = o();
        if (o <= 0) {
            return true;
        }
        if (!z && o <= this.f1306c && (currentTimeMillis - this.a) / 1000 <= this.b) {
            return false;
        }
        this.a = currentTimeMillis;
        return k();
    }

    public int g() {
        return h(2147483647L);
    }

    public final int h(long j) {
        return this.f1307d.c(this.f1308e, j);
    }

    public final void i(int i) {
        if (i <= 0) {
            return;
        }
        this.b = i;
    }

    public final void j(int i) {
        if (i <= 0) {
            return;
        }
        this.f1306c = i;
    }

    public boolean k() {
        List<glide.h_.b.a.b.g.a> a = a(this.f1306c);
        if (glide.b(a)) {
            return true;
        }
        long j = -1;
        boolean z = false;
        try {
            JSONArray jSONArray = new JSONArray();
            LinkedList linkedList = new LinkedList();
            for (glide.h_.b.a.b.g.a aVar : a) {
                long j2 = aVar.a;
                if (j2 > j) {
                    j = j2;
                }
                String str = aVar.f1319e;
                linkedList.add(aVar);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("log_id", j2);
                    jSONObject.put("d_s_t", System.currentTimeMillis());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("payload", jSONObject);
                    jSONObject2.put("log_type", jSONObject.opt("log_type"));
                    jSONArray.put(jSONObject2);
                } catch (Throwable unused) {
                }
            }
            z = e(jSONArray, false);
            if (z) {
                h(j);
            }
        } catch (Throwable unused2) {
        }
        return z;
    }

    public void l() {
        i(glide.h_.b.a.b.f.c_.a(this.f1308e));
        j(glide.h_.b.a.b.f.c_.d(this.f1308e));
        d(glide.h_.b.a.b.f.c_.e(this.f1308e));
        glide.h_.b.a.b.h.b e2 = d.e(this.f1308e);
        if (e2 instanceof glide.h_.b.a.b.h.a) {
            ((glide.h_.b.a.b.h.a) e2).h(null);
        }
    }

    public void m() {
        this.h = true;
        this.k = 0L;
    }

    public void n() {
        this.i = true;
    }

    public final long o() {
        return this.f1307d.b(this.f1308e);
    }

    @Override // glide.h_.b.a.b.i.b
    public void onTimeEvent(long j) {
        long j2 = this.k;
        if (j2 > 0 && j - this.j > j2) {
            m();
        }
        f(false);
    }
}
