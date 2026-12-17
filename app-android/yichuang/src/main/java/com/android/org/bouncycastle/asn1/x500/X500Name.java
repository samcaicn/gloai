package com.android.org.bouncycastle.asn1.x500;

import com.android.org.bouncycastle.asn1.ASN1Choice;
import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.DERSequence;
import com.android.org.bouncycastle.asn1.x500.style.AbstractX500NameStyle;
import com.android.org.bouncycastle.asn1.x500.style.BCStyle;
import com.android.org.bouncycastle.asn1.x500.style.IETFUtils;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class X500Name extends ASN1Object implements ASN1Choice {
    public static final BCStyle defaultStyle = BCStyle.INSTANCE;
    public int hashCodeValue;
    public boolean isHashCodeCalculated;
    public DERSequence rdnSeq;
    public RDN[] rdns;
    public AbstractX500NameStyle style;

    public X500Name(AbstractX500NameStyle abstractX500NameStyle, ASN1Sequence aSN1Sequence) {
        this.style = abstractX500NameStyle;
        this.rdns = new RDN[aSN1Sequence.size()];
        Enumeration objects = aSN1Sequence.getObjects();
        boolean z = true;
        int i = 0;
        while (objects.hasMoreElements()) {
            Object nextElement = objects.nextElement();
            RDN rdn = RDN.getInstance(nextElement);
            z &= rdn == nextElement;
            this.rdns[i] = rdn;
            i++;
        }
        if (z) {
            this.rdnSeq = (DERSequence) aSN1Sequence.toDERObject();
        } else {
            this.rdnSeq = new DERSequence(this.rdns);
        }
    }

    public static X500Name getInstance(Object obj) {
        if (obj instanceof X500Name) {
            return (X500Name) obj;
        }
        if (obj != null) {
            return new X500Name(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Object
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X500Name) && !(obj instanceof ASN1Sequence)) {
            return false;
        }
        if (this.rdnSeq.equals(((ASN1Encodable) obj).toASN1Primitive())) {
            return true;
        }
        try {
            AbstractX500NameStyle abstractX500NameStyle = this.style;
            X500Name x500Name = new X500Name(ASN1Sequence.getInstance(((ASN1Encodable) obj).toASN1Primitive()));
            abstractX500NameStyle.getClass();
            return AbstractX500NameStyle.areEqual(this, x500Name);
        } catch (Exception unused) {
            return false;
        }
    }

    public final RDN[] getRDNs() {
        return (RDN[]) this.rdns.clone();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        if (this.isHashCodeCalculated) {
            return this.hashCodeValue;
        }
        this.isHashCodeCalculated = true;
        this.style.getClass();
        RDN[] rDNs = getRDNs();
        int i = 0;
        for (int i2 = 0; i2 != rDNs.length; i2++) {
            RDN rdn = rDNs[i2];
            if (rdn.values.elements.length > 1) {
                AttributeTypeAndValue[] typesAndValues = rdn.getTypesAndValues();
                for (int i3 = 0; i3 != typesAndValues.length; i3++) {
                    i = (i ^ typesAndValues[i3].type.identifier.hashCode()) ^ IETFUtils.canonicalString(typesAndValues[i3].value).hashCode();
                }
            } else {
                i = (i ^ rdn.getFirst().type.identifier.hashCode()) ^ IETFUtils.canonicalString(rDNs[i2].getFirst().value).hashCode();
            }
        }
        this.hashCodeValue = i;
        return i;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return this.rdnSeq;
    }

    public final String toString() {
        return this.style.toString(this);
    }

    public X500Name(ASN1Sequence aSN1Sequence) {
        this(defaultStyle, aSN1Sequence);
    }
}
