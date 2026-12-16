package com.android.org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DLExternal extends ASN1External {
    public DLExternal(ASN1EncodableVector aSN1EncodableVector) {
        int i = 0;
        ASN1Primitive objFromVector = ASN1External.getObjFromVector(aSN1EncodableVector, 0);
        if (objFromVector instanceof ASN1ObjectIdentifier) {
            this.directReference = (ASN1ObjectIdentifier) objFromVector;
            objFromVector = ASN1External.getObjFromVector(aSN1EncodableVector, 1);
            i = 1;
        }
        if (objFromVector instanceof ASN1Integer) {
            this.indirectReference = (ASN1Integer) objFromVector;
            i++;
            objFromVector = ASN1External.getObjFromVector(aSN1EncodableVector, i);
        }
        if (!(objFromVector instanceof ASN1TaggedObject)) {
            this.dataValueDescriptor = objFromVector;
            i++;
            objFromVector = ASN1External.getObjFromVector(aSN1EncodableVector, i);
        }
        if (aSN1EncodableVector.elementCount == i + 1) {
            if (objFromVector instanceof ASN1TaggedObject) {
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objFromVector;
                int i2 = aSN1TaggedObject.tagNo;
                if (i2 >= 0 && i2 <= 2) {
                    this.encoding = i2;
                    this.externalContent = aSN1TaggedObject.obj.toASN1Primitive();
                    return;
                } else {
                    throw new IllegalArgumentException("invalid encoding value: " + i2);
                }
            }
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        throw new IllegalArgumentException("input vector too large");
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASN1ObjectIdentifier aSN1ObjectIdentifier = this.directReference;
        if (aSN1ObjectIdentifier != null) {
            byteArrayOutputStream.write(aSN1ObjectIdentifier.getEncoded("DL"));
        }
        ASN1Integer aSN1Integer = this.indirectReference;
        if (aSN1Integer != null) {
            byteArrayOutputStream.write(aSN1Integer.getEncoded("DL"));
        }
        ASN1Primitive aSN1Primitive = this.dataValueDescriptor;
        if (aSN1Primitive != null) {
            byteArrayOutputStream.write(aSN1Primitive.getEncoded("DL"));
        }
        byteArrayOutputStream.write(new ASN1TaggedObject(true, this.encoding, this.externalContent).getEncoded("DL"));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        aSN1OutputStream.writeTag(z, 32, 8);
        aSN1OutputStream.writeLength(byteArray.length);
        aSN1OutputStream.write(byteArray, 0, byteArray.length);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        return getEncoded().length;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final ASN1Primitive toDLObject() {
        return this;
    }
}
