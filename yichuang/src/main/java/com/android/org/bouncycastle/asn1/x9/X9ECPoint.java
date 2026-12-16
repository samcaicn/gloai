package com.android.org.bouncycastle.asn1.x9;

import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.DEROctetString;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.util.Arrays;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class X9ECPoint extends ASN1Object {
    public final ECCurve c;
    public final DEROctetString encoding;
    public ECPoint p;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.org.bouncycastle.asn1.ASN1OctetString, com.android.org.bouncycastle.asn1.DEROctetString] */
    public X9ECPoint(ECCurve eCCurve, byte[] bArr) {
        this.c = eCCurve;
        this.encoding = new ASN1OctetString(Arrays.clone(bArr));
    }

    public synchronized ECPoint getPoint() {
        try {
            if (this.p == null) {
                this.p = this.c.decodePoint(this.encoding.string).normalize();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.p;
    }

    public byte[] getPointEncoding() {
        return Arrays.clone(this.encoding.string);
    }

    public boolean isPointCompressed() {
        byte[] bArr = this.encoding.string;
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        byte b = bArr[0];
        if (b != 2 && b != 3) {
            return false;
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return this.encoding;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.ASN1OctetString, com.android.org.bouncycastle.asn1.DEROctetString] */
    public X9ECPoint(ECPoint eCPoint, boolean z) {
        this.p = eCPoint.normalize();
        this.encoding = new ASN1OctetString(eCPoint.getEncoded(z));
    }

    public X9ECPoint(ECCurve eCCurve, ASN1OctetString aSN1OctetString) {
        this(eCCurve, aSN1OctetString.string);
    }
}
