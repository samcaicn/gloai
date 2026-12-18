package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: CertificatePinner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class g {
    public static final g a = new a().a();
    private final Set<b> b;

    @Nullable
    private final glide.a_.i.c c;

    g(Set<b> set, @Nullable glide.a_.i.c cVar) {
        this.b = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        this.c = cVar;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, g.class) && glide.a_.c_.a(this.c, ((g) ZeusTransformUtils.preCheckCast(obj, g.class, "com.byted.broadcast.lite")).c) && this.b.equals(((g) ZeusTransformUtils.preCheckCast(obj, g.class, "com.byted.broadcast.lite")).b);
    }

    public int hashCode() {
        glide.a_.i.c cVar = this.c;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.b.hashCode();
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<Certificate> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<b> a2 = a(str);
        if (a2.isEmpty()) {
            return;
        }
        glide.a_.i.c cVar = this.c;
        if (cVar != null) {
            list2 = cVar.a(list2, str);
        }
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) ZeusTransformUtils.preCheckCast(list2.get(i), X509Certificate.class, "com.byted.broadcast.lite");
            int size2 = a2.size();
            g.f fVar = null;
            g.f fVar2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(a2.get(i2), b.class, "com.byted.broadcast.lite");
                if (bVar.c.equals("sha256/")) {
                    if (fVar == null) {
                        fVar = b(x509Certificate);
                    }
                    if (bVar.f1561d.equals(fVar)) {
                        return;
                    }
                } else if (bVar.c.equals("sha1/")) {
                    if (fVar2 == null) {
                        fVar2 = a(x509Certificate);
                    }
                    if (bVar.f1561d.equals(fVar2)) {
                        return;
                    }
                } else {
                    throw new AssertionError("unsupported hashAlgorithm: " + bVar.c);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        int size3 = list2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) ZeusTransformUtils.preCheckCast(list2.get(i3), X509Certificate.class, "com.byted.broadcast.lite");
            sb.append("\n    ");
            sb.append(a((Certificate) x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size4 = a2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            b bVar2 = (b) ZeusTransformUtils.preCheckCast(a2.get(i4), b.class, "com.byted.broadcast.lite");
            sb.append("\n    ");
            sb.append(bVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    List<b> a(String str) {
        List<b> emptyList = Collections.emptyList();
        Iterator<b> it = this.b.iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
            if (bVar.a(str)) {
                if (emptyList.isEmpty()) {
                    emptyList = new ArrayList<>();
                }
                emptyList.add(bVar);
            }
        }
        return emptyList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g a(@Nullable glide.a_.i.c cVar) {
        return glide.a_.c_.a(this.c, cVar) ? this : new g(this.b, cVar);
    }

    public static String a(Certificate certificate) {
        if (!ZeusTransformUtils.instanceOf(certificate, X509Certificate.class)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + b((X509Certificate) ZeusTransformUtils.preCheckCast(certificate, X509Certificate.class, "com.byted.broadcast.lite")).b();
    }

    static g.f a(X509Certificate x509Certificate) {
        return g.f.a(x509Certificate.getPublicKey().getEncoded()).c();
    }

    static g.f b(X509Certificate x509Certificate) {
        return g.f.a(x509Certificate.getPublicKey().getEncoded()).d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificatePinner.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {
        final String a;
        final String b;
        final String c;

        /* renamed from: d, reason: collision with root package name */
        final g.f f1561d;

        boolean a(String str) {
            if (this.a.startsWith("*.")) {
                int indexOf = str.indexOf(46);
                if ((str.length() - indexOf) - 1 == this.b.length()) {
                    String str2 = this.b;
                    if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                        return true;
                    }
                }
                return false;
            }
            return str.equals(this.b);
        }

        public boolean equals(Object obj) {
            return ZeusTransformUtils.instanceOf(obj, b.class) && this.a.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).a) && this.c.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).c) && this.f1561d.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).f1561d);
        }

        public int hashCode() {
            return ((((527 + this.a.hashCode()) * 31) + this.c.hashCode()) * 31) + this.f1561d.hashCode();
        }

        public String toString() {
            return this.c + this.f1561d.b();
        }
    }

    /* compiled from: CertificatePinner.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private final List<b> a = new ArrayList();

        public g a() {
            return new g(new LinkedHashSet(this.a), null);
        }
    }
}
