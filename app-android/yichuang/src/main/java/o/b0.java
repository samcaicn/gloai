package o;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.q;

/* compiled from: JavaNetCookieJar.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b0 implements r {
    public final CookieHandler b;

    public b0(CookieHandler cookieHandler) {
        this.b = cookieHandler;
    }

    @Override // o.r
    public void a(z zVar, List<q> list) {
        if (this.b != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<q> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().j(true));
            }
            try {
                this.b.put(zVar.E(), Collections.singletonMap(HttpHeaders.Names.SET_COOKIE, arrayList));
            } catch (IOException e) {
                o.l0.m.f.l().t(5, "Saving cookies failed for " + zVar.C("/..."), e);
            }
        }
    }

    @Override // o.r
    public List<q> b(z zVar) {
        try {
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : this.b.get(zVar.E(), Collections.emptyMap()).entrySet()) {
                String key = entry.getKey();
                if (HttpHeaders.Names.COOKIE.equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                    if (!entry.getValue().isEmpty()) {
                        for (String str : entry.getValue()) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.addAll(c(zVar, str));
                        }
                    }
                }
            }
            if (arrayList != null) {
                return Collections.unmodifiableList(arrayList);
            }
            return Collections.emptyList();
        } catch (IOException e) {
            o.l0.m.f.l().t(5, "Loading cookies failed for " + zVar.C("/..."), e);
            return Collections.emptyList();
        }
    }

    public final List<q> c(z zVar, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int n2 = o.l0.e.n(str, i2, length, ";,");
            int m2 = o.l0.e.m(str, i2, n2, '=');
            String K = o.l0.e.K(str, i2, m2);
            if (!K.startsWith("$")) {
                String K2 = m2 < n2 ? o.l0.e.K(str, m2 + 1, n2) : "";
                if (K2.startsWith("\"") && K2.endsWith("\"")) {
                    K2 = K2.substring(1, K2.length() - 1);
                }
                q.a aVar = new q.a();
                aVar.d(K);
                aVar.e(K2);
                aVar.b(zVar.m());
                arrayList.add(aVar.a());
            }
            i2 = n2 + 1;
        }
        return arrayList;
    }
}
