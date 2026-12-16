package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public interface X509ObjectIdentifiers {
    public static final ASN1ObjectIdentifier id_at_name;
    public static final ASN1ObjectIdentifier id_at_organizationIdentifier;
    public static final ASN1ObjectIdentifier id_at_telephoneNumber;
    public static final ASN1ObjectIdentifier id_ea_rsa;

    static {
        new ASN1ObjectIdentifier("2.5.4.3").intern();
        new ASN1ObjectIdentifier("2.5.4.6").intern();
        new ASN1ObjectIdentifier("2.5.4.7").intern();
        new ASN1ObjectIdentifier("2.5.4.8").intern();
        new ASN1ObjectIdentifier("2.5.4.10").intern();
        new ASN1ObjectIdentifier("2.5.4.11").intern();
        id_at_telephoneNumber = new ASN1ObjectIdentifier("2.5.4.20").intern();
        id_at_name = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.41");
        id_at_organizationIdentifier = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.97");
        new ASN1ObjectIdentifier("1.3.14.3.2.26").intern();
        new ASN1ObjectIdentifier("1.3.36.3.2.1").intern();
        new ASN1ObjectIdentifier("1.3.36.3.3.1.2").intern();
        id_ea_rsa = new ASN1ObjectIdentifier("2.5.8.1.1").intern();
        ASN1ObjectIdentifier aSN1ObjectIdentifier = new ASN1ObjectIdentifier("1.3.6.1.5.5.7");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "6.30");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "6.31");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "6.32");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "6.33");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "1");
        new ASN1ObjectIdentifier("2.5.29");
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "48");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "2").intern();
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "1").intern();
    }
}
