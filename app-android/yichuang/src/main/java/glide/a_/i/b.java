package glide.a_.i;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* compiled from: BasicTrustRootIndex.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b implements e {
    private final Map<X500Principal, Set<X509Certificate>> a = new LinkedHashMap();

    public b(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(subjectX500Principal), Set.class, "com.byted.broadcast.lite");
            if (set == null) {
                set = new LinkedHashSet<>(1);
                this.a.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    @Override // glide.a_.i.e
    public X509Certificate a(X509Certificate x509Certificate) {
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(x509Certificate.getIssuerX500Principal()), Set.class, "com.byted.broadcast.lite");
        if (set == null) {
            return null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            X509Certificate x509Certificate2 = (X509Certificate) ZeusTransformUtils.preCheckCast(it.next(), X509Certificate.class, "com.byted.broadcast.lite");
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                return x509Certificate2;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, b.class) && ((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
