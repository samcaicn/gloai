package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.util.Arrays;
import java.io.IOException;
import java.util.Iterator;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ASN1Set extends ASN1Primitive implements Iterable {
    public final ASN1Encodable[] elements;
    public final boolean isSorted;

    public ASN1Set() {
        this.elements = ASN1EncodableVector.EMPTY_ELEMENTS;
        this.isSorted = true;
    }

    public static byte[] getDEREncoded(ASN1Encodable aSN1Encodable) {
        try {
            return aSN1Encodable.toASN1Primitive().getEncoded("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static ASN1Set getInstance(Object obj) {
        if (obj != null && !(obj instanceof ASN1Set)) {
            if (obj instanceof ASN1SetParser) {
                return getInstance(((ASN1SetParser) obj).toASN1Primitive());
            }
            if (obj instanceof byte[]) {
                try {
                    return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
                } catch (IOException e) {
                    throw new IllegalArgumentException("failed to construct set from byte[]: " + e.getMessage());
                }
            }
            if (obj instanceof ASN1Encodable) {
                ASN1Primitive aSN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
                if (aSN1Primitive instanceof ASN1Set) {
                    return (ASN1Set) aSN1Primitive;
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
        }
        return (ASN1Set) obj;
    }

    public static boolean lessThanOrEqual(byte[] bArr, byte[] bArr2) {
        int i = bArr[0] & (-33);
        int i2 = bArr2[0] & (-33);
        if (i != i2) {
            if (i >= i2) {
                return false;
            }
            return true;
        }
        int min = Math.min(bArr.length, bArr2.length) - 1;
        for (int i3 = 1; i3 < min; i3++) {
            byte b = bArr[i3];
            byte b2 = bArr2[i3];
            if (b != b2) {
                if ((b & 255) >= (b2 & 255)) {
                    return false;
                }
                return true;
            }
        }
        if ((bArr[min] & 255) > (bArr2[min] & 255)) {
            return false;
        }
        return true;
    }

    public static void sort(ASN1Encodable[] aSN1EncodableArr) {
        int i;
        int length = aSN1EncodableArr.length;
        if (length < 2) {
            return;
        }
        ASN1Encodable aSN1Encodable = aSN1EncodableArr[0];
        ASN1Encodable aSN1Encodable2 = aSN1EncodableArr[1];
        byte[] dEREncoded = getDEREncoded(aSN1Encodable);
        byte[] dEREncoded2 = getDEREncoded(aSN1Encodable2);
        if (lessThanOrEqual(dEREncoded2, dEREncoded)) {
            aSN1Encodable2 = aSN1Encodable;
            aSN1Encodable = aSN1Encodable2;
            dEREncoded2 = dEREncoded;
            dEREncoded = dEREncoded2;
        }
        for (int i2 = 2; i2 < length; i2++) {
            ASN1Encodable aSN1Encodable3 = aSN1EncodableArr[i2];
            byte[] dEREncoded3 = getDEREncoded(aSN1Encodable3);
            if (lessThanOrEqual(dEREncoded2, dEREncoded3)) {
                aSN1EncodableArr[i2 - 2] = aSN1Encodable;
                aSN1Encodable = aSN1Encodable2;
                dEREncoded = dEREncoded2;
                aSN1Encodable2 = aSN1Encodable3;
                dEREncoded2 = dEREncoded3;
            } else if (lessThanOrEqual(dEREncoded, dEREncoded3)) {
                aSN1EncodableArr[i2 - 2] = aSN1Encodable;
                aSN1Encodable = aSN1Encodable3;
                dEREncoded = dEREncoded3;
            } else {
                int i3 = i2 - 1;
                while (true) {
                    i = i3 - 1;
                    if (i <= 0) {
                        break;
                    }
                    ASN1Encodable aSN1Encodable4 = aSN1EncodableArr[i3 - 2];
                    if (lessThanOrEqual(getDEREncoded(aSN1Encodable4), dEREncoded3)) {
                        break;
                    }
                    aSN1EncodableArr[i] = aSN1Encodable4;
                    i3 = i;
                }
                aSN1EncodableArr[i] = aSN1Encodable3;
            }
        }
        aSN1EncodableArr[length - 2] = aSN1Encodable;
        aSN1EncodableArr[length - 1] = aSN1Encodable2;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1Set)) {
            return false;
        }
        ASN1Set aSN1Set = (ASN1Set) aSN1Primitive;
        int length = this.elements.length;
        if (aSN1Set.elements.length != length) {
            return false;
        }
        DERSet dERSet = (DERSet) toDERObject();
        DERSet dERSet2 = (DERSet) aSN1Set.toDERObject();
        for (int i = 0; i < length; i++) {
            ASN1Primitive aSN1Primitive2 = dERSet.elements[i].toASN1Primitive();
            ASN1Primitive aSN1Primitive3 = dERSet2.elements[i].toASN1Primitive();
            if (aSN1Primitive2 != aSN1Primitive3 && !aSN1Primitive2.asn1Equals(aSN1Primitive3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        int length = this.elements.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i += this.elements[length].toASN1Primitive().hashCode();
            } else {
                return i;
            }
        }
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new Arrays.Iterator(ASN1EncodableVector.cloneElements(this.elements));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.ASN1Set, com.android.org.bouncycastle.asn1.DERSet, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDERObject() {
        ASN1Encodable[] aSN1EncodableArr;
        if (this.isSorted) {
            aSN1EncodableArr = this.elements;
        } else {
            aSN1EncodableArr = (ASN1Encodable[]) this.elements.clone();
            sort(aSN1EncodableArr);
        }
        var aSN1Set = new ASN1Set(true, aSN1EncodableArr);
        aSN1Set.bodyLength = -1;
        return aSN1Set;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDLObject() {
        return new DLSet(this.isSorted, this.elements);
    }

    public final String toString() {
        int length = this.elements.length;
        if (length == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i = 0;
        while (true) {
            stringBuffer.append(this.elements[i]);
            i++;
            if (i >= length) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public ASN1Set(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null) {
            this.elements = new ASN1Encodable[]{aSN1Encodable};
            this.isSorted = true;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public ASN1Set(ASN1EncodableVector aSN1EncodableVector, boolean z) {
        int i;
        if (aSN1EncodableVector != null) {
            boolean z2 = true;
            ASN1Encodable[] aSN1EncodableArr = ASN1EncodableVector.EMPTY_ELEMENTS;
            if (z && (i = aSN1EncodableVector.elementCount) >= 2) {
                if (i != 0) {
                    aSN1EncodableArr = new ASN1Encodable[i];
                    System.arraycopy(aSN1EncodableVector.elements, 0, aSN1EncodableArr, 0, i);
                }
                sort(aSN1EncodableArr);
            } else {
                int i2 = aSN1EncodableVector.elementCount;
                if (i2 != 0) {
                    aSN1EncodableArr = aSN1EncodableVector.elements;
                    if (aSN1EncodableArr.length == i2) {
                        aSN1EncodableVector.copyOnWrite = true;
                    } else {
                        ASN1Encodable[] aSN1EncodableArr2 = new ASN1Encodable[i2];
                        System.arraycopy(aSN1EncodableArr, 0, aSN1EncodableArr2, 0, i2);
                        aSN1EncodableArr = aSN1EncodableArr2;
                    }
                }
            }
            this.elements = aSN1EncodableArr;
            if (!z && aSN1EncodableArr.length >= 2) {
                z2 = false;
            }
            this.isSorted = z2;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [com.android.org.bouncycastle.asn1.ASN1Set, com.android.org.bouncycastle.asn1.DLSet] */
    public static ASN1Set getInstance(ASN1TaggedObject aSN1TaggedObject) {
        ASN1Primitive aSN1Primitive = aSN1TaggedObject.obj.toASN1Primitive();
        if (aSN1TaggedObject.explicit) {
            if (aSN1TaggedObject instanceof BERTaggedObject) {
                return new ASN1Set(aSN1Primitive);
            }
            var aSN1Set = new ASN1Set(aSN1Primitive);
            aSN1Set.bodyLength = -1;
            return aSN1Set;
        }
        if (aSN1Primitive instanceof ASN1Set) {
            ASN1Set aSN1Set2 = (ASN1Set) aSN1Primitive;
            return aSN1TaggedObject instanceof BERTaggedObject ? aSN1Set2 : (ASN1Set) aSN1Set2.toDLObject();
        }
        if (aSN1Primitive instanceof ASN1Sequence) {
            ASN1Encodable[] arrayInternal = ((ASN1Sequence) aSN1Primitive).toArrayInternal();
            if (aSN1TaggedObject instanceof BERTaggedObject) {
                return new ASN1Set(false, arrayInternal);
            }
            return new DLSet(false, arrayInternal);
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(aSN1TaggedObject.getClass().getName()));
    }

    public ASN1Set(boolean z, ASN1Encodable[] aSN1EncodableArr) {
        this.elements = aSN1EncodableArr;
        this.isSorted = z || aSN1EncodableArr.length < 2;
    }
}
