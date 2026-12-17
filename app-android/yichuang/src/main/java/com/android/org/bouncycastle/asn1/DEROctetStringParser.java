package com.android.org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DEROctetStringParser implements ASN1OctetStringParser {
    public DefiniteLengthInputStream stream;

    @Override // com.android.org.bouncycastle.asn1.InMemoryRepresentable
    public final ASN1Primitive getLoadedObject() {
        return new ASN1OctetString(this.stream.toByteArray());
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1OctetStringParser
    public final InputStream getOctetStream() {
        return this.stream;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }
}
