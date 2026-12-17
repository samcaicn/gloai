package com.android.org.bouncycastle.asn1.x500.style;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1String;
import com.android.org.bouncycastle.asn1.DERUniversalString;
import com.android.org.bouncycastle.asn1.x500.AttributeTypeAndValue;
import com.android.org.bouncycastle.asn1.x500.RDN;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.io.IOException;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class IETFUtils {
    public static void appendRDN(StringBuffer stringBuffer, RDN rdn, Hashtable hashtable) {
        boolean z = true;
        if (rdn.values.elements.length > 1) {
            AttributeTypeAndValue[] typesAndValues = rdn.getTypesAndValues();
            for (int i = 0; i != typesAndValues.length; i++) {
                if (z) {
                    z = false;
                } else {
                    stringBuffer.append('+');
                }
                appendTypeAndValue(stringBuffer, typesAndValues[i], hashtable);
            }
            return;
        }
        if (rdn.getFirst() != null) {
            appendTypeAndValue(stringBuffer, rdn.getFirst(), hashtable);
        }
    }

    public static void appendTypeAndValue(StringBuffer stringBuffer, AttributeTypeAndValue attributeTypeAndValue, Hashtable hashtable) {
        String str = (String) hashtable.get(attributeTypeAndValue.type);
        if (str != null) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(attributeTypeAndValue.type.identifier);
        }
        stringBuffer.append('=');
        stringBuffer.append(valueToString(attributeTypeAndValue.value));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        if (r7 >= r0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String canonicalString(com.android.org.bouncycastle.asn1.ASN1Encodable r9) {
        /*
            java.lang.String r9 = valueToString(r9)
            int r0 = r9.length()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L41
            char r0 = r9.charAt(r2)
            r3 = 35
            if (r0 != r3) goto L41
            int r0 = r9.length()     // Catch: java.io.IOException -> L2c
            int r0 = r0 - r1
            byte[] r0 = com.android.org.bouncycastle.util.encoders.Hex.decodeStrict(r9, r1, r0)     // Catch: java.io.IOException -> L2c
            com.android.org.bouncycastle.asn1.ASN1Primitive r0 = com.android.org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r0)     // Catch: java.io.IOException -> L2c
            boolean r3 = r0 instanceof com.android.org.bouncycastle.asn1.ASN1String
            if (r3 == 0) goto L41
            com.android.org.bouncycastle.asn1.ASN1String r0 = (com.android.org.bouncycastle.asn1.ASN1String) r0
            java.lang.String r9 = r0.getString()
            goto L41
        L2c:
            r9 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unknown encoding in name: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L41:
            java.lang.String r9 = com.android.org.bouncycastle.util.Strings.toLowerCase(r9)
            int r0 = r9.length()
            r3 = 2
            if (r0 >= r3) goto L4e
            goto Lb4
        L4e:
            int r0 = r0 - r1
            r3 = r2
        L50:
            r4 = 92
            r5 = 32
            if (r3 >= r0) goto L67
            char r6 = r9.charAt(r3)
            if (r6 != r4) goto L67
            int r6 = r3 + 1
            char r6 = r9.charAt(r6)
            if (r6 != r5) goto L67
            int r3 = r3 + 2
            goto L50
        L67:
            int r6 = r3 + 1
            r7 = r0
        L6a:
            if (r7 <= r6) goto L7d
            int r8 = r7 + (-1)
            char r8 = r9.charAt(r8)
            if (r8 != r4) goto L7d
            char r8 = r9.charAt(r7)
            if (r8 != r5) goto L7d
            int r7 = r7 + (-2)
            goto L6a
        L7d:
            if (r3 > 0) goto L81
            if (r7 >= r0) goto L86
        L81:
            int r7 = r7 + r1
            java.lang.String r9 = r9.substring(r3, r7)
        L86:
            java.lang.String r0 = "  "
            int r0 = r9.indexOf(r0)
            if (r0 >= 0) goto L8f
            goto Lb4
        L8f:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            char r2 = r9.charAt(r2)
            r0.append(r2)
        L9b:
            int r3 = r9.length()
            if (r1 >= r3) goto Lb0
            char r3 = r9.charAt(r1)
            if (r2 != r5) goto La9
            if (r3 == r5) goto Lad
        La9:
            r0.append(r3)
            r2 = r3
        Lad:
            int r1 = r1 + 1
            goto L9b
        Lb0:
            java.lang.String r9 = r0.toString()
        Lb4:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.asn1.x500.style.IETFUtils.canonicalString(com.android.org.bouncycastle.asn1.ASN1Encodable):java.lang.String");
    }

    public static boolean rDNAreEqual(RDN rdn, RDN rdn2) {
        if (rdn.values.elements.length != rdn2.values.elements.length) {
            return false;
        }
        AttributeTypeAndValue[] typesAndValues = rdn.getTypesAndValues();
        AttributeTypeAndValue[] typesAndValues2 = rdn2.getTypesAndValues();
        if (typesAndValues.length != typesAndValues2.length) {
            return false;
        }
        for (int i = 0; i != typesAndValues.length; i++) {
            AttributeTypeAndValue attributeTypeAndValue = typesAndValues[i];
            AttributeTypeAndValue attributeTypeAndValue2 = typesAndValues2[i];
            if (attributeTypeAndValue != attributeTypeAndValue2 && (attributeTypeAndValue == null || attributeTypeAndValue2 == null || !attributeTypeAndValue.type.equals((ASN1Primitive) attributeTypeAndValue2.type) || !canonicalString(attributeTypeAndValue.value).equals(canonicalString(attributeTypeAndValue2.value)))) {
                return false;
            }
        }
        return true;
    }

    public static String valueToString(ASN1Encodable aSN1Encodable) {
        StringBuffer stringBuffer = new StringBuffer();
        if ((aSN1Encodable instanceof ASN1String) && !(aSN1Encodable instanceof DERUniversalString)) {
            String string = ((ASN1String) aSN1Encodable).getString();
            if (string.length() > 0 && string.charAt(0) == '#') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(string);
        } else {
            try {
                stringBuffer.append('#');
                stringBuffer.append(Hex.toHexString(aSN1Encodable.toASN1Primitive().getEncoded("DER")));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        }
        int length = stringBuffer.length();
        int i = 2;
        if (stringBuffer.length() < 2 || stringBuffer.charAt(0) != '\\' || stringBuffer.charAt(1) != '#') {
            i = 0;
        }
        while (i != length) {
            char charAt = stringBuffer.charAt(i);
            if (charAt != '\"' && charAt != '\\' && charAt != '+' && charAt != ',') {
                switch (charAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        i++;
                        continue;
                }
            }
            stringBuffer.insert(i, "\\");
            i += 2;
            length++;
        }
        if (stringBuffer.length() > 0) {
            for (int i2 = 0; stringBuffer.length() > i2 && stringBuffer.charAt(i2) == ' '; i2 += 2) {
                stringBuffer.insert(i2, "\\");
            }
        }
        for (int length2 = stringBuffer.length() - 1; length2 >= 0 && stringBuffer.charAt(length2) == ' '; length2--) {
            stringBuffer.insert(length2, '\\');
        }
        return stringBuffer.toString();
    }
}
