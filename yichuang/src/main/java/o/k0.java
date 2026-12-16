package o;

import com.android.internal.logging.nano.MetricsProto;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: Route.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final e f83524a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f83525b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f83526c;

    public k0(e eVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        Objects.requireNonNull(eVar, "address == null");
        Objects.requireNonNull(proxy, "proxy == null");
        Objects.requireNonNull(inetSocketAddress, "inetSocketAddress == null");
        this.f83524a = eVar;
        this.f83525b = proxy;
        this.f83526c = inetSocketAddress;
    }

    public e a() {
        return this.f83524a;
    }

    public Proxy b() {
        return this.f83525b;
    }

    public boolean c() {
        return this.f83524a.f83365i != null && this.f83525b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f83526c;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (k0Var.f83524a.equals(this.f83524a) && k0Var.f83525b.equals(this.f83525b) && k0Var.f83526c.equals(this.f83526c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((MetricsProto.MetricsEvent.DIALOG_SUPPORT_PHONE + this.f83524a.hashCode()) * 31) + this.f83525b.hashCode()) * 31) + this.f83526c.hashCode();
    }

    public String toString() {
        return "Route{" + ((Object) this.f83526c) + "}";
    }
}
