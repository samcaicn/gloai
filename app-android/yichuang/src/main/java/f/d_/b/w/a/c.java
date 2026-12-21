package f.d_.b.w.a;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import f.d_.b.n;
import f.d_.b.u.u;
import f.d_.b.u.v;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class c {
    public CrashType a;
    public Context b;

    /* renamed from: c, reason: collision with root package name */
    public ICommonParams f986c = n.b().e();

    /* renamed from: d, reason: collision with root package name */
    public b f987d;

    /* renamed from: e, reason: collision with root package name */
    public d f988e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
        f.d_.b.k.a a(int i, f.d_.b.k.a aVar);

        void a(Throwable th);

        f.d_.b.k.a b(int i, f.d_.b.k.a aVar, boolean z);
    }

    public c(CrashType crashType, Context context, b bVar, d dVar) {
        this.a = crashType;
        this.b = context;
        this.f987d = bVar;
        this.f988e = dVar;
    }

    public f.d_.b.k.a a(int i, f.d_.b.k.a aVar) {
        if (aVar == null) {
            aVar = new f.d_.b.k.a();
        }
        if (i == 0) {
            f(aVar);
        } else if (i == 1) {
            g(aVar);
            o(aVar);
        } else if (i == 2) {
            k(aVar);
        } else if (i == 4) {
            l(aVar);
        } else if (i == 5) {
            i(aVar);
        }
        return aVar;
    }

    public f.d_.b.k.a b(f.d_.b.k.a aVar) {
        return aVar;
    }

    public f.d_.b.k.a c(@Nullable f.d_.b.k.a aVar, @Nullable a aVar2, boolean z) {
        if (aVar == null) {
            aVar = new f.d_.b.k.a();
        }
        f.d_.b.k.a aVar3 = aVar;
        for (int i = 0; i < e(); i++) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (aVar2 != null) {
                try {
                    aVar3 = aVar2.a(i, aVar3);
                } catch (Throwable th) {
                    aVar2.a(th);
                }
            }
            try {
                aVar3 = a(i, aVar3);
            } catch (Throwable th2) {
                if (aVar2 != null) {
                    aVar2.a(th2);
                }
            }
            if (aVar2 != null) {
                try {
                    boolean z2 = true;
                    if (i != e() - 1) {
                        z2 = false;
                    }
                    aVar3 = aVar2.b(i, aVar3, z2);
                } catch (Throwable th3) {
                    aVar2.a(th3);
                }
                if (z) {
                    if (i != 0) {
                        aVar.A(aVar3.I());
                    } else {
                        aVar = aVar3;
                    }
                    aVar3 = new f.d_.b.k.a();
                }
            }
            aVar.s("step_cost_" + i, String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
        }
        return b(aVar);
    }

    public boolean d() {
        return false;
    }

    public int e() {
        return 6;
    }

    public f.d_.b.k.a f(f.d_.b.k.a aVar) {
        aVar.a(n.G(), n.H());
        if (n.D()) {
            aVar.l("is_mp", 1);
        }
        try {
            aVar.j(this.f986c.getPluginInfo());
        } catch (Throwable th) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("代码中发生了错误导致数据获取失败:\n" + u.b(th), 0);
                aVar.j(hashMap);
            } catch (Throwable unused) {
            }
        }
        aVar.t(n.F());
        aVar.l("process_name", f.d_.b.u.a.j(n.x()));
        return aVar;
    }

    public f.d_.b.k.a g(f.d_.b.k.a aVar) {
        b bVar;
        if (!f.d_.b.u.a.i(n.x())) {
            aVar.l("remote_process", 1);
        }
        aVar.l("pid", Integer.valueOf(Process.myPid()));
        aVar.b(n.A());
        if (h() && (bVar = this.f987d) != null) {
            aVar.f(bVar);
        }
        try {
            aVar.i(this.f986c.getPatchInfo());
        } catch (Throwable th) {
            try {
                aVar.i(Arrays.asList("代码中发生了错误导致数据获取失败:\n" + u.b(th)));
            } catch (Throwable unused) {
            }
        }
        String B = n.B();
        if (B != null) {
            aVar.l("business", B);
        }
        aVar.l("is_background", Boolean.valueOf(!f.d_.b.u.a.g(this.b)));
        return aVar;
    }

    public boolean h() {
        return true;
    }

    public f.d_.b.k.a i(f.d_.b.k.a aVar) {
        if (j()) {
            aVar.u(v.b(this.b));
        }
        return aVar;
    }

    public boolean j() {
        return true;
    }

    public f.d_.b.k.a k(f.d_.b.k.a aVar) {
        d dVar = this.f988e;
        aVar.l("battery", Integer.valueOf(dVar == null ? 0 : dVar.a()));
        aVar.y(n.n().b());
        return aVar;
    }

    public f.d_.b.k.a l(f.d_.b.k.a aVar) {
        if (d()) {
            n(aVar);
        }
        return aVar;
    }

    public void m(f.d_.b.k.a aVar) {
    }

    public void n(f.d_.b.k.a aVar) {
    }

    public final void o(f.d_.b.k.a aVar) {
        List<AttachUserData> a2 = n.n().a(this.a);
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = aVar.I().optJSONObject("custom");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            aVar.l("custom", optJSONObject);
        }
        if (a2 != null) {
            for (int i = 0; i < a2.size(); i++) {
                try {
                    AttachUserData attachUserData = a2.get(i);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    f.d_.b.k.a.o(optJSONObject, attachUserData.getUserData(this.a));
                    hashMap.put("custom_cost_" + attachUserData.getClass().getName() + "_" + hashMap.size(), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
                } catch (Throwable th) {
                    f.d_.b.k.a.n(optJSONObject, th);
                }
            }
        }
        try {
            optJSONObject.put("fd_count", f.d_.b.u.h.a());
        } catch (Throwable unused) {
        }
        List<AttachUserData> h = n.n().h(this.a);
        if (h != null) {
            JSONObject optJSONObject2 = aVar.I().optJSONObject("custom_long");
            if (optJSONObject2 == null) {
                optJSONObject2 = new JSONObject();
                aVar.l("custom_long", optJSONObject2);
            }
            for (int i2 = 0; i2 < h.size(); i2++) {
                try {
                    AttachUserData attachUserData2 = h.get(i2);
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    f.d_.b.k.a.o(optJSONObject2, attachUserData2.getUserData(this.a));
                    hashMap.put("custom_cost_" + attachUserData2.getClass().getName() + "_" + hashMap.size(), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis2));
                } catch (Throwable th2) {
                    f.d_.b.k.a.n(optJSONObject2, th2);
                }
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            try {
                optJSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Throwable unused2) {
            }
        }
    }
}
