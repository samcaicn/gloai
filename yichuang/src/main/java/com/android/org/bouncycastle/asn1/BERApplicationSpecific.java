package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class BERApplicationSpecific extends ASN1ApplicationSpecific {
    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        int i;
        if (this.isConstructed) {
            i = 96;
        } else {
            i = 64;
        }
        aSN1OutputStream.writeTag(z, i, this.tag);
        aSN1OutputStream.write(128);
        byte[] bArr = this.octets;
        aSN1OutputStream.write(bArr, 0, bArr.length);
        aSN1OutputStream.write(0);
        aSN1OutputStream.write(0);
    }
}
