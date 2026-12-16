package com.android.org.bouncycastle.asn1;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class BERTaggedObject extends ASN1TaggedObject {
    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        Enumeration anonymousClass1;
        aSN1OutputStream.writeTag(z, 160, this.tagNo);
        aSN1OutputStream.write(128);
        boolean z2 = this.explicit;
        ASN1Encodable aSN1Encodable = this.obj;
        if (!z2) {
            if (aSN1Encodable instanceof ASN1OctetString) {
                if (aSN1Encodable instanceof BEROctetString) {
                    anonymousClass1 = ((BEROctetString) aSN1Encodable).getObjects();
                } else {
                    anonymousClass1 = new BEROctetString(((ASN1OctetString) aSN1Encodable).string, null).getObjects();
                }
            } else if (aSN1Encodable instanceof ASN1Sequence) {
                anonymousClass1 = ((ASN1Sequence) aSN1Encodable).getObjects();
            } else if (aSN1Encodable instanceof ASN1Set) {
                final ASN1Set aSN1Set = (ASN1Set) aSN1Encodable;
                aSN1Set.getClass();
                anonymousClass1 = new Enumeration() { // from class: com.android.org.bouncycastle.asn1.ASN1Set.1
                    public int pos = 0;

                    public AnonymousClass1() {
                    }

                    @Override // java.util.Enumeration
                    public final boolean hasMoreElements() {
                        if (this.pos < ASN1Set.this.elements.length) {
                            return true;
                        }
                        return false;
                    }

                    @Override // java.util.Enumeration
                    public final Object nextElement() {
                        int i = this.pos;
                        ASN1Encodable[] aSN1EncodableArr = ASN1Set.this.elements;
                        if (i < aSN1EncodableArr.length) {
                            this.pos = i + 1;
                            return aSN1EncodableArr[i];
                        }
                        throw new NoSuchElementException();
                    }
                };
            } else {
                throw new ASN1Exception("not implemented: ".concat(aSN1Encodable.getClass().getName()));
            }
            aSN1OutputStream.writeElements(anonymousClass1);
        } else {
            aSN1OutputStream.writePrimitive(aSN1Encodable.toASN1Primitive(), true);
        }
        aSN1OutputStream.write(0);
        aSN1OutputStream.write(0);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final int encodedLength() {
        int encodedLength = this.obj.toASN1Primitive().encodedLength();
        boolean z = this.explicit;
        int i = this.tagNo;
        if (z) {
            return StreamUtil.calculateBodyLength(encodedLength) + StreamUtil.calculateTagLength(i) + encodedLength;
        }
        return StreamUtil.calculateTagLength(i) + (encodedLength - 1);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        if (!this.explicit && !this.obj.toASN1Primitive().isConstructed()) {
            return false;
        }
        return true;
    }
}
