package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.util.Arrays;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ASN1Enumerated extends ASN1Primitive {
    public static final ASN1Enumerated[] cache = new ASN1Enumerated[12];
    public final byte[] bytes;
    public final int start;

    public ASN1Enumerated(int i) {
        if (i >= 0) {
            this.bytes = BigInteger.valueOf(i).toByteArray();
            this.start = 0;
            return;
        }
        throw new IllegalArgumentException("enumerated must be non-negative");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ASN1Enumerated getInstance(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive != 0 && !(aSN1Primitive instanceof ASN1Enumerated)) {
            if (aSN1Primitive instanceof byte[]) {
                try {
                    return (ASN1Enumerated) ASN1Primitive.fromByteArray((byte[]) aSN1Primitive);
                } catch (Exception e) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(aSN1Primitive.getClass().getName()));
        }
        return (ASN1Enumerated) aSN1Primitive;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1Enumerated)) {
            return false;
        }
        return Arrays.areEqual(this.bytes, ((ASN1Enumerated) aSN1Primitive).bytes);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        aSN1OutputStream.writeEncoded(z, 10, this.bytes);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        byte[] bArr = this.bytes;
        return StreamUtil.calculateBodyLength(bArr.length) + 1 + bArr.length;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        return Arrays.hashCode(this.bytes);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return false;
    }

    public ASN1Enumerated(byte[] bArr) {
        if (!ASN1Integer.isMalformed(bArr)) {
            int i = 0;
            if ((bArr[0] & 128) == 0) {
                this.bytes = Arrays.clone(bArr);
                int length = bArr.length - 1;
                while (i < length) {
                    int i2 = i + 1;
                    if (bArr[i] != (bArr[i2] >> 7)) {
                        break;
                    } else {
                        i = i2;
                    }
                }
                this.start = i;
                return;
            }
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        throw new IllegalArgumentException("malformed enumerated");
    }
}
