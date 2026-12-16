package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DLSequence extends ASN1Sequence {
    public int bodyLength;

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        if (z) {
            aSN1OutputStream.write(48);
        }
        ASN1OutputStream dLSubStream = aSN1OutputStream.getDLSubStream();
        int length = this.elements.length;
        int i = 0;
        if (this.bodyLength < 0 && length <= 16) {
            ASN1Primitive[] aSN1PrimitiveArr = new ASN1Primitive[length];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                ASN1Primitive dLObject = this.elements[i3].toASN1Primitive().toDLObject();
                aSN1PrimitiveArr[i3] = dLObject;
                i2 += dLObject.encodedLength();
            }
            this.bodyLength = i2;
            aSN1OutputStream.writeLength(i2);
            while (i < length) {
                dLSubStream.writePrimitive(aSN1PrimitiveArr[i], true);
                i++;
            }
            return;
        }
        aSN1OutputStream.writeLength(getBodyLength$1());
        while (i < length) {
            dLSubStream.writePrimitive(this.elements[i].toASN1Primitive(), true);
            i++;
        }
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        int bodyLength$1 = getBodyLength$1();
        return StreamUtil.calculateBodyLength(bodyLength$1) + 1 + bodyLength$1;
    }

    public final int getBodyLength$1() {
        if (this.bodyLength < 0) {
            int length = this.elements.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i += this.elements[i2].toASN1Primitive().toDLObject().encodedLength();
            }
            this.bodyLength = i;
        }
        return this.bodyLength;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDLObject() {
        return this;
    }
}
