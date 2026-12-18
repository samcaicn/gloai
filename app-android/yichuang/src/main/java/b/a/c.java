package b.a;

import b.c.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealResolverController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final List<b.c.b> f172a;

    /* renamed from: b, reason: collision with root package name */
    private final int f173b;

    /* renamed from: c, reason: collision with root package name */
    private final b.c.a f174c;
    private int d;

    public c(List<b.c.b> list, int i, b.c.a aVar) {
        this.f172a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.f173b = i;
        this.f174c = aVar;
    }

    @Override // b.c.b.a
    public b.c.a a(b.c.a aVar) throws b.b.a_.a {
        if (this.f173b >= this.f172a.size()) {
            if (aVar.a() == null && aVar.c() != null) {
                if (aVar.b() != null && !aVar.b().isEmpty()) {
                    aVar.a(a(aVar.b(), aVar.c()));
                } else {
                    aVar.a(aVar.c());
                }
            }
            return aVar;
        }
        int i = this.d + 1;
        this.d = i;
        if (i > 1) {
            b.d.a_.a(100);
            throw new IllegalStateException("FileResolver " + this.f172a.get(this.f173b - 1) + " must call handle() exactly once");
        }
        c cVar = new c(this.f172a, this.f173b + 1, aVar);
        b.c.b bVar = (b.c.b) ZeusTransformUtils.preCheckCast(this.f172a.get(this.f173b), b.c.b.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("FileResolver = ");
        sb.append(bVar != null ? bVar.toString() : "");
        sb.append(" file = ");
        sb.append(aVar.a());
        b.d.b.a("RealResolverController", sb.toString());
        b.c.a a2 = bVar.a(cVar);
        if (a2 == null) {
            b.d.a_.a(200);
            throw new NullPointerException("resolver " + bVar + " returned null");
        }
        if (a2.a() != null) {
            return a2;
        }
        b.d.a_.a(300);
        throw new IllegalStateException("resolver " + bVar + " returned a file with no body");
    }

    public String a(String str, String str2) {
        if (str2.isEmpty() || str2.equals("/")) {
            return str;
        }
        if (str2.charAt(0) == '/') {
            if (str.equals("/")) {
                return str2;
            }
            return str + str2;
        }
        if (str.equals("/")) {
            return str + str2;
        }
        return str + '/' + str2;
    }
}
