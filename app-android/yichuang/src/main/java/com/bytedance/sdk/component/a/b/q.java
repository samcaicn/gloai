package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: Handshake.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class q {
    private final ad a;
    private final h b;
    private final List<Certificate> c;
    private final List<Certificate> d;

    private q(ad adVar, h hVar, List<Certificate> list, List<Certificate> list2) {
        List<Certificate> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Certificate> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = adVar;
        this.b = hVar;
        this.c = list3;
        this.d = list4;
    }

    public static q a(SSLSession sSLSession) {
        String str;
        List emptyList;
        List emptyList2;
        SSLSession sSLSession2 = (SSLSession) ZeusTransformUtils.wrapperContextForParams(sSLSession, SSLSession.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Certificate[] certificateArr = null;
        try {
            str = sSLSession2.getCipherSuite();
        } catch (Exception unused) {
            str = null;
        }
        if (str == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        h a = h.a(str);
        String protocol = sSLSession2.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        ad a2 = ad.a(protocol);
        try {
            certificateArr = sSLSession2.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused2) {
        }
        if (certificateArr != null) {
            emptyList = com.bytedance.sdk.component.a.b.a_.c_.a(certificateArr);
        } else {
            emptyList = Collections.emptyList();
        }
        Certificate[] localCertificates = sSLSession2.getLocalCertificates();
        if (localCertificates != null) {
            emptyList2 = com.bytedance.sdk.component.a.b.a_.c_.a(localCertificates);
        } else {
            emptyList2 = Collections.emptyList();
        }
        return new q(a2, a, emptyList, emptyList2);
    }

    public ad a() {
        return this.a;
    }

    public h b() {
        return this.b;
    }

    public List<Certificate> c() {
        return this.c;
    }

    public List<Certificate> d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, q.class)) {
            return false;
        }
        q qVar = (q) ZeusTransformUtils.preCheckCast(obj, q.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.a.equals(qVar.a) && this.b.equals(qVar.b) && this.c.equals(qVar.c) && this.d.equals(qVar.d);
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }
}
