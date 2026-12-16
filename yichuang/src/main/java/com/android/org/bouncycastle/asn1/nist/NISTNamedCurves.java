package com.android.org.bouncycastle.asn1.nist;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.sec.SECObjectIdentifiers;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class NISTNamedCurves {
    public static final Hashtable objIds = new Hashtable();
    public static final Hashtable names = new Hashtable();

    static {
        defineCurve(SECObjectIdentifiers.sect571r1, "B-571");
        defineCurve(SECObjectIdentifiers.sect409r1, "B-409");
        defineCurve(SECObjectIdentifiers.sect283r1, "B-283");
        defineCurve(SECObjectIdentifiers.sect233r1, "B-233");
        defineCurve(SECObjectIdentifiers.sect163r2, "B-163");
        defineCurve(SECObjectIdentifiers.sect571k1, "K-571");
        defineCurve(SECObjectIdentifiers.sect409k1, "K-409");
        defineCurve(SECObjectIdentifiers.sect283k1, "K-283");
        defineCurve(SECObjectIdentifiers.sect233k1, "K-233");
        defineCurve(SECObjectIdentifiers.sect163k1, "K-163");
        defineCurve(SECObjectIdentifiers.secp521r1, "P-521");
        defineCurve(SECObjectIdentifiers.secp384r1, "P-384");
        defineCurve(SECObjectIdentifiers.secp256r1, "P-256");
        defineCurve(SECObjectIdentifiers.secp224r1, "P-224");
        defineCurve(SECObjectIdentifiers.secp192r1, "P-192");
    }

    public static void defineCurve(ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        objIds.put(str, aSN1ObjectIdentifier);
        names.put(aSN1ObjectIdentifier, str);
    }
}
