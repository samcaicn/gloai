package com.android.org.bouncycastle.asn1.x9;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.math.ec.ECAlgorithms;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.field.GenericPolynomialExtensionField;
import com.android.org.bouncycastle.util.Arrays;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class X9ECParameters extends ASN1Object implements X9ObjectIdentifiers {
    public static final BigInteger ONE = BigInteger.valueOf(1);
    public ECCurve curve;
    public final X9FieldID fieldID;
    public X9ECPoint g;
    public BigInteger h;
    public BigInteger n;
    public byte[] seed;

    /* JADX WARN: Type inference failed for: r3v8, types: [com.android.org.bouncycastle.asn1.x9.X9FieldID, java.lang.Object] */
    public X9ECParameters(ECCurve eCCurve, X9ECPoint x9ECPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.curve = eCCurve;
        this.g = x9ECPoint;
        this.n = bigInteger;
        this.h = bigInteger2;
        this.seed = Arrays.clone(bArr);
        if (ECAlgorithms.isFpCurve(eCCurve)) {
            BigInteger characteristic = eCCurve.getField().getCharacteristic();
            var obj = new Object();
            obj.id = X9ObjectIdentifiers.prime_field;
            obj.parameters = new ASN1Integer(characteristic);
            this.fieldID = obj;
            return;
        }
        if (ECAlgorithms.isF2mCurve(eCCurve)) {
            int[] clone = Arrays.clone(((GenericPolynomialExtensionField) eCCurve.getField()).minimalPolynomial.exponents);
            if (clone.length == 3) {
                this.fieldID = new X9FieldID(clone[2], clone[1], 0, 0);
                return;
            } else {
                if (clone.length == 5) {
                    this.fieldID = new X9FieldID(clone[4], clone[1], clone[2], clone[3]);
                    return;
                }
                throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
        }
        throw new IllegalArgumentException("'curve' is of an unsupported type");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.org.bouncycastle.asn1.x9.X9ECParameters, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.android.org.bouncycastle.asn1.x9.X9FieldID, java.lang.Object] */
    public static X9ECParameters getInstance(Object obj) {
        X9FieldID x9FieldID;
        int intValueExact;
        int intValueExact2;
        int intValueExact3;
        ECCurve f2m;
        if (obj instanceof X9ECParameters) {
            return (X9ECParameters) obj;
        }
        byte[] bArr = null;
        if (obj == null) {
            return null;
        }
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
        var obj2 = new Object();
        if ((aSN1Sequence.getObjectAt(0) instanceof ASN1Integer) && ((ASN1Integer) aSN1Sequence.getObjectAt(0)).hasValue(ONE)) {
            BigInteger value = ((ASN1Integer) aSN1Sequence.getObjectAt(4)).getValue();
            obj2.n = value;
            if (aSN1Sequence.size() == 6) {
                obj2.h = ((ASN1Integer) aSN1Sequence.getObjectAt(5)).getValue();
            }
            ASN1Encodable objectAt = aSN1Sequence.getObjectAt(1);
            if (objectAt instanceof X9FieldID) {
                x9FieldID = (X9FieldID) objectAt;
            } else if (objectAt != null) {
                ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(objectAt);
                var obj3 = new Object();
                obj3.id = ASN1ObjectIdentifier.getInstance(aSN1Sequence2.getObjectAt(0));
                obj3.parameters = aSN1Sequence2.getObjectAt(1).toASN1Primitive();
                x9FieldID = obj3;
            } else {
                x9FieldID = null;
            }
            BigInteger bigInteger = obj2.h;
            ASN1Sequence aSN1Sequence3 = ASN1Sequence.getInstance(aSN1Sequence.getObjectAt(2));
            ASN1ObjectIdentifier aSN1ObjectIdentifier = x9FieldID.id;
            boolean equals = aSN1ObjectIdentifier.equals((ASN1Primitive) X9ObjectIdentifiers.prime_field);
            ASN1Primitive aSN1Primitive = x9FieldID.parameters;
            if (equals) {
                f2m = new ECCurve.Fp(((ASN1Integer) aSN1Primitive).getValue(), new BigInteger(1, ASN1OctetString.getInstance(aSN1Sequence3.getObjectAt(0)).string), new BigInteger(1, ASN1OctetString.getInstance(aSN1Sequence3.getObjectAt(1)).string), value, bigInteger);
            } else if (aSN1ObjectIdentifier.equals((ASN1Primitive) X9ObjectIdentifiers.characteristic_two_field)) {
                ASN1Sequence aSN1Sequence4 = ASN1Sequence.getInstance(aSN1Primitive);
                int intValueExact4 = ((ASN1Integer) aSN1Sequence4.getObjectAt(0)).intValueExact();
                ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) aSN1Sequence4.getObjectAt(1);
                if (aSN1ObjectIdentifier2.equals((ASN1Primitive) X9ObjectIdentifiers.tpBasis)) {
                    intValueExact2 = 0;
                    intValueExact3 = 0;
                    intValueExact = ASN1Integer.getInstance(aSN1Sequence4.getObjectAt(2)).intValueExact();
                } else if (aSN1ObjectIdentifier2.equals((ASN1Primitive) X9ObjectIdentifiers.ppBasis)) {
                    ASN1Sequence aSN1Sequence5 = ASN1Sequence.getInstance(aSN1Sequence4.getObjectAt(2));
                    intValueExact = ASN1Integer.getInstance(aSN1Sequence5.getObjectAt(0)).intValueExact();
                    intValueExact2 = ASN1Integer.getInstance(aSN1Sequence5.getObjectAt(1)).intValueExact();
                    intValueExact3 = ASN1Integer.getInstance(aSN1Sequence5.getObjectAt(2)).intValueExact();
                } else {
                    throw new IllegalArgumentException("This type of EC basis is not implemented");
                }
                f2m = new ECCurve.F2m(intValueExact4, intValueExact, intValueExact2, intValueExact3, new BigInteger(1, ASN1OctetString.getInstance(aSN1Sequence3.getObjectAt(0)).string), new BigInteger(1, ASN1OctetString.getInstance(aSN1Sequence3.getObjectAt(1)).string), value, bigInteger);
            } else {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            if (aSN1Sequence3.size() == 3) {
                bArr = ((DERBitString) aSN1Sequence3.getObjectAt(2)).getBytes();
            }
            obj2.curve = f2m;
            ASN1Encodable objectAt2 = aSN1Sequence.getObjectAt(3);
            if (objectAt2 instanceof X9ECPoint) {
                obj2.g = (X9ECPoint) objectAt2;
            } else {
                obj2.g = new X9ECPoint(f2m, (ASN1OctetString) objectAt2);
            }
            obj2.seed = Arrays.clone(bArr);
            return obj2;
        }
        throw new IllegalArgumentException("bad version in X9ECParameters");
    }

    public X9ECPoint getBaseEntry() {
        return this.g;
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public X9Curve getCurveEntry() {
        return new X9Curve(this.curve, this.seed);
    }

    public X9FieldID getFieldIDEntry() {
        return this.fieldID;
    }

    public ECPoint getG() {
        return this.g.getPoint();
    }

    public BigInteger getH() {
        return this.h;
    }

    public BigInteger getN() {
        return this.n;
    }

    public byte[] getSeed() {
        return Arrays.clone(this.seed);
    }

    public boolean hasSeed() {
        if (this.seed != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(6);
        aSN1EncodableVector.add(new ASN1Integer(ONE));
        aSN1EncodableVector.add(this.fieldID);
        aSN1EncodableVector.add(new X9Curve(this.curve, this.seed));
        aSN1EncodableVector.add(this.g);
        aSN1EncodableVector.add(new ASN1Integer(this.n));
        BigInteger bigInteger = this.h;
        if (bigInteger != null) {
            aSN1EncodableVector.add(new ASN1Integer(bigInteger));
        }
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }

    public X9ECParameters(ECCurve eCCurve, X9ECPoint x9ECPoint, BigInteger bigInteger) {
        this(eCCurve, x9ECPoint, bigInteger, null, null);
    }

    public X9ECParameters(ECCurve eCCurve, X9ECPoint x9ECPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eCCurve, x9ECPoint, bigInteger, bigInteger2, null);
    }
}
