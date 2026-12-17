package com.android.org.bouncycastle.asn1;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ASN1EncodableVector {
    public static final ASN1Encodable[] EMPTY_ELEMENTS = new ASN1Encodable[0];
    public boolean copyOnWrite;
    public int elementCount;
    public ASN1Encodable[] elements;

    public ASN1EncodableVector() {
        this(10);
    }

    public static ASN1Encodable[] cloneElements(ASN1Encodable[] aSN1EncodableArr) {
        if (aSN1EncodableArr.length < 1) {
            return EMPTY_ELEMENTS;
        }
        return (ASN1Encodable[]) aSN1EncodableArr.clone();
    }

    public final void add(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null) {
            ASN1Encodable[] aSN1EncodableArr = this.elements;
            int length = aSN1EncodableArr.length;
            boolean z = true;
            int i = this.elementCount + 1;
            if (i <= length) {
                z = false;
            }
            if (this.copyOnWrite | z) {
                ASN1Encodable[] aSN1EncodableArr2 = new ASN1Encodable[Math.max(aSN1EncodableArr.length, (i >> 1) + i)];
                System.arraycopy(this.elements, 0, aSN1EncodableArr2, 0, this.elementCount);
                this.elements = aSN1EncodableArr2;
                this.copyOnWrite = false;
            }
            this.elements[this.elementCount] = aSN1Encodable;
            this.elementCount = i;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public final ASN1Encodable get(int i) {
        if (i < this.elementCount) {
            return this.elements[i];
        }
        throw new ArrayIndexOutOfBoundsException(i + " >= " + this.elementCount);
    }

    public ASN1EncodableVector(int i) {
        if (i >= 0) {
            this.elements = i == 0 ? EMPTY_ELEMENTS : new ASN1Encodable[i];
            this.elementCount = 0;
            this.copyOnWrite = false;
            return;
        }
        throw new IllegalArgumentException("'initialCapacity' must not be negative");
    }
}
