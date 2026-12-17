package com.android.org.bouncycastle.asn1;

import java.io.IOException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DLSetParser implements ASN1SetParser {
    public ASN1StreamParser _parser;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.org.bouncycastle.asn1.ASN1Set, com.android.org.bouncycastle.asn1.DLSet, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.InMemoryRepresentable
    public final ASN1Primitive getLoadedObject() {
        var aSN1Set = new ASN1Set(this._parser.readVector(), false);
        aSN1Set.bodyLength = -1;
        return aSN1Set;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage(), e);
        }
    }
}
