package com.volcengine.zeus.g;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class p extends r {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f74490a;

    /* renamed from: b, reason: collision with root package name */
    private int f74491b;

    public p(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f74491b = -1;
        this.f74490a = bArr;
    }

    @Override // java.security.cert.Certificate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        try {
            return Arrays.equals(getEncoded(), ((p) obj).getEncoded());
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    @Override // com.volcengine.zeus.g.r, java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.f74490a;
    }

    @Override // java.security.cert.Certificate
    public final int hashCode() {
        if (this.f74491b == -1) {
            try {
                this.f74491b = Arrays.hashCode(getEncoded());
            } catch (CertificateEncodingException unused) {
                this.f74491b = 0;
            }
        }
        return this.f74491b;
    }
}
