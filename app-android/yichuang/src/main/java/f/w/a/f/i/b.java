package f.w.a.f.i;

import android.text.TextUtils;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.six.common.app.CommonApp;
import com.six.common.net.requestBean.EquipmentRequest;
import f.t.a.f;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import o.a0;
import o.c0;
import o.g0;
import o.h0;
import o.i0;
import o.j0;
import p.c;
import p.e;

/* compiled from: HttpCommonInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b implements a0 {
    public Map<String, String> a;

    /* compiled from: HttpCommonInterceptor.java */
    /* renamed from: f.w.a.f.i.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0235b {
        public b a = new b();

        public b a() {
            return this.a;
        }
    }

    public i0 a(@NonNull a0.a aVar) {
        g0 S = aVar.S();
        if (S == null) {
            return null;
        }
        g0.a h = S.h();
        if (S.g() != null && S.a() != null) {
            h.g(S.g(), S.a());
        }
        Map<String, String> map = this.a;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.a.entrySet()) {
                if (entry != null) {
                    h.a(entry.getKey(), entry.getValue());
                }
            }
        }
        h.i("User-Agent");
        h.a("User-Agent", WebSettings.getDefaultUserAgent(CommonApp.e()));
        if (e(h.b())) {
            b(h);
        }
        g0 b = h.b();
        if (e(b)) {
            String trim = b.g().toLowerCase().trim();
            if (!trim.equals("get") && !trim.equals("delete")) {
                if (b.a() != null && b.a().b() != null && b.a().b().e().toLowerCase().equals("multipart")) {
                    return c(aVar.c(b));
                }
                b = d(b);
            } else if (b.j().j() != null) {
                try {
                    f.w.a.f.k.a.a(f.w.a.b.a.i, b.j().j());
                    g0.a h2 = b.h();
                    h2.k("$apiPath?param=$encryptqueryparamNames");
                    b = h2.b();
                } catch (Exception e) {
                    e.printStackTrace();
                    f.b("加密错误==" + e.getLocalizedMessage());
                }
            }
            return c(aVar.c(b));
        }
        return aVar.c(b);
    }

    public final void b(g0.a aVar) {
        String k;
        String c = f.w.a.b.b.c();
        f.b("equipment_token:" + c);
        if (!TextUtils.isEmpty(c)) {
            aVar.a("equipmentToken", c);
        } else {
            String a2 = f.w.a.f.k.a.a(f.w.a.b.a.i, new Gson().toJson(new EquipmentRequest()));
            f.w.a.b.b.I(a2);
            aVar.a("equipmentToken", a2);
        }
        if (aVar.b().j().toString().contains("fansCar")) {
            k = f.w.a.b.b.d();
        } else {
            k = f.w.a.b.b.k();
        }
        f.b("user_token:" + k);
        if (TextUtils.isEmpty(k)) {
            return;
        }
        aVar.a("userToken", k);
    }

    public final i0 c(i0 i0Var) {
        if (!i0Var.O()) {
            return i0Var;
        }
        j0 a2 = i0Var.a();
        e Q = a2.Q();
        Q.x(Long.MAX_VALUE);
        c buffer = Q.buffer();
        Charset defaultCharset = Charset.defaultCharset();
        c0 M = a2.M();
        if (M != null) {
            defaultCharset = M.b(defaultCharset);
        }
        String s = buffer.d().s(defaultCharset);
        if (s.startsWith("\"")) {
            s = s.substring(1, s.length() - 1);
        }
        String b = f.w.a.f.k.a.b(f.w.a.b.a.j, s);
        if (!TextUtils.isEmpty(b)) {
            b.length();
        }
        j0 O = j0.O(M, b);
        i0.a R = i0Var.R();
        R.b(O);
        return R.c();
    }

    public final g0 d(g0 g0Var) {
        h0 a2 = g0Var.a();
        if (a2 == null) {
            return g0Var;
        }
        c cVar = new c();
        a2.j(cVar);
        Charset forName = Charset.forName("UTF-8");
        c0 b = a2.b();
        if (b != null) {
            forName = b.b(forName);
        }
        String s = cVar.s(forName);
        f.f("testhttp").d(s, new Object[0]);
        h0 d = h0.d(b, f.w.a.f.k.a.a(f.w.a.b.a.i, s));
        g0.a h = g0Var.h();
        h.h(d);
        return h.b();
    }

    public final boolean e(g0 g0Var) {
        if ("/common/api/pay/huifu/miniapp/status".equals(g0Var.j().h())) {
            return false;
        }
        String zVar = g0Var.j().toString();
        return zVar.contains(f.w.a.f.a.a()) || zVar.contains(f.w.a.f.a.b());
    }

    public b() {
        this.a = new HashMap();
    }
}
