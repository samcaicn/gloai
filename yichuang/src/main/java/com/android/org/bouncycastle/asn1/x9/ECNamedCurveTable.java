package com.android.org.bouncycastle.asn1.x9;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.nist.NISTNamedCurves;
import com.android.org.bouncycastle.asn1.sec.SECNamedCurves;
import com.android.org.bouncycastle.util.Strings;
import java.util.Enumeration;
import java.util.Vector;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class ECNamedCurveTable {
    public static X9ECParameters getByName(String str) {
        X9ECParametersHolder x9ECParametersHolder;
        X9ECParametersHolder x9ECParametersHolder2;
        X9ECParameters byName = X962NamedCurves.getByName(str);
        X9ECParameters x9ECParameters = null;
        if (byName == null) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) SECNamedCurves.objIds.get(Strings.toLowerCase(str));
            if (aSN1ObjectIdentifier == null || (x9ECParametersHolder2 = (X9ECParametersHolder) SECNamedCurves.curves.get(aSN1ObjectIdentifier)) == null) {
                byName = null;
            } else {
                byName = x9ECParametersHolder2.getParameters();
            }
        }
        if (byName == null) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) NISTNamedCurves.objIds.get(Strings.toUpperCase(str));
            if (aSN1ObjectIdentifier2 != null && (x9ECParametersHolder = (X9ECParametersHolder) SECNamedCurves.curves.get(aSN1ObjectIdentifier2)) != null) {
                x9ECParameters = x9ECParametersHolder.getParameters();
            }
            return x9ECParameters;
        }
        return byName;
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        X9ECParameters parameters;
        X9ECParameters byOID = X962NamedCurves.getByOID(aSN1ObjectIdentifier);
        if (byOID == null) {
            X9ECParametersHolder x9ECParametersHolder = (X9ECParametersHolder) SECNamedCurves.curves.get(aSN1ObjectIdentifier);
            if (x9ECParametersHolder == null) {
                parameters = null;
            } else {
                parameters = x9ECParametersHolder.getParameters();
            }
            return parameters;
        }
        return byOID;
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String name = X962NamedCurves.getName(aSN1ObjectIdentifier);
        if (name == null) {
            name = (String) SECNamedCurves.names.get(aSN1ObjectIdentifier);
        }
        if (name == null) {
            return (String) NISTNamedCurves.names.get(aSN1ObjectIdentifier);
        }
        return name;
    }

    public static Enumeration getNames() {
        Vector vector = new Vector();
        Enumeration names = X962NamedCurves.getNames();
        while (names.hasMoreElements()) {
            vector.addElement(names.nextElement());
        }
        Enumeration elements = SECNamedCurves.names.elements();
        while (elements.hasMoreElements()) {
            vector.addElement(elements.nextElement());
        }
        Enumeration keys = NISTNamedCurves.objIds.keys();
        while (keys.hasMoreElements()) {
            vector.addElement(keys.nextElement());
        }
        return vector.elements();
    }

    public static ASN1ObjectIdentifier getOID(String str) {
        ASN1ObjectIdentifier oid = X962NamedCurves.getOID(str);
        if (oid == null) {
            oid = (ASN1ObjectIdentifier) SECNamedCurves.objIds.get(Strings.toLowerCase(str));
        }
        if (oid == null) {
            return (ASN1ObjectIdentifier) NISTNamedCurves.objIds.get(Strings.toUpperCase(str));
        }
        return oid;
    }
}
