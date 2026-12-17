package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class DERBitString extends ASN1BitString {
    /* JADX WARN: Type inference failed for: r0v5, types: [com.android.org.bouncycastle.asn1.DERBitString, com.android.org.bouncycastle.asn1.ASN1BitString] */
    public static DERBitString getInstance(Object obj) {
        if (obj != null && !(obj instanceof DERBitString)) {
            if (obj instanceof DLBitString) {
                DLBitString dLBitString = (DLBitString) obj;
                return new ASN1BitString(dLBitString.data, dLBitString.padBits);
            }
            if (obj instanceof byte[]) {
                try {
                    return (DERBitString) ASN1Primitive.fromByteArray((byte[]) obj);
                } catch (Exception e) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
        return (DERBitString) obj;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        byte[] bArr = this.data;
        int length = bArr.length;
        int i = this.padBits;
        if (length != 0 && i != 0) {
            int i2 = length - 1;
            byte b = bArr[i2];
            byte b2 = (byte) ((255 << i) & b);
            if (b != b2) {
                byte b3 = (byte) i;
                if (z) {
                    aSN1OutputStream.write(3);
                }
                aSN1OutputStream.writeLength(length + 1);
                aSN1OutputStream.write(b3);
                aSN1OutputStream.write(bArr, 0, i2);
                aSN1OutputStream.write(b2);
                return;
            }
        }
        byte b4 = (byte) i;
        if (z) {
            aSN1OutputStream.write(3);
        } else {
            aSN1OutputStream.getClass();
        }
        aSN1OutputStream.writeLength(bArr.length + 1);
        aSN1OutputStream.write(b4);
        aSN1OutputStream.write(bArr, 0, bArr.length);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        byte[] bArr = this.data;
        return StreamUtil.calculateBodyLength(bArr.length + 1) + 1 + bArr.length + 1;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [com.android.org.bouncycastle.asn1.DERBitString, com.android.org.bouncycastle.asn1.ASN1BitString] */
    public static DERBitString getInstance(ASN1TaggedObject aSN1TaggedObject) {
        ASN1Primitive aSN1Primitive = aSN1TaggedObject.obj.toASN1Primitive();
        if (aSN1Primitive instanceof DERBitString) {
            return getInstance(aSN1Primitive);
        }
        byte[] bArr = ASN1OctetString.getInstance(aSN1Primitive).string;
        if (bArr.length >= 1) {
            byte b = bArr[0];
            int length = bArr.length - 1;
            byte[] bArr2 = new byte[length];
            if (length != 0) {
                System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
            }
            return new ASN1BitString(bArr2, b);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1BitString, com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDERObject() {
        return this;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDLObject() {
        return this;
    }
}
