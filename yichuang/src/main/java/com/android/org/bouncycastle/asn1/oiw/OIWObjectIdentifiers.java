package com.android.org.bouncycastle.asn1.oiw;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public interface OIWObjectIdentifiers {
    public static final ASN1ObjectIdentifier desCBC;
    public static final ASN1ObjectIdentifier desCFB;
    public static final ASN1ObjectIdentifier desECB;
    public static final ASN1ObjectIdentifier desEDE;
    public static final ASN1ObjectIdentifier desOFB;
    public static final ASN1ObjectIdentifier dsaWithSHA1;
    public static final ASN1ObjectIdentifier idSHA1;

    static {
        new ASN1ObjectIdentifier("1.3.14.3.2.2");
        new ASN1ObjectIdentifier("1.3.14.3.2.3");
        new ASN1ObjectIdentifier("1.3.14.3.2.4");
        desECB = new ASN1ObjectIdentifier("1.3.14.3.2.6");
        desCBC = new ASN1ObjectIdentifier("1.3.14.3.2.7");
        desOFB = new ASN1ObjectIdentifier("1.3.14.3.2.8");
        desCFB = new ASN1ObjectIdentifier("1.3.14.3.2.9");
        desEDE = new ASN1ObjectIdentifier("1.3.14.3.2.17");
        idSHA1 = new ASN1ObjectIdentifier("1.3.14.3.2.26");
        dsaWithSHA1 = new ASN1ObjectIdentifier("1.3.14.3.2.27");
        new ASN1ObjectIdentifier("1.3.14.3.2.29");
        new ASN1ObjectIdentifier("1.3.14.7.2.1.1");
    }
}
