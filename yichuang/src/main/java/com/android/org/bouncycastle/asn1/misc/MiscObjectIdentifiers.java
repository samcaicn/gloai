package com.android.org.bouncycastle.asn1.misc;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public interface MiscObjectIdentifiers {
    public static final ASN1ObjectIdentifier as_sys_sec_alg_ideaCBC;
    public static final ASN1ObjectIdentifier cast5CBC;
    public static final ASN1ObjectIdentifier cryptlib_algorithm_blowfish_CBC;
    public static final ASN1ObjectIdentifier cryptlib_algorithm_blowfish_CFB;
    public static final ASN1ObjectIdentifier cryptlib_algorithm_blowfish_ECB;
    public static final ASN1ObjectIdentifier cryptlib_algorithm_blowfish_OFB;
    public static final ASN1ObjectIdentifier id_alg_composite;
    public static final ASN1ObjectIdentifier netscapeCertType;
    public static final ASN1ObjectIdentifier netscapeRevocationURL;
    public static final ASN1ObjectIdentifier verisignCzagExtension;

    static {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = new ASN1ObjectIdentifier("2.16.840.1.113730.1");
        netscapeCertType = new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "1");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "2");
        netscapeRevocationURL = new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "3");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "4");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "7");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "8");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "12");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier, "13");
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = new ASN1ObjectIdentifier("2.16.840.1.113733.1");
        verisignCzagExtension = new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "6.3");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "6.9");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "6.11");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "6.13");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "6.15");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier2, "8.1");
        new ASN1ObjectIdentifier(new ASN1ObjectIdentifier("2.16.840.1.113719"), "1.9.4.1");
        ASN1ObjectIdentifier aSN1ObjectIdentifier3 = new ASN1ObjectIdentifier("1.2.840.113533.7");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier3, "65.0");
        cast5CBC = new ASN1ObjectIdentifier(aSN1ObjectIdentifier3, "66.10");
        new ASN1ObjectIdentifier("1.3.6.1.5.5.8.1.2");
        as_sys_sec_alg_ideaCBC = new ASN1ObjectIdentifier("1.3.6.1.4.1.188.7.1.1.2");
        ASN1ObjectIdentifier aSN1ObjectIdentifier4 = new ASN1ObjectIdentifier(new ASN1ObjectIdentifier("1.3.6.1.4.1.3029"), "1");
        cryptlib_algorithm_blowfish_ECB = new ASN1ObjectIdentifier(aSN1ObjectIdentifier4, "1.1");
        cryptlib_algorithm_blowfish_CBC = new ASN1ObjectIdentifier(aSN1ObjectIdentifier4, "1.2");
        cryptlib_algorithm_blowfish_CFB = new ASN1ObjectIdentifier(aSN1ObjectIdentifier4, "1.3");
        cryptlib_algorithm_blowfish_OFB = new ASN1ObjectIdentifier(aSN1ObjectIdentifier4, "1.4");
        ASN1ObjectIdentifier aSN1ObjectIdentifier5 = new ASN1ObjectIdentifier("1.3.6.1.4.1.1722.12.2");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "1.5");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "1.8");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "1.12");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "1.16");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "2.4");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "2.5");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "2.7");
        new ASN1ObjectIdentifier(aSN1ObjectIdentifier5, "2.8");
        new ASN1ObjectIdentifier("1.3.6.1.4.1.11591.4.11");
        id_alg_composite = new ASN1ObjectIdentifier("1.3.6.1.4.1.18227.2.1");
    }
}
