package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DEROutputStream extends ASN1OutputStream {
    @Override // com.android.org.bouncycastle.asn1.ASN1OutputStream
    public final void writePrimitive(ASN1Primitive aSN1Primitive, boolean z) {
        aSN1Primitive.toDERObject().encode(this, z);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1OutputStream
    public final DEROutputStream getDERSubStream() {
        return this;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1OutputStream
    public final ASN1OutputStream getDLSubStream() {
        return this;
    }
}
