package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.DERIA5String;
import com.android.org.bouncycastle.asn1.x500.RDN;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x500.style.IETFUtils;
import com.android.org.bouncycastle.asn1.x500.style.RFC4519Style;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.Strings;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class PKIXNameConstraintValidator {
    public Set excludedSubtreesDN;
    public Set excludedSubtreesDNS;
    public Set excludedSubtreesEmail;
    public Set excludedSubtreesIP;
    public Set excludedSubtreesOtherName;
    public Set excludedSubtreesURI;
    public Set permittedSubtreesDN;
    public Set permittedSubtreesDNS;
    public Set permittedSubtreesEmail;
    public Set permittedSubtreesIP;
    public Set permittedSubtreesOtherName;
    public Set permittedSubtreesURI;

    public static boolean collectionsAreEqual(Collection collection, Collection collection2) {
        boolean z;
        boolean z2;
        if (collection == collection2) {
            return true;
        }
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        for (Object obj : collection) {
            Iterator it = collection2.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (obj == next) {
                        z2 = true;
                    } else if (obj != null && next != null) {
                        if ((obj instanceof byte[]) && (next instanceof byte[])) {
                            z2 = Arrays.areEqual((byte[]) obj, (byte[]) next);
                        } else {
                            z2 = obj.equals(next);
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public static boolean emailIsConstrained(String str, String str2) {
        String substring = str.substring(str.indexOf(64) + 1);
        if (str2.indexOf(64) != -1) {
            if (str.equalsIgnoreCase(str2) || substring.equalsIgnoreCase(str2.substring(1))) {
                return true;
            }
        } else if (str2.charAt(0) != '.') {
            if (substring.equalsIgnoreCase(str2)) {
                return true;
            }
        } else if (withinDomain(substring, str2)) {
            return true;
        }
        return false;
    }

    public static String extractNameAsString(GeneralName generalName) {
        return Strings.fromByteArray(DERIA5String.getInstance(generalName.obj).string);
    }

    public static int hashCollection(Collection collection) {
        int hashCode;
        int i = 0;
        if (collection == null) {
            return 0;
        }
        for (Object obj : collection) {
            if (obj instanceof byte[]) {
                hashCode = Arrays.hashCode((byte[]) obj);
            } else {
                hashCode = obj.hashCode();
            }
            i = hashCode + i;
        }
        return i;
    }

    public static boolean isIPConstrained(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length / 2) {
            return false;
        }
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, length, bArr3, 0, length);
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr4[i] = (byte) (bArr2[i] & bArr3[i]);
            bArr5[i] = (byte) (bArr[i] & bArr3[i]);
        }
        return Arrays.areEqual(bArr4, bArr5);
    }

    public static boolean isUriConstrained(String str, String str2) {
        String substring = str.substring(str.indexOf(58) + 1);
        if (substring.indexOf("//") != -1) {
            substring = substring.substring(substring.indexOf("//") + 2);
        }
        if (substring.lastIndexOf(58) != -1) {
            substring = substring.substring(0, substring.lastIndexOf(58));
        }
        String substring2 = substring.substring(substring.indexOf(58) + 1);
        String substring3 = substring2.substring(substring2.indexOf(64) + 1);
        if (substring3.indexOf(47) != -1) {
            substring3 = substring3.substring(0, substring3.indexOf(47));
        }
        if (!str2.startsWith(".")) {
            if (substring3.equalsIgnoreCase(str2)) {
                return true;
            }
        } else if (withinDomain(substring3, str2)) {
            return true;
        }
        return false;
    }

    public static String stringifyIPCollection(Set set) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            boolean z = true;
            if (sb.length() > 1) {
                sb.append(",");
            }
            byte[] bArr = (byte[]) it.next();
            StringBuilder sb2 = new StringBuilder();
            for (int i = 0; i < bArr.length / 2; i++) {
                if (sb2.length() > 0) {
                    sb2.append(".");
                }
                sb2.append(Integer.toString(bArr[i] & 255));
            }
            sb2.append("/");
            for (int length = bArr.length / 2; length < bArr.length; length++) {
                if (z) {
                    z = false;
                } else {
                    sb2.append(".");
                }
                sb2.append(Integer.toString(bArr[length] & 255));
            }
            sb.append(sb2.toString());
        }
        sb.append("]");
        return sb.toString();
    }

    public static String stringifyOtherNameCollection(Set set) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (sb.length() > 1) {
                sb.append(",");
            }
            OtherName otherName = OtherName.getInstance(it.next());
            sb.append(otherName.typeID.identifier);
            sb.append(":");
            try {
                ASN1Primitive aSN1Primitive = otherName.value;
                aSN1Primitive.getClass();
                sb.append(Hex.toHexString(aSN1Primitive.getEncoded()));
            } catch (IOException e) {
                sb.append(e.toString());
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static boolean withinDNSubtree(ASN1Sequence aSN1Sequence, ASN1Sequence aSN1Sequence2) {
        if (aSN1Sequence2.size() < 1 || aSN1Sequence2.size() > aSN1Sequence.size()) {
            return false;
        }
        RDN rdn = RDN.getInstance(aSN1Sequence2.getObjectAt(0));
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < aSN1Sequence.size()) {
                if (IETFUtils.rDNAreEqual(rdn, RDN.getInstance(aSN1Sequence.getObjectAt(i)))) {
                    break;
                }
                i2 = i;
                i++;
            } else {
                i = i2;
                break;
            }
        }
        if (aSN1Sequence2.size() > aSN1Sequence.size() - i) {
            return false;
        }
        for (int i3 = 0; i3 < aSN1Sequence2.size(); i3++) {
            RDN rdn2 = RDN.getInstance(aSN1Sequence2.getObjectAt(i3));
            RDN rdn3 = RDN.getInstance(aSN1Sequence.getObjectAt(i + i3));
            if (rdn2.values.elements.length != rdn3.values.elements.length || !rdn2.getFirst().type.equals((ASN1Primitive) rdn3.getFirst().type)) {
                return false;
            }
            if (rdn2.values.elements.length == 1 && rdn2.getFirst().type.equals((ASN1Primitive) RFC4519Style.serialNumber)) {
                if (!rdn3.getFirst().value.toString().startsWith(rdn2.getFirst().value.toString())) {
                    return false;
                }
            } else if (!IETFUtils.rDNAreEqual(rdn2, rdn3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean withinDomain(String str, String str2) {
        if (str2.startsWith(".")) {
            str2 = str2.substring(1);
        }
        String[] split = Strings.split(str2);
        String[] split2 = Strings.split(str);
        if (split2.length <= split.length) {
            return false;
        }
        int length = split2.length - split.length;
        for (int i = -1; i < split.length; i++) {
            if (i == -1) {
                if (split2[i + length].equals("")) {
                    return false;
                }
            } else if (!split[i].equalsIgnoreCase(split2[i + length])) {
                return false;
            }
        }
        return true;
    }

    public final void checkExcluded(GeneralName generalName) {
        int i = generalName.tag;
        ASN1Encodable aSN1Encodable = generalName.obj;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i == 7) {
                                Set set = this.excludedSubtreesIP;
                                byte[] bArr = ASN1OctetString.getInstance(aSN1Encodable).string;
                                if (!set.isEmpty()) {
                                    Iterator it = set.iterator();
                                    while (it.hasNext()) {
                                        if (isIPConstrained(bArr, (byte[]) it.next())) {
                                            throw new NameConstraintValidatorException("IP is from an excluded subtree.");
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Set set2 = this.excludedSubtreesURI;
                        String extractNameAsString = extractNameAsString(generalName);
                        if (!set2.isEmpty()) {
                            Iterator it2 = set2.iterator();
                            while (it2.hasNext()) {
                                if (isUriConstrained(extractNameAsString, (String) it2.next())) {
                                    throw new NameConstraintValidatorException("URI is from an excluded subtree.");
                                }
                            }
                            return;
                        }
                        return;
                    }
                    checkExcludedDN(X500Name.getInstance(aSN1Encodable));
                    return;
                }
                Set<String> set3 = this.excludedSubtreesDNS;
                String extractNameAsString2 = extractNameAsString(generalName);
                if (!set3.isEmpty()) {
                    for (String str : set3) {
                        if (withinDomain(extractNameAsString2, str) || extractNameAsString2.equalsIgnoreCase(str)) {
                            throw new NameConstraintValidatorException("DNS is from an excluded subtree.");
                        }
                    }
                    return;
                }
                return;
            }
            Set set4 = this.excludedSubtreesEmail;
            String extractNameAsString3 = extractNameAsString(generalName);
            if (!set4.isEmpty()) {
                Iterator it3 = set4.iterator();
                while (it3.hasNext()) {
                    if (emailIsConstrained(extractNameAsString3, (String) it3.next())) {
                        throw new NameConstraintValidatorException("Email address is from an excluded subtree.");
                    }
                }
                return;
            }
            return;
        }
        Set set5 = this.excludedSubtreesOtherName;
        OtherName otherName = OtherName.getInstance(aSN1Encodable);
        if (!set5.isEmpty()) {
            Iterator it4 = set5.iterator();
            while (it4.hasNext()) {
                if (OtherName.getInstance(it4.next()).equals(otherName)) {
                    throw new NameConstraintValidatorException("OtherName is from an excluded subtree.");
                }
            }
        }
    }

    public final void checkExcludedDN(X500Name x500Name) {
        Set set = this.excludedSubtreesDN;
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(x500Name);
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (withinDNSubtree(aSN1Sequence, (ASN1Sequence) it.next())) {
                    throw new NameConstraintValidatorException("Subject distinguished name is from an excluded subtree");
                }
            }
        }
    }

    public final void checkPermitted(GeneralName generalName) {
        int i = generalName.tag;
        ASN1Encodable aSN1Encodable = generalName.obj;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i == 7) {
                                Set set = this.permittedSubtreesIP;
                                byte[] bArr = ASN1OctetString.getInstance(aSN1Encodable).string;
                                if (set != null) {
                                    HashSet hashSet = (HashSet) set;
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        if (isIPConstrained(bArr, (byte[]) it.next())) {
                                            return;
                                        }
                                    }
                                    if (bArr.length != 0 || hashSet.size() != 0) {
                                        throw new NameConstraintValidatorException("IP is not from a permitted subtree.");
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Set set2 = this.permittedSubtreesURI;
                        String extractNameAsString = extractNameAsString(generalName);
                        if (set2 != null) {
                            HashSet hashSet2 = (HashSet) set2;
                            Iterator it2 = hashSet2.iterator();
                            while (it2.hasNext()) {
                                if (isUriConstrained(extractNameAsString, (String) it2.next())) {
                                    return;
                                }
                            }
                            if (extractNameAsString.length() != 0 || hashSet2.size() != 0) {
                                throw new NameConstraintValidatorException("URI is not from a permitted subtree.");
                            }
                            return;
                        }
                        return;
                    }
                    checkPermittedDN(X500Name.getInstance(aSN1Encodable));
                    return;
                }
                Set set3 = this.permittedSubtreesDNS;
                String extractNameAsString2 = extractNameAsString(generalName);
                if (set3 != null) {
                    HashSet hashSet3 = (HashSet) set3;
                    Iterator it3 = hashSet3.iterator();
                    while (it3.hasNext()) {
                        String str = (String) it3.next();
                        if (withinDomain(extractNameAsString2, str) || extractNameAsString2.equalsIgnoreCase(str)) {
                            return;
                        }
                    }
                    if (extractNameAsString2.length() != 0 || hashSet3.size() != 0) {
                        throw new NameConstraintValidatorException("DNS is not from a permitted subtree.");
                    }
                    return;
                }
                return;
            }
            Set set4 = this.permittedSubtreesEmail;
            String extractNameAsString3 = extractNameAsString(generalName);
            if (set4 != null) {
                HashSet hashSet4 = (HashSet) set4;
                Iterator it4 = hashSet4.iterator();
                while (it4.hasNext()) {
                    if (emailIsConstrained(extractNameAsString3, (String) it4.next())) {
                        return;
                    }
                }
                if (extractNameAsString3.length() != 0 || hashSet4.size() != 0) {
                    throw new NameConstraintValidatorException("Subject email address is not from a permitted subtree.");
                }
                return;
            }
            return;
        }
        Set set5 = this.permittedSubtreesOtherName;
        OtherName otherName = OtherName.getInstance(aSN1Encodable);
        if (set5 != null) {
            Iterator it5 = ((HashSet) set5).iterator();
            while (it5.hasNext()) {
                if (OtherName.getInstance(it5.next()).equals(otherName)) {
                    return;
                }
            }
            throw new NameConstraintValidatorException("Subject OtherName is not from a permitted subtree.");
        }
    }

    public final void checkPermittedDN(X500Name x500Name) {
        Set set = this.permittedSubtreesDN;
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(x500Name.rdnSeq);
        if (set != null) {
            HashSet hashSet = (HashSet) set;
            if (!hashSet.isEmpty() || aSN1Sequence.size() != 0) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    if (withinDNSubtree(aSN1Sequence, (ASN1Sequence) it.next())) {
                        return;
                    }
                }
                throw new NameConstraintValidatorException("Subject distinguished name is not from a permitted subtree");
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PKIXNameConstraintValidator)) {
            return false;
        }
        PKIXNameConstraintValidator pKIXNameConstraintValidator = (PKIXNameConstraintValidator) obj;
        if (!collectionsAreEqual(pKIXNameConstraintValidator.excludedSubtreesDN, this.excludedSubtreesDN) || !collectionsAreEqual(pKIXNameConstraintValidator.excludedSubtreesDNS, this.excludedSubtreesDNS) || !collectionsAreEqual(pKIXNameConstraintValidator.excludedSubtreesEmail, this.excludedSubtreesEmail) || !collectionsAreEqual(pKIXNameConstraintValidator.excludedSubtreesIP, this.excludedSubtreesIP) || !collectionsAreEqual(pKIXNameConstraintValidator.excludedSubtreesURI, this.excludedSubtreesURI) || !collectionsAreEqual(pKIXNameConstraintValidator.excludedSubtreesOtherName, this.excludedSubtreesOtherName) || !collectionsAreEqual(pKIXNameConstraintValidator.permittedSubtreesDN, this.permittedSubtreesDN) || !collectionsAreEqual(pKIXNameConstraintValidator.permittedSubtreesDNS, this.permittedSubtreesDNS) || !collectionsAreEqual(pKIXNameConstraintValidator.permittedSubtreesEmail, this.permittedSubtreesEmail) || !collectionsAreEqual(pKIXNameConstraintValidator.permittedSubtreesIP, this.permittedSubtreesIP) || !collectionsAreEqual(pKIXNameConstraintValidator.permittedSubtreesURI, this.permittedSubtreesURI) || !collectionsAreEqual(pKIXNameConstraintValidator.permittedSubtreesOtherName, this.permittedSubtreesOtherName)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return hashCollection(this.permittedSubtreesOtherName) + hashCollection(this.permittedSubtreesURI) + hashCollection(this.permittedSubtreesIP) + hashCollection(this.permittedSubtreesEmail) + hashCollection(this.permittedSubtreesDNS) + hashCollection(this.permittedSubtreesDN) + hashCollection(this.excludedSubtreesOtherName) + hashCollection(this.excludedSubtreesURI) + hashCollection(this.excludedSubtreesIP) + hashCollection(this.excludedSubtreesEmail) + hashCollection(this.excludedSubtreesDNS) + hashCollection(this.excludedSubtreesDN);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("permitted:");
        String str = Strings.LINE_SEPARATOR;
        sb.append(str);
        if (this.permittedSubtreesDN != null) {
            sb.append("DN:");
            sb.append(str);
            sb.append(this.permittedSubtreesDN.toString());
            sb.append(str);
        }
        if (this.permittedSubtreesDNS != null) {
            sb.append("DNS:");
            sb.append(str);
            sb.append(this.permittedSubtreesDNS.toString());
            sb.append(str);
        }
        if (this.permittedSubtreesEmail != null) {
            sb.append("Email:");
            sb.append(str);
            sb.append(this.permittedSubtreesEmail.toString());
            sb.append(str);
        }
        if (this.permittedSubtreesURI != null) {
            sb.append("URI:");
            sb.append(str);
            sb.append(this.permittedSubtreesURI.toString());
            sb.append(str);
        }
        if (this.permittedSubtreesIP != null) {
            sb.append("IP:");
            sb.append(str);
            sb.append(stringifyIPCollection(this.permittedSubtreesIP));
            sb.append(str);
        }
        if (this.permittedSubtreesOtherName != null) {
            sb.append("OtherName:");
            sb.append(str);
            sb.append(stringifyOtherNameCollection(this.permittedSubtreesOtherName));
            sb.append(str);
        }
        sb.append("excluded:");
        sb.append(str);
        if (!this.excludedSubtreesDN.isEmpty()) {
            sb.append("DN:");
            sb.append(str);
            sb.append(this.excludedSubtreesDN.toString());
            sb.append(str);
        }
        if (!this.excludedSubtreesDNS.isEmpty()) {
            sb.append("DNS:");
            sb.append(str);
            sb.append(this.excludedSubtreesDNS.toString());
            sb.append(str);
        }
        if (!this.excludedSubtreesEmail.isEmpty()) {
            sb.append("Email:");
            sb.append(str);
            sb.append(this.excludedSubtreesEmail.toString());
            sb.append(str);
        }
        if (!this.excludedSubtreesURI.isEmpty()) {
            sb.append("URI:");
            sb.append(str);
            sb.append(this.excludedSubtreesURI.toString());
            sb.append(str);
        }
        if (!this.excludedSubtreesIP.isEmpty()) {
            sb.append("IP:");
            sb.append(str);
            sb.append(stringifyIPCollection(this.excludedSubtreesIP));
            sb.append(str);
        }
        if (!this.excludedSubtreesOtherName.isEmpty()) {
            sb.append("OtherName:");
            sb.append(str);
            sb.append(stringifyOtherNameCollection(this.excludedSubtreesOtherName));
            sb.append(str);
        }
        return sb.toString();
    }
}
