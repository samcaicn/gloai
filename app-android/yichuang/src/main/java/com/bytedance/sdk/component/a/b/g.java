package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: CertificatePinner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g {
    public static final g a = new a().a();
    private final Set<b> b;
    private final com.bytedance.sdk.component.a.b.a.i.c c;

    g(Set<b> set, com.bytedance.sdk.component.a.b.a.i.c cVar) {
        this.b = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, g.class) && com.bytedance.sdk.component.a.b.a.c.a(this.c, ((g) ZeusTransformUtils.preCheckCast(obj, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c) && this.b.equals(((g) ZeusTransformUtils.preCheckCast(obj, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b);
    }

    public int hashCode() {
        com.bytedance.sdk.component.a.b.a.i.c cVar = this.c;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.b.hashCode();
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<Certificate> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<b> a2 = a(str);
        if (a2.isEmpty()) {
            return;
        }
        com.bytedance.sdk.component.a.b.a.i.c cVar = this.c;
        if (cVar != null) {
            list2 = cVar.a(list2, str);
        }
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) ZeusTransformUtils.preCheckCast(list2.get(i), X509Certificate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int size2 = a2.size();
            com.bytedance.sdk.component.a.a.f fVar = null;
            com.bytedance.sdk.component.a.a.f fVar2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(a2.get(i2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (bVar.c.equals("sha256/")) {
                    if (fVar == null) {
                        fVar = b(x509Certificate);
                    }
                    if (bVar.d.equals(fVar)) {
                        return;
                    }
                } else if (bVar.c.equals("sha1/")) {
                    if (fVar2 == null) {
                        fVar2 = a(x509Certificate);
                    }
                    if (bVar.d.equals(fVar2)) {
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
            X509Certificate x509Certificate2 = (X509Certificate) ZeusTransformUtils.preCheckCast(list2.get(i3), X509Certificate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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
            b bVar2 = (b) ZeusTransformUtils.preCheckCast(a2.get(i4), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            sb.append("\n    ");
            sb.append(bVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    List<b> a(String str) {
        List<b> emptyList = Collections.emptyList();
        Iterator<b> it = this.b.iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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
    public g a(com.bytedance.sdk.component.a.b.a.i.c cVar) {
        return com.bytedance.sdk.component.a.b.a.c.a(this.c, cVar) ? this : new g(this.b, cVar);
    }

    public static String a(Certificate certificate) {
        if (!ZeusTransformUtils.instanceOf(certificate, X509Certificate.class)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + b((X509Certificate) ZeusTransformUtils.preCheckCast(certificate, X509Certificate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
    }

    static com.bytedance.sdk.component.a.a.f a(X509Certificate x509Certificate) {
        return com.bytedance.sdk.component.a.a.f.a(x509Certificate.getPublicKey().getEncoded()).c();
    }

    static com.bytedance.sdk.component.a.a.f b(X509Certificate x509Certificate) {
        return com.bytedance.sdk.component.a.a.f.a(x509Certificate.getPublicKey().getEncoded()).d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertificatePinner.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        final String a;
        final String b;
        final String c;
        final com.bytedance.sdk.component.a.a.f d;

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
            return ZeusTransformUtils.instanceOf(obj, b.class) && this.a.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a) && this.c.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c) && this.d.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d);
        }

        public int hashCode() {
            return ((((527 + this.a.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return this.c + this.d.b();
        }
    }

    /* compiled from: CertificatePinner.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private final List<b> a = new ArrayList();

        public g a() {
            return new g(new LinkedHashSet(this.a), null);
        }
    }
}
