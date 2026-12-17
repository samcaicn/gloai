package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Enumerated;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.util.Integers;
import java.math.BigInteger;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class CRLReason extends ASN1Object {
    public static final String[] reasonString = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};
    public static final Hashtable table = new Hashtable();
    public ASN1Enumerated value;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.org.bouncycastle.asn1.x509.CRLReason, java.lang.Object] */
    public static CRLReason getInstance(ASN1Enumerated aSN1Enumerated) {
        if (aSN1Enumerated instanceof CRLReason) {
            return (CRLReason) aSN1Enumerated;
        }
        if (aSN1Enumerated != 0) {
            ASN1Enumerated aSN1Enumerated2 = ASN1Enumerated.getInstance(aSN1Enumerated);
            byte[] bArr = aSN1Enumerated2.bytes;
            int length = bArr.length;
            int i = aSN1Enumerated2.start;
            if (length - i <= 4) {
                int intValue = ASN1Integer.intValue(bArr, i);
                Integer valueOf = Integers.valueOf(intValue);
                Hashtable hashtable = table;
                if (!hashtable.containsKey(valueOf)) {
                    var obj = new Object();
                    obj.value = new ASN1Enumerated(intValue);
                    hashtable.put(valueOf, obj);
                }
                return (CRLReason) hashtable.get(valueOf);
            }
            throw new ArithmeticException("ASN.1 Enumerated out of int range");
        }
        return null;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return this.value;
    }

    public final String toString() {
        String str;
        ASN1Enumerated aSN1Enumerated = this.value;
        aSN1Enumerated.getClass();
        int intValue = new BigInteger(aSN1Enumerated.bytes).intValue();
        if (intValue >= 0 && intValue <= 10) {
            str = reasonString[intValue];
        } else {
            str = "invalid";
        }
        return "CRLReason: " + str;
    }
}
