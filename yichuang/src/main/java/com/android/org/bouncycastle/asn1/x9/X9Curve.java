package com.android.org.bouncycastle.asn1.x9;

import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.math.ec.ECAlgorithms;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.util.Arrays;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class X9Curve extends ASN1Object implements X9ObjectIdentifiers {
    public final ECCurve curve;
    public final ASN1ObjectIdentifier fieldIdentifier;
    public final byte[] seed;

    public X9Curve(ECCurve eCCurve, byte[] bArr) {
        this.fieldIdentifier = null;
        this.curve = eCCurve;
        this.seed = Arrays.clone(bArr);
        if (ECAlgorithms.isFpCurve(eCCurve)) {
            this.fieldIdentifier = X9ObjectIdentifiers.prime_field;
        } else {
            if (ECAlgorithms.isF2mCurve(eCCurve)) {
                this.fieldIdentifier = X9ObjectIdentifiers.characteristic_two_field;
                return;
            }
            throw new IllegalArgumentException("This type of ECCurve is not implemented");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005e  */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.org.bouncycastle.asn1.ASN1Primitive toASN1Primitive() {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.asn1.x9.X9Curve.toASN1Primitive():com.android.org.bouncycastle.asn1.ASN1Primitive");
    }
}
