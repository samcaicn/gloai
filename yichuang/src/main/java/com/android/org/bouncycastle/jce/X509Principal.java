package com.android.org.bouncycastle.jce;

import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x509.X509Name;
import java.io.IOException;
import java.security.Principal;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class X509Principal extends X509Name implements Principal {
    public X509Principal(X500Name x500Name) {
        super(x500Name.rdnSeq);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Object
    public final byte[] getEncoded() {
        try {
            return getEncoded("DER");
        } catch (IOException e) {
            throw new RuntimeException(e.toString());
        }
    }
}
