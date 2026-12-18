package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* compiled from: ConnectionSpec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class k {
    public static final k a;
    public static final k b;
    public static final k c;
    private static final h[] h;

    /* renamed from: d, reason: collision with root package name */
    final boolean f1570d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f1571e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    final String[] f1572f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    final String[] f1573g;

    static {
        h[] hVarArr = {h.aX, h.bb, h.aY, h.bc, h.bi, h.bh, h.aI, h.aJ, h.ag, h.ah, h.E, h.I, h.i};
        h = hVarArr;
        k a2 = new a(true).a(hVarArr).a(af.TLS_1_3, af.TLS_1_2, af.TLS_1_1, af.TLS_1_0).a(true).a();
        a = a2;
        b = new a(a2).a(af.TLS_1_0).a(true).a();
        c = new a(false).a();
    }

    k(a aVar) {
        this.f1570d = aVar.a;
        this.f1572f = aVar.b;
        this.f1573g = aVar.c;
        this.f1571e = aVar.f1574d;
    }

    public boolean a() {
        return this.f1570d;
    }

    @Nullable
    public List<h> b() {
        String[] strArr = this.f1572f;
        if (strArr != null) {
            return h.a(strArr);
        }
        return null;
    }

    @Nullable
    public List<af> c() {
        String[] strArr = this.f1573g;
        if (strArr != null) {
            return af.a(strArr);
        }
        return null;
    }

    public boolean d() {
        return this.f1571e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(SSLSocket sSLSocket, boolean z) {
        k b2 = b(sSLSocket, z);
        String[] strArr = b2.f1573g;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b2.f1572f;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    private k b(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.f1572f != null) {
            enabledCipherSuites = glide.a_.c_.a(h.a, sSLSocket.getEnabledCipherSuites(), this.f1572f);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f1573g != null) {
            enabledProtocols = glide.a_.c_.a(glide.a_.c_.h, sSLSocket.getEnabledProtocols(), this.f1573g);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a2 = glide.a_.c_.a(h.a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a2 != -1) {
            enabledCipherSuites = glide.a_.c_.a(enabledCipherSuites, supportedCipherSuites[a2]);
        }
        return new a(this).a(enabledCipherSuites).b(enabledProtocols).a();
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.f1570d) {
            return false;
        }
        if (this.f1573g == null || glide.a_.c_.b(glide.a_.c_.h, this.f1573g, sSLSocket.getEnabledProtocols())) {
            return this.f1572f == null || glide.a_.c_.b(h.a, this.f1572f, sSLSocket.getEnabledCipherSuites());
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, k.class)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        k kVar = (k) ZeusTransformUtils.preCheckCast(obj, k.class, "com.byted.broadcast.lite");
        boolean z = this.f1570d;
        if (z != kVar.f1570d) {
            return false;
        }
        return !z || (Arrays.equals(this.f1572f, kVar.f1572f) && Arrays.equals(this.f1573g, kVar.f1573g) && this.f1571e == kVar.f1571e);
    }

    public int hashCode() {
        if (this.f1570d) {
            return ((((527 + Arrays.hashCode(this.f1572f)) * 31) + Arrays.hashCode(this.f1573g)) * 31) + (!this.f1571e ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f1570d) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.f1572f != null ? b().toString() : "[all enabled]") + ", tlsVersions=" + (this.f1573g != null ? c().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.f1571e + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        boolean a;

        @Nullable
        String[] b;

        @Nullable
        String[] c;

        /* renamed from: d, reason: collision with root package name */
        boolean f1574d;

        a(boolean z) {
            this.a = z;
        }

        public a(k kVar) {
            this.a = kVar.f1570d;
            this.b = kVar.f1572f;
            this.c = kVar.f1573g;
            this.f1574d = kVar.f1571e;
        }

        public a a(h... hVarArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[hVarArr.length];
            for (int i = 0; i < hVarArr.length; i++) {
                strArr[i] = hVarArr[i].bj;
            }
            return a(strArr);
        }

        public a a(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.b = (String[]) strArr.clone();
            return this;
        }

        public a a(af... afVarArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[afVarArr.length];
            for (int i = 0; i < afVarArr.length; i++) {
                strArr[i] = afVarArr[i].f1547f;
            }
            return b(strArr);
        }

        public a b(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.c = (String[]) strArr.clone();
            return this;
        }

        public a a(boolean z) {
            if (!this.a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f1574d = z;
            return this;
        }

        public k a() {
            return new k(this);
        }
    }
}
