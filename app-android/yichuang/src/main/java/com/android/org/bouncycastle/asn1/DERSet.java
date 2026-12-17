package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DERSet extends ASN1Set {
    public int bodyLength;

    public DERSet() {
        this.bodyLength = -1;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        if (z) {
            aSN1OutputStream.write(49);
        }
        DEROutputStream dERSubStream = aSN1OutputStream.getDERSubStream();
        int length = this.elements.length;
        int i = 0;
        if (this.bodyLength < 0 && length <= 16) {
            ASN1Primitive[] aSN1PrimitiveArr = new ASN1Primitive[length];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                ASN1Primitive dERObject = this.elements[i3].toASN1Primitive().toDERObject();
                aSN1PrimitiveArr[i3] = dERObject;
                i2 += dERObject.encodedLength();
            }
            this.bodyLength = i2;
            aSN1OutputStream.writeLength(i2);
            while (i < length) {
                aSN1PrimitiveArr[i].encode(dERSubStream, true);
                i++;
            }
            return;
        }
        aSN1OutputStream.writeLength(getBodyLength$2());
        while (i < length) {
            this.elements[i].toASN1Primitive().toDERObject().encode(dERSubStream, true);
            i++;
        }
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        int bodyLength$2 = getBodyLength$2();
        return StreamUtil.calculateBodyLength(bodyLength$2) + 1 + bodyLength$2;
    }

    public final int getBodyLength$2() {
        if (this.bodyLength < 0) {
            int length = this.elements.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i += this.elements[i2].toASN1Primitive().toDERObject().encodedLength();
            }
            this.bodyLength = i;
        }
        return this.bodyLength;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Set, com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDERObject() {
        if (!this.isSorted) {
            return super.toDERObject();
        }
        return this;
    }

    public DERSet(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
        this.bodyLength = -1;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Set, com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDLObject() {
        return this;
    }
}
