package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Choice;
import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.DERIA5String;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x500.style.BCStyle;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.util.Strings;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class GeneralName extends ASN1Object implements ASN1Choice {
    public ASN1Encodable obj;
    public int tag;

    public GeneralName(int i, ASN1Object aSN1Object) {
        this.obj = aSN1Object;
        this.tag = i;
    }

    public static GeneralName getInstance(Object obj) {
        DERIA5String dERIA5String;
        ASN1ObjectIdentifier aSN1ObjectIdentifier;
        if (obj != null && !(obj instanceof GeneralName)) {
            if (obj instanceof ASN1TaggedObject) {
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) obj;
                ASN1Encodable aSN1Encodable = aSN1TaggedObject.obj;
                int i = aSN1TaggedObject.tagNo;
                switch (i) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        return new GeneralName(i, ASN1Sequence.getInstance(aSN1TaggedObject, false));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        ASN1Primitive aSN1Primitive = aSN1Encodable.toASN1Primitive();
                        if (aSN1Primitive instanceof DERIA5String) {
                            dERIA5String = DERIA5String.getInstance(aSN1Primitive);
                        } else {
                            dERIA5String = new DERIA5String(ASN1OctetString.getInstance(aSN1Primitive).string);
                        }
                        return new GeneralName(i, dERIA5String);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BCStyle bCStyle = X500Name.defaultStyle;
                        return new GeneralName(i, X500Name.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, true)));
                    case ECCurve.COORD_SKEWED /* 7 */:
                        return new GeneralName(i, ASN1OctetString.getInstance(aSN1TaggedObject));
                    case 8:
                        ConcurrentMap concurrentMap = ASN1ObjectIdentifier.pool;
                        ASN1Primitive aSN1Primitive2 = aSN1Encodable.toASN1Primitive();
                        if (aSN1Primitive2 instanceof ASN1ObjectIdentifier) {
                            aSN1ObjectIdentifier = ASN1ObjectIdentifier.getInstance(aSN1Primitive2);
                        } else {
                            byte[] bArr = ASN1OctetString.getInstance(aSN1Primitive2).string;
                            ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) ((ConcurrentHashMap) ASN1ObjectIdentifier.pool).get(new ASN1ObjectIdentifier.OidHandle(bArr));
                            if (aSN1ObjectIdentifier2 == null) {
                                aSN1ObjectIdentifier2 = new ASN1ObjectIdentifier(bArr);
                            }
                            aSN1ObjectIdentifier = aSN1ObjectIdentifier2;
                        }
                        return new GeneralName(i, aSN1ObjectIdentifier);
                    default:
                        throw new IllegalArgumentException("unknown tag: " + i);
                }
            }
            if (obj instanceof byte[]) {
                try {
                    return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
                } catch (IOException unused) {
                    throw new IllegalArgumentException("unable to parse encoded general name");
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
        }
        return (GeneralName) obj;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        boolean z;
        int i = this.tag;
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        return new ASN1TaggedObject(z, i, this.obj);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = this.tag;
        stringBuffer.append(i);
        stringBuffer.append(": ");
        ASN1Encodable aSN1Encodable = this.obj;
        if (i != 1 && i != 2) {
            if (i != 4) {
                if (i != 6) {
                    stringBuffer.append(aSN1Encodable.toString());
                }
            } else {
                X500Name x500Name = X500Name.getInstance(aSN1Encodable);
                stringBuffer.append(x500Name.style.toString(x500Name));
            }
            return stringBuffer.toString();
        }
        stringBuffer.append(Strings.fromByteArray(DERIA5String.getInstance(aSN1Encodable).string));
        return stringBuffer.toString();
    }

    public GeneralName(X500Name x500Name) {
        this.obj = x500Name;
        this.tag = 4;
    }
}
