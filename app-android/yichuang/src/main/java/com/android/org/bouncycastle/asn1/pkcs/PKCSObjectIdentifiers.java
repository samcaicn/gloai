package com.android.org.bouncycastle.asn1.pkcs;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_39_039.dex */
public interface PKCSObjectIdentifiers {
    public static final ASN1ObjectIdentifier certBag = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "10.1")), "3");
    public static final ASN1ObjectIdentifier data = new ASN1ObjectIdentifier("1.2.840.113549.1.7.1").intern();
    public static final ASN1ObjectIdentifier des_EDE3_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.3")), "7");
    public static final ASN1ObjectIdentifier dhKeyAgreement = new ASN1ObjectIdentifier(new ASN1ObjectIdentifier("1.2.840.113549.1.3"), "1");
    public static final ASN1ObjectIdentifier encryptedData = new ASN1ObjectIdentifier("1.2.840.113549.1.7.6").intern();
    public static final ASN1ObjectIdentifier id_PBES2 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.5")), "13");
    public static final ASN1ObjectIdentifier id_PBKDF2 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.5")), "12");
    public static final ASN1ObjectIdentifier id_RSAES_OAEP = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.1")), "7");
    public static final ASN1ObjectIdentifier id_RSASSA_PSS = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.1")), "10");
    public static final ASN1ObjectIdentifier id_alg_AEADChaCha20Poly1305 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.9")), "16").intern()), "3")), "18");
    public static final ASN1ObjectIdentifier id_alg_CMS3DESwrap = new ASN1ObjectIdentifier("1.2.840.113549.1.9.16.3.6");
    public static final ASN1ObjectIdentifier id_alg_CMSRC2wrap = new ASN1ObjectIdentifier("1.2.840.113549.1.9.16.3.7");
    public static final ASN1ObjectIdentifier id_hmacWithSHA1 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.2")), "7").intern();
    public static final ASN1ObjectIdentifier id_hmacWithSHA224 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.2")), "8").intern();
    public static final ASN1ObjectIdentifier id_hmacWithSHA256 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.2")), "9").intern();
    public static final ASN1ObjectIdentifier id_hmacWithSHA384 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.2")), "10").intern();
    public static final ASN1ObjectIdentifier id_hmacWithSHA512 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.2")), "11").intern();
    public static final ASN1ObjectIdentifier id_mgf1 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.1")), "8");
    public static final ASN1ObjectIdentifier keyBag = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "10.1")), "1");
    public static final ASN1ObjectIdentifier md5 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.2")), "5");
    public static final ASN1ObjectIdentifier pbeWithMD5AndDES_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.5")), "3");
    public static final ASN1ObjectIdentifier pbeWithMD5AndRC2_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.5")), "6");
    public static final ASN1ObjectIdentifier pbeWithSHA1AndDES_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.5")), "10");
    public static final ASN1ObjectIdentifier pbeWithSHA1AndRC2_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.5")), "11");
    public static final ASN1ObjectIdentifier pbeWithSHAAnd128BitRC2_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "1")), "5");
    public static final ASN1ObjectIdentifier pbeWithSHAAnd128BitRC4 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "1")), "1");
    public static final ASN1ObjectIdentifier pbeWithSHAAnd2_KeyTripleDES_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "1")), "4");
    public static final ASN1ObjectIdentifier pbeWithSHAAnd3_KeyTripleDES_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "1")), "3");
    public static final ASN1ObjectIdentifier pbeWithSHAAnd40BitRC2_CBC = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "1")), "6");
    public static final ASN1ObjectIdentifier pbeWithSHAAnd40BitRC4 = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "1")), "2");
    public static final ASN1ObjectIdentifier pkcs8ShroudedKeyBag = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "10.1")), "2");
    public static final ASN1ObjectIdentifier pkcs_12PbeIds = (new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.12")), "1"));
    public static final ASN1ObjectIdentifier pkcs_9_at_emailAddress = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.9")), "1").intern();
    public static final ASN1ObjectIdentifier pkcs_9_at_friendlyName = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.9")), "20").intern();
    public static final ASN1ObjectIdentifier pkcs_9_at_localKeyId = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.9")), "21").intern();
    public static final ASN1ObjectIdentifier pkcs_9_at_unstructuredAddress = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.9")), "8").intern();
    public static final ASN1ObjectIdentifier pkcs_9_at_unstructuredName = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.9")), "2").intern();
    public static final ASN1ObjectIdentifier rsaEncryption = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.1")), "1");
    public static final ASN1ObjectIdentifier signedData = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("1.2.840.113549.1.7.2");
    public static final ASN1ObjectIdentifier x509Certificate = new ASN1ObjectIdentifier((new ASN1ObjectIdentifier((new ASN1ObjectIdentifier("1.2.840.113549.1.9")), "22")), "1").intern();

}
