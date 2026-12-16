package com.bytedance.sdk.component.a.b.a.i;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* compiled from: BasicTrustRootIndex.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b implements f {
    private final Map<X500Principal, Set<X509Certificate>> a = new LinkedHashMap();

    public b(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(subjectX500Principal), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (set == null) {
                set = new LinkedHashSet<>(1);
                this.a.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    @Override // com.bytedance.sdk.component.a.b.a.i.f
    public X509Certificate a(X509Certificate x509Certificate) {
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(x509Certificate.getIssuerX500Principal()), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (set == null) {
            return null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            X509Certificate x509Certificate2 = (X509Certificate) ZeusTransformUtils.preCheckCast(it.next(), X509Certificate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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
        return ZeusTransformUtils.instanceOf(obj, b.class) && ((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
