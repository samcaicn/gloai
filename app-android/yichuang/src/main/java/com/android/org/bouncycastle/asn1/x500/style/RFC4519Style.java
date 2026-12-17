package com.android.org.bouncycastle.asn1.x500.style;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers$$ExternalSyntheticOutline0;
import com.android.org.bouncycastle.asn1.x500.RDN;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class RFC4519Style extends AbstractX500NameStyle {
    public static final Hashtable DefaultLookUp;
    public static final Hashtable DefaultSymbols;
    public static final RFC4519Style INSTANCE;
    public static final ASN1ObjectIdentifier c = null;
    public static final ASN1ObjectIdentifier dc = null;
    public static final ASN1ObjectIdentifier dnQualifier = null;
    public static final ASN1ObjectIdentifier serialNumber;
    public static final ASN1ObjectIdentifier telephoneNumber = null;
    public final Hashtable defaultLookUp;
    public final Hashtable defaultSymbols = AbstractX500NameStyle.copyHashTable(DefaultSymbols);

    static {
        ASN1ObjectIdentifier m = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.15");
        ASN1ObjectIdentifier m2 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.6");
        ASN1ObjectIdentifier m3 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.3");
        ASN1ObjectIdentifier m4 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("0.9.2342.19200300.100.1.25");
        ASN1ObjectIdentifier m5 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.13");
        ASN1ObjectIdentifier m6 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.27");
        ASN1ObjectIdentifier m7 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.49");
        ASN1ObjectIdentifier m8 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.46");
        ASN1ObjectIdentifier m9 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.47");
        ASN1ObjectIdentifier m10 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.23");
        ASN1ObjectIdentifier m11 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.44");
        ASN1ObjectIdentifier m12 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.42");
        ASN1ObjectIdentifier m13 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.51");
        ASN1ObjectIdentifier m14 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.43");
        ASN1ObjectIdentifier m15 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.25");
        ASN1ObjectIdentifier m16 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.7");
        ASN1ObjectIdentifier m17 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.31");
        ASN1ObjectIdentifier m18 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.41");
        ASN1ObjectIdentifier m19 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.10");
        ASN1ObjectIdentifier m20 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.11");
        ASN1ObjectIdentifier m21 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.32");
        ASN1ObjectIdentifier m22 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.19");
        ASN1ObjectIdentifier m23 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.16");
        ASN1ObjectIdentifier m24 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.17");
        ASN1ObjectIdentifier m25 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.18");
        ASN1ObjectIdentifier m26 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.28");
        ASN1ObjectIdentifier m27 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.26");
        ASN1ObjectIdentifier m28 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.33");
        ASN1ObjectIdentifier m29 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.14");
        ASN1ObjectIdentifier m30 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.34");
        ASN1ObjectIdentifier m31 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.5");
        serialNumber = m31;
        ASN1ObjectIdentifier m32 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.4");
        ASN1ObjectIdentifier m33 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.8");
        ASN1ObjectIdentifier m34 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.9");
        ASN1ObjectIdentifier m35 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.20");
        ASN1ObjectIdentifier m36 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.22");
        ASN1ObjectIdentifier m37 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.21");
        ASN1ObjectIdentifier m38 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.12");
        ASN1ObjectIdentifier m39 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("0.9.2342.19200300.100.1.1");
        ASN1ObjectIdentifier m40 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.50");
        ASN1ObjectIdentifier m41 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.35");
        ASN1ObjectIdentifier m42 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.24");
        ASN1ObjectIdentifier m43 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.45");
        Hashtable hashtable = new Hashtable();
        DefaultSymbols = hashtable;
        Hashtable hashtable2 = new Hashtable();
        DefaultLookUp = hashtable2;
        hashtable.put(m, "businessCategory");
        hashtable.put(m2, "c");
        hashtable.put(m3, "cn");
        hashtable.put(m4, "dc");
        hashtable.put(m5, "description");
        hashtable.put(m6, "destinationIndicator");
        hashtable.put(m7, "distinguishedName");
        hashtable.put(m8, "dnQualifier");
        hashtable.put(m9, "enhancedSearchGuide");
        hashtable.put(m10, "facsimileTelephoneNumber");
        hashtable.put(m11, "generationQualifier");
        hashtable.put(m12, "givenName");
        hashtable.put(m13, "houseIdentifier");
        hashtable.put(m14, "initials");
        hashtable.put(m15, "internationalISDNNumber");
        hashtable.put(m16, "l");
        hashtable.put(m17, "member");
        hashtable.put(m18, "name");
        hashtable.put(m19, "o");
        hashtable.put(m20, "ou");
        hashtable.put(m21, "owner");
        hashtable.put(m22, "physicalDeliveryOfficeName");
        hashtable.put(m23, "postalAddress");
        hashtable.put(m24, "postalCode");
        hashtable.put(m25, "postOfficeBox");
        hashtable.put(m26, "preferredDeliveryMethod");
        hashtable.put(m27, "registeredAddress");
        hashtable.put(m28, "roleOccupant");
        hashtable.put(m29, "searchGuide");
        hashtable.put(m30, "seeAlso");
        hashtable.put(m31, "serialNumber");
        hashtable.put(m32, "sn");
        hashtable.put(m33, "st");
        hashtable.put(m34, "street");
        hashtable.put(m35, "telephoneNumber");
        hashtable.put(m36, "teletexTerminalIdentifier");
        hashtable.put(m37, "telexNumber");
        hashtable.put(m38, "title");
        hashtable.put(m39, "uid");
        hashtable.put(m40, "uniqueMember");
        hashtable.put(m41, "userPassword");
        hashtable.put(m42, "x121Address");
        hashtable.put(m43, "x500UniqueIdentifier");
        hashtable2.put("businesscategory", m);
        hashtable2.put("c", m2);
        hashtable2.put("cn", m3);
        hashtable2.put("dc", m4);
        hashtable2.put("description", m5);
        hashtable2.put("destinationindicator", m6);
        hashtable2.put("distinguishedname", m7);
        hashtable2.put("dnqualifier", m8);
        hashtable2.put("enhancedsearchguide", m9);
        hashtable2.put("facsimiletelephonenumber", m10);
        hashtable2.put("generationqualifier", m11);
        hashtable2.put("givenname", m12);
        hashtable2.put("houseidentifier", m13);
        hashtable2.put("initials", m14);
        hashtable2.put("internationalisdnnumber", m15);
        hashtable2.put("l", m16);
        hashtable2.put("member", m17);
        hashtable2.put("name", m18);
        hashtable2.put("o", m19);
        hashtable2.put("ou", m20);
        hashtable2.put("owner", m21);
        hashtable2.put("physicaldeliveryofficename", m22);
        hashtable2.put("postaladdress", m23);
        hashtable2.put("postalcode", m24);
        hashtable2.put("postofficebox", m25);
        hashtable2.put("preferreddeliverymethod", m26);
        hashtable2.put("registeredaddress", m27);
        hashtable2.put("roleoccupant", m28);
        hashtable2.put("searchguide", m29);
        hashtable2.put("seealso", m30);
        hashtable2.put("serialnumber", m31);
        hashtable2.put("sn", m32);
        hashtable2.put("st", m33);
        hashtable2.put("street", m34);
        hashtable2.put("telephonenumber", m35);
        hashtable2.put("teletexterminalidentifier", m36);
        hashtable2.put("telexnumber", m37);
        hashtable2.put("title", m38);
        hashtable2.put("uid", m39);
        hashtable2.put("uniquemember", m40);
        hashtable2.put("userpassword", m41);
        hashtable2.put("x121address", m42);
        hashtable2.put("x500uniqueidentifier", m43);
        INSTANCE = new RFC4519Style();
    }

    public RFC4519Style() {
        AbstractX500NameStyle.copyHashTable(DefaultLookUp);
    }

    @Override // com.android.org.bouncycastle.asn1.x500.style.AbstractX500NameStyle
    public final String toString(X500Name x500Name) {
        StringBuffer stringBuffer = new StringBuffer();
        RDN[] rDNs = x500Name.getRDNs();
        boolean z = true;
        for (int length = rDNs.length - 1; length >= 0; length--) {
            if (z) {
                z = false;
            } else {
                stringBuffer.append(',');
            }
            IETFUtils.appendRDN(stringBuffer, rDNs[length], this.defaultSymbols);
        }
        return stringBuffer.toString();
    }
}
