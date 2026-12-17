package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.Properties;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ASN1Integer extends ASN1Primitive {
    public final byte[] bytes;
    public final int start;

    public ASN1Integer(long j) {
        this.bytes = BigInteger.valueOf(j).toByteArray();
        this.start = 0;
    }

    public static ASN1Integer getInstance(Object obj) {
        if (obj != null && !(obj instanceof ASN1Integer)) {
            if (obj instanceof byte[]) {
                try {
                    return (ASN1Integer) ASN1Primitive.fromByteArray((byte[]) obj);
                } catch (Exception e) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
        return (ASN1Integer) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int intValue(byte[] bArr, int i) {
        int length = bArr.length;
        int max = Math.max(i, length - 4);
        int i2 = bArr[max];
        while (true) {
            max++;
            if (max < length) {
                i2 = (i2 << 8) | (bArr[max] & 255);
            } else {
                return i2;
            }
        }
    }

    public static boolean isMalformed(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return true;
        }
        if (length == 1) {
            return false;
        }
        if (bArr[0] == (bArr[1] >> 7) && !Properties.isOverrideSet("com.android.org.bouncycastle.asn1.allow_unsafe_integer")) {
            return true;
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1Integer)) {
            return false;
        }
        return Arrays.areEqual(this.bytes, ((ASN1Integer) aSN1Primitive).bytes);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        aSN1OutputStream.writeEncoded(z, 2, this.bytes);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        byte[] bArr = this.bytes;
        return StreamUtil.calculateBodyLength(bArr.length) + 1 + bArr.length;
    }

    public final BigInteger getPositiveValue() {
        return new BigInteger(1, this.bytes);
    }

    public final BigInteger getValue() {
        return new BigInteger(this.bytes);
    }

    public final boolean hasValue(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (intValue(this.bytes, this.start) == bigInteger.intValue() && getValue().equals(bigInteger)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        return Arrays.hashCode(this.bytes);
    }

    public final int intValueExact() {
        byte[] bArr = this.bytes;
        int length = bArr.length;
        int i = this.start;
        if (length - i <= 4) {
            return intValue(bArr, i);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return false;
    }

    public final String toString() {
        return getValue().toString();
    }

    public ASN1Integer(BigInteger bigInteger) {
        this.bytes = bigInteger.toByteArray();
        this.start = 0;
    }

    public ASN1Integer(boolean z, byte[] bArr) {
        if (!isMalformed(bArr)) {
            this.bytes = z ? Arrays.clone(bArr) : bArr;
            int length = bArr.length - 1;
            int i = 0;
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
        throw new IllegalArgumentException("malformed integer");
    }

    public static ASN1Integer getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive aSN1Primitive = aSN1TaggedObject.obj.toASN1Primitive();
        if (!z && !(aSN1Primitive instanceof ASN1Integer)) {
            return new ASN1Integer(true, ASN1OctetString.getInstance(aSN1Primitive).string);
        }
        return getInstance(aSN1Primitive);
    }
}
