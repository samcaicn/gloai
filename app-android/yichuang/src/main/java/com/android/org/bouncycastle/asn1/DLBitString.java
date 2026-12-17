package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DLBitString extends ASN1BitString {
    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        byte b = (byte) this.padBits;
        if (z) {
            aSN1OutputStream.write(3);
        } else {
            aSN1OutputStream.getClass();
        }
        byte[] bArr = this.data;
        aSN1OutputStream.writeLength(bArr.length + 1);
        aSN1OutputStream.write(b);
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

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDLObject() {
        return this;
    }
}
