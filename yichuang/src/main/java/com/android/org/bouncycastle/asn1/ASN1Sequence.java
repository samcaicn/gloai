package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.util.Arrays;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ASN1Sequence extends ASN1Primitive implements Iterable {
    public ASN1Encodable[] elements;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* renamed from: com.android.org.bouncycastle.asn1.ASN1Sequence$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class AnonymousClass1 implements Enumeration {
        public int pos = 0;

        public AnonymousClass1() {
        }

        @Override // java.util.Enumeration
        public final boolean hasMoreElements() {
            if (this.pos < ASN1Sequence.this.elements.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Enumeration
        public final Object nextElement() {
            int i = this.pos;
            ASN1Encodable[] aSN1EncodableArr = ASN1Sequence.this.elements;
            if (i < aSN1EncodableArr.length) {
                this.pos = i + 1;
                return aSN1EncodableArr[i];
            }
            throw new NoSuchElementException();
        }
    }

    public ASN1Sequence() {
        this.elements = ASN1EncodableVector.EMPTY_ELEMENTS;
    }

    public static ASN1Sequence getInstance(Object obj) {
        if (obj != null && !(obj instanceof ASN1Sequence)) {
            if (obj instanceof ASN1SequenceParser) {
                return getInstance(((ASN1SequenceParser) obj).toASN1Primitive());
            }
            if (obj instanceof byte[]) {
                try {
                    return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
                } catch (IOException e) {
                    throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e.getMessage());
                }
            }
            if (obj instanceof ASN1Encodable) {
                ASN1Primitive aSN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
                if (aSN1Primitive instanceof ASN1Sequence) {
                    return (ASN1Sequence) aSN1Primitive;
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
        }
        return (ASN1Sequence) obj;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1Sequence)) {
            return false;
        }
        ASN1Sequence aSN1Sequence = (ASN1Sequence) aSN1Primitive;
        int size = size();
        if (aSN1Sequence.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            ASN1Primitive aSN1Primitive2 = this.elements[i].toASN1Primitive();
            ASN1Primitive aSN1Primitive3 = aSN1Sequence.elements[i].toASN1Primitive();
            if (aSN1Primitive2 != aSN1Primitive3 && !aSN1Primitive2.asn1Equals(aSN1Primitive3)) {
                return false;
            }
        }
        return true;
    }

    public ASN1Encodable getObjectAt(int i) {
        return this.elements[i];
    }

    public Enumeration getObjects() {
        return new AnonymousClass1();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        int length = this.elements.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i = (i * 257) ^ this.elements[length].toASN1Primitive().hashCode();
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
    public Iterator iterator() {
        return new Arrays.Iterator(this.elements);
    }

    public int size() {
        return this.elements.length;
    }

    public ASN1Encodable[] toArrayInternal() {
        return this.elements;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDERObject() {
        ?? aSN1Sequence = new ASN1Sequence(this.elements, 0);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.DLSequence] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDLObject() {
        ?? aSN1Sequence = new ASN1Sequence(this.elements, 0);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }

    public final String toString() {
        int size = size();
        if (size == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i = 0;
        while (true) {
            stringBuffer.append(this.elements[i]);
            i++;
            if (i >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public ASN1Sequence(ASN1EncodableVector aSN1EncodableVector) {
        ASN1Encodable[] aSN1EncodableArr;
        if (aSN1EncodableVector != null) {
            int i = aSN1EncodableVector.elementCount;
            if (i == 0) {
                aSN1EncodableArr = ASN1EncodableVector.EMPTY_ELEMENTS;
            } else {
                ASN1Encodable[] aSN1EncodableArr2 = aSN1EncodableVector.elements;
                if (aSN1EncodableArr2.length == i) {
                    aSN1EncodableVector.copyOnWrite = true;
                    aSN1EncodableArr = aSN1EncodableArr2;
                } else {
                    aSN1EncodableArr = new ASN1Encodable[i];
                    System.arraycopy(aSN1EncodableArr2, 0, aSN1EncodableArr, 0, i);
                }
            }
            this.elements = aSN1EncodableArr;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    public ASN1Sequence(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive != null) {
            this.elements = new ASN1Encodable[]{aSN1Primitive};
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DLSequence] */
    public static ASN1Sequence getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        if (z) {
            if (aSN1TaggedObject.explicit) {
                return getInstance(aSN1TaggedObject.obj.toASN1Primitive());
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        ASN1Primitive aSN1Primitive = aSN1TaggedObject.obj.toASN1Primitive();
        if (aSN1TaggedObject.explicit) {
            if (aSN1TaggedObject instanceof BERTaggedObject) {
                return new ASN1Sequence(aSN1Primitive);
            }
            ?? aSN1Sequence = new ASN1Sequence(aSN1Primitive);
            aSN1Sequence.bodyLength = -1;
            return aSN1Sequence;
        }
        if (aSN1Primitive instanceof ASN1Sequence) {
            ASN1Sequence aSN1Sequence2 = (ASN1Sequence) aSN1Primitive;
            return aSN1TaggedObject instanceof BERTaggedObject ? aSN1Sequence2 : (ASN1Sequence) aSN1Sequence2.toDLObject();
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(aSN1TaggedObject.getClass().getName()));
    }

    public ASN1Sequence(ASN1Encodable[] aSN1EncodableArr) {
        if (!Arrays.isNullOrContainsNull(aSN1EncodableArr)) {
            this.elements = ASN1EncodableVector.cloneElements(aSN1EncodableArr);
            return;
        }
        throw new NullPointerException("'elements' cannot be null, or contain null");
    }

    public ASN1Sequence(ASN1Encodable[] aSN1EncodableArr, int i) {
        this.elements = aSN1EncodableArr;
    }
}
