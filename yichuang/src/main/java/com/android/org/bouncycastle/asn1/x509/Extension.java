package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Boolean;
import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers$$ExternalSyntheticOutline0;
import com.android.org.bouncycastle.util.Arrays;
import java.io.IOException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class Extension extends ASN1Object {
    public static final ASN1ObjectIdentifier authorityKeyIdentifier;
    public static final ASN1ObjectIdentifier basicConstraints;
    public static final ASN1ObjectIdentifier cRLDistributionPoints;
    public static final ASN1ObjectIdentifier cRLNumber;
    public static final ASN1ObjectIdentifier certificateIssuer;
    public static final ASN1ObjectIdentifier certificatePolicies;
    public static final ASN1ObjectIdentifier deltaCRLIndicator;
    public static final ASN1ObjectIdentifier extendedKeyUsage;
    public static final ASN1ObjectIdentifier freshestCRL;
    public static final ASN1ObjectIdentifier inhibitAnyPolicy;
    public static final ASN1ObjectIdentifier issuerAlternativeName;
    public static final ASN1ObjectIdentifier issuingDistributionPoint;
    public static final ASN1ObjectIdentifier keyUsage;
    public static final ASN1ObjectIdentifier nameConstraints;
    public static final ASN1ObjectIdentifier policyConstraints;
    public static final ASN1ObjectIdentifier policyMappings;
    public static final ASN1ObjectIdentifier reasonCode;
    public static final ASN1ObjectIdentifier subjectAlternativeName;
    public boolean critical;
    public ASN1ObjectIdentifier extnId;
    public ASN1OctetString value;

    static {
        new ASN1ObjectIdentifier("2.5.29.9").intern();
        new ASN1ObjectIdentifier("2.5.29.14").intern();
        keyUsage = new ASN1ObjectIdentifier("2.5.29.15").intern();
        new ASN1ObjectIdentifier("2.5.29.16").intern();
        subjectAlternativeName = new ASN1ObjectIdentifier("2.5.29.17").intern();
        issuerAlternativeName = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.18");
        basicConstraints = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.19");
        cRLNumber = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.20");
        reasonCode = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.21");
        new ASN1ObjectIdentifier("2.5.29.23").intern();
        new ASN1ObjectIdentifier("2.5.29.24").intern();
        deltaCRLIndicator = new ASN1ObjectIdentifier("2.5.29.27").intern();
        issuingDistributionPoint = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.28");
        certificateIssuer = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.29");
        nameConstraints = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.30");
        cRLDistributionPoints = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.31");
        certificatePolicies = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.32");
        policyMappings = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.33");
        authorityKeyIdentifier = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.35");
        policyConstraints = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.36");
        extendedKeyUsage = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.37");
        freshestCRL = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.46");
        inhibitAnyPolicy = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.29.54");
        new ASN1ObjectIdentifier("1.3.6.1.5.5.7.1.1").intern();
        new ASN1ObjectIdentifier("1.3.6.1.5.5.7.1.11").intern();
        new ASN1ObjectIdentifier("1.3.6.1.5.5.7.1.12").intern();
        new ASN1ObjectIdentifier("1.3.6.1.5.5.7.1.2").intern();
        new ASN1ObjectIdentifier("1.3.6.1.5.5.7.1.3").intern();
        new ASN1ObjectIdentifier("1.3.6.1.5.5.7.1.4").intern();
        new ASN1ObjectIdentifier("2.5.29.56").intern();
        new ASN1ObjectIdentifier("2.5.29.55").intern();
        new ASN1ObjectIdentifier("2.5.29.60").intern();
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Object
    public final boolean equals(Object obj) {
        if (!(obj instanceof Extension)) {
            return false;
        }
        Extension extension = (Extension) obj;
        if (!extension.extnId.equals((ASN1Primitive) this.extnId) || !extension.value.equals((ASN1Primitive) this.value) || extension.critical != this.critical) {
            return false;
        }
        return true;
    }

    public final ASN1Primitive getParsedValue() {
        try {
            return ASN1Primitive.fromByteArray(this.value.string);
        } catch (IOException e) {
            throw new IllegalArgumentException("can't convert extension: " + e);
        }
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = this.extnId;
        ASN1OctetString aSN1OctetString = this.value;
        if (this.critical) {
            return Arrays.hashCode(aSN1OctetString.string) ^ aSN1ObjectIdentifier.identifier.hashCode();
        }
        return ~(Arrays.hashCode(aSN1OctetString.string) ^ aSN1ObjectIdentifier.identifier.hashCode());
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.extnId);
        if (this.critical) {
            aSN1EncodableVector.add(ASN1Boolean.TRUE);
        }
        aSN1EncodableVector.add(this.value);
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
