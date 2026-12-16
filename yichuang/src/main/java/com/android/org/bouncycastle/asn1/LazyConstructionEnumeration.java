package com.android.org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class LazyConstructionEnumeration implements Enumeration {
    public final ASN1InputStream aIn;
    public ASN1Primitive nextObj = readObject();

    public LazyConstructionEnumeration(byte[] bArr) {
        this.aIn = new ASN1InputStream(new ByteArrayInputStream(bArr), bArr.length, true);
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        if (this.nextObj != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        ASN1Primitive aSN1Primitive = this.nextObj;
        if (aSN1Primitive != null) {
            this.nextObj = readObject();
            return aSN1Primitive;
        }
        throw new NoSuchElementException();
    }

    public final ASN1Primitive readObject() {
        try {
            return this.aIn.readObject();
        } catch (IOException e) {
            throw new ASN1ParsingException("malformed DER construction: " + e, e);
        }
    }
}
