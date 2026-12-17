package com.android.org.bouncycastle.asn1;

import com.android.org.bouncycastle.util.Arrays;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ASN1External extends ASN1Primitive {
    public ASN1Primitive dataValueDescriptor;
    public ASN1ObjectIdentifier directReference;
    public int encoding;
    public ASN1Primitive externalContent;
    public ASN1Integer indirectReference;

    public static ASN1Primitive getObjFromVector(ASN1EncodableVector aSN1EncodableVector, int i) {
        if (aSN1EncodableVector.elementCount > i) {
            return aSN1EncodableVector.get(i).toASN1Primitive();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        ASN1Primitive aSN1Primitive2;
        ASN1Integer aSN1Integer;
        ASN1ObjectIdentifier aSN1ObjectIdentifier;
        if (!(aSN1Primitive instanceof ASN1External)) {
            return false;
        }
        if (this == aSN1Primitive) {
            return true;
        }
        ASN1External aSN1External = (ASN1External) aSN1Primitive;
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = this.directReference;
        if (aSN1ObjectIdentifier2 != null && ((aSN1ObjectIdentifier = aSN1External.directReference) == null || !aSN1ObjectIdentifier.equals((ASN1Primitive) aSN1ObjectIdentifier2))) {
            return false;
        }
        ASN1Integer aSN1Integer2 = this.indirectReference;
        if (aSN1Integer2 != null && ((aSN1Integer = aSN1External.indirectReference) == null || !aSN1Integer.equals((ASN1Primitive) aSN1Integer2))) {
            return false;
        }
        ASN1Primitive aSN1Primitive3 = this.dataValueDescriptor;
        if (aSN1Primitive3 != null && ((aSN1Primitive2 = aSN1External.dataValueDescriptor) == null || !aSN1Primitive2.equals(aSN1Primitive3))) {
            return false;
        }
        return this.externalContent.equals(aSN1External.externalContent);
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        int i;
        ASN1ObjectIdentifier aSN1ObjectIdentifier = this.directReference;
        if (aSN1ObjectIdentifier != null) {
            i = aSN1ObjectIdentifier.identifier.hashCode();
        } else {
            i = 0;
        }
        ASN1Integer aSN1Integer = this.indirectReference;
        if (aSN1Integer != null) {
            i ^= Arrays.hashCode(aSN1Integer.bytes);
        }
        ASN1Primitive aSN1Primitive = this.dataValueDescriptor;
        if (aSN1Primitive != null) {
            i ^= aSN1Primitive.hashCode();
        }
        return this.externalContent.hashCode() ^ i;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public final boolean isConstructed() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.android.org.bouncycastle.asn1.ASN1External, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDERObject() {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = this.directReference;
        ASN1Integer aSN1Integer = this.indirectReference;
        ASN1Primitive aSN1Primitive = this.dataValueDescriptor;
        int i = this.encoding;
        ASN1Primitive aSN1Primitive2 = this.externalContent;
        var obj = new Object();
        obj.directReference = aSN1ObjectIdentifier;
        obj.indirectReference = aSN1Integer;
        obj.dataValueDescriptor = aSN1Primitive;
        if (i >= 0 && i <= 2) {
            obj.encoding = i;
            aSN1Primitive2.getClass();
            obj.externalContent = aSN1Primitive2;
            return obj;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i);
    }
}
