package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: Handshake.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class r {
    private final af a;
    private final h b;
    private final List<Certificate> c;

    /* renamed from: d, reason: collision with root package name */
    private final List<Certificate> f1583d;

    private r(af afVar, h hVar, List<Certificate> list, List<Certificate> list2) {
        List<Certificate> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<Certificate> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.a = afVar;
        this.b = hVar;
        this.c = list3;
        this.f1583d = list4;
    }

    public static r a(SSLSession sSLSession) {
        Certificate[] certificateArr;
        List emptyList;
        List emptyList2;
        SSLSession sSLSession2 = (SSLSession) ZeusTransformUtils.wrapperContextForParams(sSLSession, SSLSession.class, "com.byted.broadcast.lite");
        String cipherSuite = sSLSession2.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        h a = h.a(cipherSuite);
        String protocol = sSLSession2.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        af a2 = af.a(protocol);
        try {
            certificateArr = sSLSession2.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            certificateArr = null;
        }
        if (certificateArr != null) {
            emptyList = glide.a_.c_.a(certificateArr);
        } else {
            emptyList = Collections.emptyList();
        }
        Certificate[] localCertificates = sSLSession2.getLocalCertificates();
        if (localCertificates != null) {
            emptyList2 = glide.a_.c_.a(localCertificates);
        } else {
            emptyList2 = Collections.emptyList();
        }
        return new r(a2, a, emptyList, emptyList2);
    }

    public af a() {
        return this.a;
    }

    public h b() {
        return this.b;
    }

    public List<Certificate> c() {
        return this.c;
    }

    public List<Certificate> d() {
        return this.f1583d;
    }

    public boolean equals(@Nullable Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, r.class)) {
            return false;
        }
        r rVar = (r) ZeusTransformUtils.preCheckCast(obj, r.class, "com.byted.broadcast.lite");
        return this.a.equals(rVar.a) && this.b.equals(rVar.b) && this.c.equals(rVar.c) && this.f1583d.equals(rVar.f1583d);
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.f1583d.hashCode();
    }
}
