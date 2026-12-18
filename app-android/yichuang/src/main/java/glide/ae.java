package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: Route.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ae {
    final a a;
    final Proxy b;
    final InetSocketAddress c;

    public ae(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        Objects.requireNonNull(aVar, "address == null");
        Objects.requireNonNull(proxy, "proxy == null");
        Objects.requireNonNull(inetSocketAddress, "inetSocketAddress == null");
        this.a = aVar;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public a a() {
        return this.a;
    }

    public Proxy b() {
        return this.b;
    }

    public InetSocketAddress c() {
        return this.c;
    }

    public boolean d() {
        return this.a.i != null && this.b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(@Nullable Object obj) {
        return ZeusTransformUtils.instanceOf(obj, ae.class) && ((ae) ZeusTransformUtils.preCheckCast(obj, ae.class, "com.byted.broadcast.lite")).a.equals(this.a) && ((ae) ZeusTransformUtils.preCheckCast(obj, ae.class, "com.byted.broadcast.lite")).b.equals(this.b) && ((ae) ZeusTransformUtils.preCheckCast(obj, ae.class, "com.byted.broadcast.lite")).c.equals(this.c);
    }

    public int hashCode() {
        return ((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "Route{" + this.c + "}";
    }
}
