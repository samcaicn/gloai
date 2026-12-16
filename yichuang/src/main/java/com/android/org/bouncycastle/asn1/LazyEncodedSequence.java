package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.asn1.ASN1Sequence;
import java.util.Enumeration;
import java.util.Iterator;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class LazyEncodedSequence extends ASN1Sequence {
    public byte[] encoded;

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final synchronized void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        try {
            byte[] bArr = this.encoded;
            if (bArr != null) {
                aSN1OutputStream.writeEncoded(z, 48, bArr);
            } else {
                super.toDLObject().encode(aSN1OutputStream, z);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final synchronized int encodedLength() {
        byte[] bArr = this.encoded;
        if (bArr != null) {
            return StreamUtil.calculateBodyLength(bArr.length) + 1 + this.encoded.length;
        }
        return super.toDLObject().encodedLength();
    }

    public final void force() {
        boolean z;
        if (this.encoded != null) {
            ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[10];
            LazyConstructionEnumeration lazyConstructionEnumeration = new LazyConstructionEnumeration(this.encoded);
            int i = 0;
            boolean z2 = false;
            while (lazyConstructionEnumeration.hasMoreElements()) {
                ASN1Primitive aSN1Primitive = (ASN1Primitive) lazyConstructionEnumeration.nextElement();
                if (aSN1Primitive != null) {
                    int i2 = i + 1;
                    if (i2 > aSN1EncodableArr.length) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z | z2) {
                        ASN1Encodable[] aSN1EncodableArr2 = new ASN1Encodable[Math.max(aSN1EncodableArr.length, (i2 >> 1) + i2)];
                        System.arraycopy(aSN1EncodableArr, 0, aSN1EncodableArr2, 0, i);
                        aSN1EncodableArr = aSN1EncodableArr2;
                        z2 = false;
                    }
                    aSN1EncodableArr[i] = aSN1Primitive;
                    i = i2;
                } else {
                    throw new NullPointerException("'element' cannot be null");
                }
            }
            if (i == 0) {
                aSN1EncodableArr = ASN1EncodableVector.EMPTY_ELEMENTS;
            } else if (aSN1EncodableArr.length != i) {
                ASN1Encodable[] aSN1EncodableArr3 = new ASN1Encodable[i];
                System.arraycopy(aSN1EncodableArr, 0, aSN1EncodableArr3, 0, i);
                aSN1EncodableArr = aSN1EncodableArr3;
            }
            this.elements = aSN1EncodableArr;
            this.encoded = null;
        }
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence
    public final synchronized ASN1Encodable getObjectAt(int i) {
        force();
        return this.elements[i];
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence
    public final synchronized Enumeration getObjects() {
        byte[] bArr = this.encoded;
        if (bArr != null) {
            return new LazyConstructionEnumeration(bArr);
        }
        return new ASN1Sequence.AnonymousClass1();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final synchronized int hashCode() {
        force();
        return super.hashCode();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence, java.lang.Iterable
    public final synchronized Iterator iterator() {
        force();
        return super.iterator();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence
    public final synchronized int size() {
        force();
        return this.elements.length;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence
    public final ASN1Encodable[] toArrayInternal() {
        force();
        return this.elements;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.ASN1Primitive
    public final synchronized ASN1Primitive toDERObject() {
        force();
        return super.toDERObject();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.ASN1Primitive
    public final synchronized ASN1Primitive toDLObject() {
        force();
        return super.toDLObject();
    }
}
