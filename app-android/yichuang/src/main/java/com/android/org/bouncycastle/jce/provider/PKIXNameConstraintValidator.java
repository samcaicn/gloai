package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.x509.GeneralName;
import com.android.org.bouncycastle.asn1.x509.GeneralSubtree;
import com.android.org.bouncycastle.asn1.x509.OtherName;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.Integers;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class PKIXNameConstraintValidator {
    public com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator validator;

    public final void addExcludedSubtree(GeneralSubtree generalSubtree) {
        HashSet hashSet;
        com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator pKIXNameConstraintValidator = this.validator;
        pKIXNameConstraintValidator.getClass();
        GeneralName generalName = generalSubtree.base;
        int i = generalName.tag;
        ASN1Encodable aSN1Encodable = generalName.obj;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i == 7) {
                                Set<byte[]> set = pKIXNameConstraintValidator.excludedSubtreesIP;
                                byte[] bArr = ASN1OctetString.getInstance(aSN1Encodable).string;
                                if (set.isEmpty()) {
                                    if (bArr != null) {
                                        set.add(bArr);
                                    }
                                } else {
                                    HashSet hashSet2 = new HashSet();
                                    for (byte[] bArr2 : set) {
                                        HashSet hashSet3 = new HashSet();
                                        if (Arrays.areEqual(bArr2, bArr)) {
                                            hashSet3.add(bArr2);
                                        } else {
                                            hashSet3.add(bArr2);
                                            hashSet3.add(bArr);
                                        }
                                        hashSet2.addAll(hashSet3);
                                    }
                                    set = hashSet2;
                                }
                                pKIXNameConstraintValidator.excludedSubtreesIP = set;
                                return;
                            }
                            throw new IllegalStateException("Unknown tag encountered: " + generalName.tag);
                        }
                        Set<String> set2 = pKIXNameConstraintValidator.excludedSubtreesURI;
                        String extractNameAsString = com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.extractNameAsString(generalName);
                        if (set2.isEmpty()) {
                            set2.add(extractNameAsString);
                        } else {
                            HashSet hashSet4 = new HashSet();
                            for (String str : set2) {
                                if (str.indexOf(64) != -1) {
                                    String substring = str.substring(str.indexOf(64) + 1);
                                    if (extractNameAsString.indexOf(64) != -1) {
                                        if (str.equalsIgnoreCase(extractNameAsString)) {
                                            hashSet4.add(str);
                                        } else {
                                            hashSet4.add(str);
                                            hashSet4.add(extractNameAsString);
                                        }
                                    } else if (extractNameAsString.startsWith(".")) {
                                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(substring, extractNameAsString)) {
                                            hashSet4.add(extractNameAsString);
                                        } else {
                                            hashSet4.add(str);
                                            hashSet4.add(extractNameAsString);
                                        }
                                    } else if (substring.equalsIgnoreCase(extractNameAsString)) {
                                        hashSet4.add(extractNameAsString);
                                    } else {
                                        hashSet4.add(str);
                                        hashSet4.add(extractNameAsString);
                                    }
                                } else if (str.startsWith(".")) {
                                    if (extractNameAsString.indexOf(64) != -1) {
                                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString.substring(str.indexOf(64) + 1), str)) {
                                            hashSet4.add(str);
                                        } else {
                                            hashSet4.add(str);
                                            hashSet4.add(extractNameAsString);
                                        }
                                    } else if (extractNameAsString.startsWith(".")) {
                                        if (!com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str, extractNameAsString) && !str.equalsIgnoreCase(extractNameAsString)) {
                                            if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString, str)) {
                                                hashSet4.add(str);
                                            } else {
                                                hashSet4.add(str);
                                                hashSet4.add(extractNameAsString);
                                            }
                                        } else {
                                            hashSet4.add(extractNameAsString);
                                        }
                                    } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString, str)) {
                                        hashSet4.add(str);
                                    } else {
                                        hashSet4.add(str);
                                        hashSet4.add(extractNameAsString);
                                    }
                                } else if (extractNameAsString.indexOf(64) != -1) {
                                    if (extractNameAsString.substring(str.indexOf(64) + 1).equalsIgnoreCase(str)) {
                                        hashSet4.add(str);
                                    } else {
                                        hashSet4.add(str);
                                        hashSet4.add(extractNameAsString);
                                    }
                                } else if (extractNameAsString.startsWith(".")) {
                                    if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str, extractNameAsString)) {
                                        hashSet4.add(extractNameAsString);
                                    } else {
                                        hashSet4.add(str);
                                        hashSet4.add(extractNameAsString);
                                    }
                                } else if (str.equalsIgnoreCase(extractNameAsString)) {
                                    hashSet4.add(str);
                                } else {
                                    hashSet4.add(str);
                                    hashSet4.add(extractNameAsString);
                                }
                            }
                            set2 = hashSet4;
                        }
                        pKIXNameConstraintValidator.excludedSubtreesURI = set2;
                        return;
                    }
                    Set set3 = pKIXNameConstraintValidator.excludedSubtreesDN;
                    ASN1Sequence aSN1Sequence = (ASN1Sequence) aSN1Encodable.toASN1Primitive();
                    if (set3.isEmpty()) {
                        if (aSN1Sequence != null) {
                            set3.add(aSN1Sequence);
                        }
                    } else {
                        HashSet hashSet5 = new HashSet();
                        Iterator it = set3.iterator();
                        while (it.hasNext()) {
                            ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(it.next());
                            if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDNSubtree(aSN1Sequence, aSN1Sequence2)) {
                                hashSet5.add(aSN1Sequence2);
                            } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDNSubtree(aSN1Sequence2, aSN1Sequence)) {
                                hashSet5.add(aSN1Sequence);
                            } else {
                                hashSet5.add(aSN1Sequence2);
                                hashSet5.add(aSN1Sequence);
                            }
                        }
                        set3 = hashSet5;
                    }
                    pKIXNameConstraintValidator.excludedSubtreesDN = set3;
                    return;
                }
                Set<String> set4 = pKIXNameConstraintValidator.excludedSubtreesDNS;
                String extractNameAsString2 = com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.extractNameAsString(generalName);
                if (set4.isEmpty()) {
                    set4.add(extractNameAsString2);
                } else {
                    HashSet hashSet6 = new HashSet();
                    for (String str2 : set4) {
                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str2, extractNameAsString2)) {
                            hashSet6.add(extractNameAsString2);
                        } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString2, str2)) {
                            hashSet6.add(str2);
                        } else {
                            hashSet6.add(str2);
                            hashSet6.add(extractNameAsString2);
                        }
                    }
                    set4 = hashSet6;
                }
                pKIXNameConstraintValidator.excludedSubtreesDNS = set4;
                return;
            }
            Set<String> set5 = pKIXNameConstraintValidator.excludedSubtreesEmail;
            String extractNameAsString3 = com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.extractNameAsString(generalName);
            if (set5.isEmpty()) {
                set5.add(extractNameAsString3);
            } else {
                HashSet hashSet7 = new HashSet();
                for (String str3 : set5) {
                    if (str3.indexOf(64) != -1) {
                        String substring2 = str3.substring(str3.indexOf(64) + 1);
                        if (extractNameAsString3.indexOf(64) != -1) {
                            if (str3.equalsIgnoreCase(extractNameAsString3)) {
                                hashSet7.add(str3);
                            } else {
                                hashSet7.add(str3);
                                hashSet7.add(extractNameAsString3);
                            }
                        } else if (extractNameAsString3.startsWith(".")) {
                            if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(substring2, extractNameAsString3)) {
                                hashSet7.add(extractNameAsString3);
                            } else {
                                hashSet7.add(str3);
                                hashSet7.add(extractNameAsString3);
                            }
                        } else if (substring2.equalsIgnoreCase(extractNameAsString3)) {
                            hashSet7.add(extractNameAsString3);
                        } else {
                            hashSet7.add(str3);
                            hashSet7.add(extractNameAsString3);
                        }
                    } else if (str3.startsWith(".")) {
                        if (extractNameAsString3.indexOf(64) != -1) {
                            if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString3.substring(str3.indexOf(64) + 1), str3)) {
                                hashSet7.add(str3);
                            } else {
                                hashSet7.add(str3);
                                hashSet7.add(extractNameAsString3);
                            }
                        } else if (extractNameAsString3.startsWith(".")) {
                            if (!com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str3, extractNameAsString3) && !str3.equalsIgnoreCase(extractNameAsString3)) {
                                if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString3, str3)) {
                                    hashSet7.add(str3);
                                } else {
                                    hashSet7.add(str3);
                                    hashSet7.add(extractNameAsString3);
                                }
                            } else {
                                hashSet7.add(extractNameAsString3);
                            }
                        } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString3, str3)) {
                            hashSet7.add(str3);
                        } else {
                            hashSet7.add(str3);
                            hashSet7.add(extractNameAsString3);
                        }
                    } else if (extractNameAsString3.indexOf(64) != -1) {
                        if (extractNameAsString3.substring(str3.indexOf(64) + 1).equalsIgnoreCase(str3)) {
                            hashSet7.add(str3);
                        } else {
                            hashSet7.add(str3);
                            hashSet7.add(extractNameAsString3);
                        }
                    } else if (extractNameAsString3.startsWith(".")) {
                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str3, extractNameAsString3)) {
                            hashSet7.add(extractNameAsString3);
                        } else {
                            hashSet7.add(str3);
                            hashSet7.add(extractNameAsString3);
                        }
                    } else if (str3.equalsIgnoreCase(extractNameAsString3)) {
                        hashSet7.add(str3);
                    } else {
                        hashSet7.add(str3);
                        hashSet7.add(extractNameAsString3);
                    }
                }
                set5 = hashSet7;
            }
            pKIXNameConstraintValidator.excludedSubtreesEmail = set5;
            return;
        }
        Set set6 = pKIXNameConstraintValidator.excludedSubtreesOtherName;
        OtherName otherName = OtherName.getInstance(aSN1Encodable);
        if (set6 != null) {
            hashSet = new HashSet(set6);
        } else {
            hashSet = new HashSet();
        }
        hashSet.add(otherName);
        pKIXNameConstraintValidator.excludedSubtreesOtherName = hashSet;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PKIXNameConstraintValidator)) {
            return false;
        }
        return this.validator.equals(((PKIXNameConstraintValidator) obj).validator);
    }

    public final int hashCode() {
        return this.validator.hashCode();
    }

    public final void intersectPermittedSubtree(GeneralSubtree[] generalSubtreeArr) {
        Iterator it;
        int i;
        Iterator it2;
        Iterator it3;
        Set set;
        Set set2;
        int i2;
        int i3;
        com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator pKIXNameConstraintValidator = this.validator;
        pKIXNameConstraintValidator.getClass();
        HashMap hashMap = new HashMap();
        int i4 = 0;
        for (int i5 = 0; i5 != generalSubtreeArr.length; i5++) {
            GeneralSubtree generalSubtree = generalSubtreeArr[i5];
            Integer valueOf = Integers.valueOf(generalSubtree.base.tag);
            if (hashMap.get(valueOf) == null) {
                hashMap.put(valueOf, new HashSet());
            }
            ((Set) hashMap.get(valueOf)).add(generalSubtree);
        }
        Iterator it4 = hashMap.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry = (Map.Entry) it4.next();
            int intValue = ((Integer) entry.getKey()).intValue();
            if (intValue != 0) {
                char c = 1;
                if (intValue != 1) {
                    int i6 = 2;
                    if (intValue != 2) {
                        if (intValue != 4) {
                            if (intValue != 6) {
                                if (intValue == 7) {
                                    Set set3 = pKIXNameConstraintValidator.permittedSubtreesIP;
                                    Set set4 = (Set) entry.getValue();
                                    HashSet hashSet = new HashSet();
                                    Iterator it5 = set4.iterator();
                                    while (it5.hasNext()) {
                                        byte[] bArr = ASN1OctetString.getInstance(((GeneralSubtree) it5.next()).base.obj).string;
                                        if (set3 == null) {
                                            if (bArr != null) {
                                                hashSet.add(bArr);
                                            }
                                        } else {
                                            Iterator it6 = ((HashSet) set3).iterator();
                                            while (it6.hasNext()) {
                                                byte[] bArr2 = (byte[]) it6.next();
                                                if (bArr2.length != bArr.length) {
                                                    set2 = Collections.EMPTY_SET;
                                                    it2 = it4;
                                                    it3 = it5;
                                                    set = set3;
                                                    i2 = i6;
                                                    i3 = i4;
                                                } else {
                                                    int length = bArr2.length / i6;
                                                    byte[] bArr3 = new byte[length];
                                                    byte[] bArr4 = new byte[length];
                                                    System.arraycopy(bArr2, i4, bArr3, i4, length);
                                                    System.arraycopy(bArr2, length, bArr4, i4, length);
                                                    byte[] bArr5 = new byte[length];
                                                    byte[] bArr6 = new byte[length];
                                                    System.arraycopy(bArr, i4, bArr5, i4, length);
                                                    System.arraycopy(bArr, length, bArr6, i4, length);
                                                    byte[][] bArr7 = {bArr3, bArr4, bArr5, bArr6};
                                                    byte[] bArr8 = bArr7[i4];
                                                    byte[] bArr9 = bArr7[c];
                                                    byte[] bArr10 = bArr7[i6];
                                                    byte[] bArr11 = bArr7[3];
                                                    int length2 = bArr8.length;
                                                    byte[] bArr12 = new byte[length2];
                                                    byte[] bArr13 = new byte[length2];
                                                    byte[] bArr14 = new byte[length2];
                                                    byte[] bArr15 = new byte[length2];
                                                    it2 = it4;
                                                    int i7 = 0;
                                                    while (i7 < length2) {
                                                        Iterator it7 = it5;
                                                        bArr12[i7] = (byte) (bArr8[i7] & bArr9[i7]);
                                                        byte b = bArr8[i7];
                                                        Set set5 = set3;
                                                        byte b2 = bArr9[i7];
                                                        bArr13[i7] = (byte) ((b & b2) | (~b2));
                                                        bArr14[i7] = (byte) (bArr10[i7] & bArr11[i7]);
                                                        byte b3 = bArr10[i7];
                                                        byte b4 = bArr11[i7];
                                                        bArr15[i7] = (byte) ((b3 & b4) | (~b4));
                                                        i7++;
                                                        set3 = set5;
                                                        it5 = it7;
                                                    }
                                                    it3 = it5;
                                                    set = set3;
                                                    byte[][] bArr16 = {bArr12, bArr13, bArr14, bArr15};
                                                    byte[] bArr17 = bArr16[1];
                                                    byte[] bArr18 = bArr16[3];
                                                    int i8 = 0;
                                                    while (true) {
                                                        if (i8 < bArr17.length) {
                                                            if ((bArr17[i8] & 65535) < (bArr18[i8] & 65535)) {
                                                                break;
                                                            } else {
                                                                i8++;
                                                            }
                                                        } else {
                                                            bArr17 = bArr18;
                                                            break;
                                                        }
                                                    }
                                                    byte[] bArr19 = bArr16[0];
                                                    byte[] bArr20 = bArr16[2];
                                                    int i9 = 0;
                                                    while (true) {
                                                        if (i9 < bArr19.length) {
                                                            if ((bArr19[i9] & 65535) > (bArr20[i9] & 65535)) {
                                                                break;
                                                            } else {
                                                                i9++;
                                                            }
                                                        } else {
                                                            bArr19 = bArr20;
                                                            break;
                                                        }
                                                    }
                                                    if (!Arrays.areEqual(bArr19, bArr17)) {
                                                        int i10 = 0;
                                                        while (true) {
                                                            if (i10 >= bArr19.length) {
                                                                break;
                                                            }
                                                            if ((bArr19[i10] & 65535) > (bArr17[i10] & 65535)) {
                                                                bArr17 = bArr19;
                                                                break;
                                                            }
                                                            i10++;
                                                        }
                                                        if (Arrays.areEqual(bArr17, bArr19)) {
                                                            set2 = Collections.EMPTY_SET;
                                                            i2 = 2;
                                                            i3 = 0;
                                                        }
                                                    }
                                                    byte[] bArr21 = bArr16[0];
                                                    i2 = 2;
                                                    byte[] bArr22 = bArr16[2];
                                                    int length3 = bArr21.length;
                                                    byte[] bArr23 = new byte[length3];
                                                    for (int i11 = 0; i11 < bArr21.length; i11++) {
                                                        bArr23[i11] = (byte) (bArr21[i11] | bArr22[i11]);
                                                    }
                                                    byte[] bArr24 = new byte[bArr9.length];
                                                    for (int i12 = 0; i12 < bArr9.length; i12++) {
                                                        bArr24[i12] = (byte) (bArr9[i12] | bArr11[i12]);
                                                    }
                                                    byte[] bArr25 = new byte[length3 * 2];
                                                    i3 = 0;
                                                    System.arraycopy(bArr23, 0, bArr25, 0, length3);
                                                    System.arraycopy(bArr24, 0, bArr25, length3, length3);
                                                    set2 = Collections.singleton(bArr25);
                                                }
                                                hashSet.addAll(set2);
                                                i4 = i3;
                                                it4 = it2;
                                                set3 = set;
                                                c = 1;
                                                i6 = i2;
                                                it5 = it3;
                                            }
                                        }
                                        i4 = i4;
                                        it4 = it4;
                                        set3 = set3;
                                        c = 1;
                                        i6 = i6;
                                        it5 = it5;
                                    }
                                    it = it4;
                                    i = i4;
                                    pKIXNameConstraintValidator.permittedSubtreesIP = hashSet;
                                } else {
                                    throw new IllegalStateException("Unknown tag encountered: " + intValue);
                                }
                            } else {
                                it = it4;
                                i = i4;
                                Set set6 = pKIXNameConstraintValidator.permittedSubtreesURI;
                                Set set7 = (Set) entry.getValue();
                                HashSet hashSet2 = new HashSet();
                                Iterator it8 = set7.iterator();
                                while (it8.hasNext()) {
                                    String extractNameAsString = com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.extractNameAsString(((GeneralSubtree) it8.next()).base);
                                    if (set6 == null) {
                                        hashSet2.add(extractNameAsString);
                                    } else {
                                        Iterator it9 = ((HashSet) set6).iterator();
                                        while (it9.hasNext()) {
                                            String str = (String) it9.next();
                                            if (str.indexOf(64) != -1) {
                                                String substring = str.substring(str.indexOf(64) + 1);
                                                if (extractNameAsString.indexOf(64) != -1) {
                                                    if (str.equalsIgnoreCase(extractNameAsString)) {
                                                        hashSet2.add(str);
                                                    }
                                                } else if (extractNameAsString.startsWith(".")) {
                                                    if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(substring, extractNameAsString)) {
                                                        hashSet2.add(str);
                                                    }
                                                } else if (substring.equalsIgnoreCase(extractNameAsString)) {
                                                    hashSet2.add(str);
                                                }
                                            } else if (str.startsWith(".")) {
                                                if (extractNameAsString.indexOf(64) != -1) {
                                                    if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString.substring(str.indexOf(64) + 1), str)) {
                                                        hashSet2.add(extractNameAsString);
                                                    }
                                                } else if (extractNameAsString.startsWith(".")) {
                                                    if (!com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str, extractNameAsString) && !str.equalsIgnoreCase(extractNameAsString)) {
                                                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString, str)) {
                                                            hashSet2.add(extractNameAsString);
                                                        }
                                                    } else {
                                                        hashSet2.add(str);
                                                    }
                                                } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString, str)) {
                                                    hashSet2.add(extractNameAsString);
                                                }
                                            } else if (extractNameAsString.indexOf(64) != -1) {
                                                if (extractNameAsString.substring(extractNameAsString.indexOf(64) + 1).equalsIgnoreCase(str)) {
                                                    hashSet2.add(extractNameAsString);
                                                }
                                            } else if (extractNameAsString.startsWith(".")) {
                                                if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str, extractNameAsString)) {
                                                    hashSet2.add(str);
                                                }
                                            } else if (str.equalsIgnoreCase(extractNameAsString)) {
                                                hashSet2.add(str);
                                            }
                                        }
                                    }
                                }
                                pKIXNameConstraintValidator.permittedSubtreesURI = hashSet2;
                            }
                        } else {
                            it = it4;
                            i = i4;
                            Set set8 = pKIXNameConstraintValidator.permittedSubtreesDN;
                            Set set9 = (Set) entry.getValue();
                            HashSet hashSet3 = new HashSet();
                            Iterator it10 = set9.iterator();
                            while (it10.hasNext()) {
                                ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(((GeneralSubtree) it10.next()).base.obj.toASN1Primitive());
                                if (set8 == null) {
                                    if (aSN1Sequence != null) {
                                        hashSet3.add(aSN1Sequence);
                                    }
                                } else {
                                    Iterator it11 = ((HashSet) set8).iterator();
                                    while (it11.hasNext()) {
                                        ASN1Sequence aSN1Sequence2 = (ASN1Sequence) it11.next();
                                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDNSubtree(aSN1Sequence, aSN1Sequence2)) {
                                            hashSet3.add(aSN1Sequence);
                                        } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDNSubtree(aSN1Sequence2, aSN1Sequence)) {
                                            hashSet3.add(aSN1Sequence2);
                                        }
                                    }
                                }
                            }
                            pKIXNameConstraintValidator.permittedSubtreesDN = hashSet3;
                        }
                    } else {
                        it = it4;
                        i = i4;
                        Set set10 = pKIXNameConstraintValidator.permittedSubtreesDNS;
                        Set set11 = (Set) entry.getValue();
                        HashSet hashSet4 = new HashSet();
                        Iterator it12 = set11.iterator();
                        while (it12.hasNext()) {
                            String extractNameAsString2 = com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.extractNameAsString(((GeneralSubtree) it12.next()).base);
                            if (set10 == null) {
                                hashSet4.add(extractNameAsString2);
                            } else {
                                Iterator it13 = ((HashSet) set10).iterator();
                                while (it13.hasNext()) {
                                    String str2 = (String) it13.next();
                                    if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str2, extractNameAsString2)) {
                                        hashSet4.add(str2);
                                    } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString2, str2)) {
                                        hashSet4.add(extractNameAsString2);
                                    }
                                }
                            }
                        }
                        pKIXNameConstraintValidator.permittedSubtreesDNS = hashSet4;
                    }
                } else {
                    it = it4;
                    i = i4;
                    Set set12 = pKIXNameConstraintValidator.permittedSubtreesEmail;
                    Set set13 = (Set) entry.getValue();
                    HashSet hashSet5 = new HashSet();
                    Iterator it14 = set13.iterator();
                    while (it14.hasNext()) {
                        String extractNameAsString3 = com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.extractNameAsString(((GeneralSubtree) it14.next()).base);
                        if (set12 == null) {
                            hashSet5.add(extractNameAsString3);
                        } else {
                            Iterator it15 = ((HashSet) set12).iterator();
                            while (it15.hasNext()) {
                                String str3 = (String) it15.next();
                                if (extractNameAsString3.indexOf(64) != -1) {
                                    String substring2 = extractNameAsString3.substring(extractNameAsString3.indexOf(64) + 1);
                                    if (str3.indexOf(64) != -1) {
                                        if (extractNameAsString3.equalsIgnoreCase(str3)) {
                                            hashSet5.add(extractNameAsString3);
                                        }
                                    } else if (str3.startsWith(".")) {
                                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(substring2, str3)) {
                                            hashSet5.add(extractNameAsString3);
                                        }
                                    } else if (substring2.equalsIgnoreCase(str3)) {
                                        hashSet5.add(extractNameAsString3);
                                    }
                                } else if (extractNameAsString3.startsWith(".")) {
                                    if (str3.indexOf(64) != -1) {
                                        if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str3.substring(extractNameAsString3.indexOf(64) + 1), extractNameAsString3)) {
                                            hashSet5.add(str3);
                                        }
                                    } else if (str3.startsWith(".")) {
                                        if (!com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString3, str3) && !extractNameAsString3.equalsIgnoreCase(str3)) {
                                            if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str3, extractNameAsString3)) {
                                                hashSet5.add(str3);
                                            }
                                        } else {
                                            hashSet5.add(extractNameAsString3);
                                        }
                                    } else if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(str3, extractNameAsString3)) {
                                        hashSet5.add(str3);
                                    }
                                } else if (str3.indexOf(64) != -1) {
                                    if (str3.substring(str3.indexOf(64) + 1).equalsIgnoreCase(extractNameAsString3)) {
                                        hashSet5.add(str3);
                                    }
                                } else if (str3.startsWith(".")) {
                                    if (com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator.withinDomain(extractNameAsString3, str3)) {
                                        hashSet5.add(extractNameAsString3);
                                    }
                                } else if (extractNameAsString3.equalsIgnoreCase(str3)) {
                                    hashSet5.add(extractNameAsString3);
                                }
                            }
                        }
                    }
                    pKIXNameConstraintValidator.permittedSubtreesEmail = hashSet5;
                }
            } else {
                it = it4;
                i = i4;
                Set set14 = pKIXNameConstraintValidator.permittedSubtreesOtherName;
                Set set15 = (Set) entry.getValue();
                HashSet hashSet6 = new HashSet();
                Iterator it16 = set15.iterator();
                while (it16.hasNext()) {
                    OtherName otherName = OtherName.getInstance(((GeneralSubtree) it16.next()).base.obj);
                    if (set14 == null) {
                        if (otherName != null) {
                            hashSet6.add(otherName);
                        }
                    } else {
                        Iterator it17 = ((HashSet) set14).iterator();
                        while (it17.hasNext()) {
                            if (otherName.equals(OtherName.getInstance(it17.next()))) {
                                hashSet6.add(otherName);
                            }
                        }
                    }
                }
                pKIXNameConstraintValidator.permittedSubtreesOtherName = hashSet6;
            }
            i4 = i;
            it4 = it;
        }
    }

    public final String toString() {
        return this.validator.toString();
    }
}
