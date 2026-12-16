package o;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.Protocol;

/* compiled from: EventListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class v {
    public static final v a = new a();

    /* compiled from: EventListener.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends v {
    }

    /* compiled from: EventListener.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface b {
        v a(j jVar);
    }

    public static b k(final v vVar) {
        return new b() { // from class: o.d
            @Override // o.v.b
            public final v a(j jVar) {
                v vVar2 = v.this;
                v.l(vVar2, jVar);
                return vVar2;
            }
        };
    }

    public static /* synthetic */ v l(v vVar, j jVar) {
        return vVar;
    }

    public void a(j jVar) {
    }

    public void b(j jVar, IOException iOException) {
    }

    public void c(j jVar) {
    }

    public void d(j jVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol) {
    }

    public void e(j jVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol, IOException iOException) {
    }

    public void f(j jVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    public void g(j jVar, n nVar) {
    }

    public void h(j jVar, n nVar) {
    }

    public void i(j jVar, String str, List<InetAddress> list) {
    }

    public void j(j jVar, String str) {
    }

    public void m(j jVar, long j2) {
    }

    public void n(j jVar) {
    }

    public void o(j jVar, IOException iOException) {
    }

    public void p(j jVar, g0 g0Var) {
    }

    public void q(j jVar) {
    }

    public void r(j jVar, long j2) {
    }

    public void s(j jVar) {
    }

    public void t(j jVar, IOException iOException) {
    }

    public void u(j jVar, i0 i0Var) {
    }

    public void v(j jVar) {
    }

    public void w(j jVar, @Nullable x xVar) {
    }

    public void x(j jVar) {
    }
}
