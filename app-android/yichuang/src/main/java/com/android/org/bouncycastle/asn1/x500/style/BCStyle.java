package com.android.org.bouncycastle.asn1.x500.style;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers$$ExternalSyntheticOutline0;
import com.android.org.bouncycastle.asn1.x500.RDN;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class BCStyle extends AbstractX500NameStyle {
    public static final ASN1ObjectIdentifier C = null;
    public static final ASN1ObjectIdentifier DATE_OF_BIRTH = null;
    public static final ASN1ObjectIdentifier DC = null;
    public static final ASN1ObjectIdentifier DN_QUALIFIER = null;
    public static final Hashtable DefaultLookUp;
    public static final Hashtable DefaultSymbols;
    public static final ASN1ObjectIdentifier EmailAddress;
    public static final BCStyle INSTANCE;
    public static final ASN1ObjectIdentifier SN = null;
    public static final ASN1ObjectIdentifier TELEPHONE_NUMBER = null;
    public final Hashtable defaultLookUp;
    public final Hashtable defaultSymbols = AbstractX500NameStyle.copyHashTable(DefaultSymbols);

    static {
        ASN1ObjectIdentifier m = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.6");
        ASN1ObjectIdentifier m2 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.10");
        ASN1ObjectIdentifier m3 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.11");
        ASN1ObjectIdentifier m4 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.12");
        ASN1ObjectIdentifier m5 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.3");
        PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.5");
        ASN1ObjectIdentifier m6 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.9");
        ASN1ObjectIdentifier m7 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.5");
        ASN1ObjectIdentifier m8 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.7");
        ASN1ObjectIdentifier m9 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.8");
        ASN1ObjectIdentifier m10 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.4");
        ASN1ObjectIdentifier m11 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.42");
        ASN1ObjectIdentifier m12 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.43");
        ASN1ObjectIdentifier m13 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.44");
        ASN1ObjectIdentifier m14 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.45");
        ASN1ObjectIdentifier m15 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.13");
        ASN1ObjectIdentifier m16 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.15");
        ASN1ObjectIdentifier m17 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.17");
        ASN1ObjectIdentifier m18 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.46");
        ASN1ObjectIdentifier m19 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.65");
        ASN1ObjectIdentifier m20 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.72");
        ASN1ObjectIdentifier m21 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("1.3.6.1.5.5.7.9.1");
        ASN1ObjectIdentifier m22 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("1.3.6.1.5.5.7.9.2");
        ASN1ObjectIdentifier m23 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("1.3.6.1.5.5.7.9.3");
        ASN1ObjectIdentifier m24 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("1.3.6.1.5.5.7.9.4");
        ASN1ObjectIdentifier m25 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("1.3.6.1.5.5.7.9.5");
        ASN1ObjectIdentifier m26 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("1.3.36.8.3.14");
        ASN1ObjectIdentifier m27 = PKCSObjectIdentifiers$$ExternalSyntheticOutline0.m("2.5.4.16");
        new ASN1ObjectIdentifier("2.5.4.54").intern();
        ASN1ObjectIdentifier aSN1ObjectIdentifier = X509ObjectIdentifiers.id_at_telephoneNumber;
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = X509ObjectIdentifiers.id_at_name;
        ASN1ObjectIdentifier aSN1ObjectIdentifier3 = X509ObjectIdentifiers.id_at_organizationIdentifier;
        ASN1ObjectIdentifier aSN1ObjectIdentifier4 = PKCSObjectIdentifiers.pkcs_9_at_emailAddress;
        EmailAddress = aSN1ObjectIdentifier4;
        ASN1ObjectIdentifier aSN1ObjectIdentifier5 = PKCSObjectIdentifiers.pkcs_9_at_unstructuredName;
        ASN1ObjectIdentifier aSN1ObjectIdentifier6 = PKCSObjectIdentifiers.pkcs_9_at_unstructuredAddress;
        ASN1ObjectIdentifier aSN1ObjectIdentifier7 = new ASN1ObjectIdentifier("0.9.2342.19200300.100.1.25");
        ASN1ObjectIdentifier aSN1ObjectIdentifier8 = new ASN1ObjectIdentifier("0.9.2342.19200300.100.1.1");
        Hashtable hashtable = new Hashtable();
        DefaultSymbols = hashtable;
        Hashtable hashtable2 = new Hashtable();
        DefaultLookUp = hashtable2;
        hashtable.put(m, "C");
        hashtable.put(m2, "O");
        hashtable.put(m4, "T");
        hashtable.put(m3, "OU");
        hashtable.put(m5, "CN");
        hashtable.put(m8, "L");
        hashtable.put(m9, "ST");
        hashtable.put(m7, "SERIALNUMBER");
        hashtable.put(aSN1ObjectIdentifier4, "E");
        hashtable.put(aSN1ObjectIdentifier7, "DC");
        hashtable.put(aSN1ObjectIdentifier8, "UID");
        hashtable.put(m6, "STREET");
        hashtable.put(m10, "SURNAME");
        hashtable.put(m11, "GIVENNAME");
        hashtable.put(m12, "INITIALS");
        hashtable.put(m13, "GENERATION");
        hashtable.put(m15, "DESCRIPTION");
        hashtable.put(m20, "ROLE");
        hashtable.put(aSN1ObjectIdentifier6, "unstructuredAddress");
        hashtable.put(aSN1ObjectIdentifier5, "unstructuredName");
        hashtable.put(m14, "UniqueIdentifier");
        hashtable.put(m18, "DN");
        hashtable.put(m19, "Pseudonym");
        hashtable.put(m27, "PostalAddress");
        hashtable.put(m26, "NameAtBirth");
        hashtable.put(m24, "CountryOfCitizenship");
        hashtable.put(m25, "CountryOfResidence");
        hashtable.put(m23, "Gender");
        hashtable.put(m22, "PlaceOfBirth");
        hashtable.put(m21, "DateOfBirth");
        hashtable.put(m17, "PostalCode");
        hashtable.put(m16, "BusinessCategory");
        hashtable.put(aSN1ObjectIdentifier, "TelephoneNumber");
        hashtable.put(aSN1ObjectIdentifier2, "Name");
        hashtable.put(aSN1ObjectIdentifier3, "organizationIdentifier");
        hashtable2.put("c", m);
        hashtable2.put("o", m2);
        hashtable2.put("t", m4);
        hashtable2.put("ou", m3);
        hashtable2.put("cn", m5);
        hashtable2.put("l", m8);
        hashtable2.put("st", m9);
        hashtable2.put("sn", m10);
        hashtable2.put("serialnumber", m7);
        hashtable2.put("street", m6);
        hashtable2.put("emailaddress", aSN1ObjectIdentifier4);
        hashtable2.put("dc", aSN1ObjectIdentifier7);
        hashtable2.put("e", aSN1ObjectIdentifier4);
        hashtable2.put("uid", aSN1ObjectIdentifier8);
        hashtable2.put("surname", m10);
        hashtable2.put("givenname", m11);
        hashtable2.put("initials", m12);
        hashtable2.put("generation", m13);
        hashtable2.put("description", m15);
        hashtable2.put("role", m20);
        hashtable2.put("unstructuredaddress", aSN1ObjectIdentifier6);
        hashtable2.put("unstructuredname", aSN1ObjectIdentifier5);
        hashtable2.put("uniqueidentifier", m14);
        hashtable2.put("dn", m18);
        hashtable2.put("pseudonym", m19);
        hashtable2.put("postaladdress", m27);
        hashtable2.put("nameatbirth", m26);
        hashtable2.put("countryofcitizenship", m24);
        hashtable2.put("countryofresidence", m25);
        hashtable2.put("gender", m23);
        hashtable2.put("placeofbirth", m22);
        hashtable2.put("dateofbirth", m21);
        hashtable2.put("postalcode", m17);
        hashtable2.put("businesscategory", m16);
        hashtable2.put("telephonenumber", aSN1ObjectIdentifier);
        hashtable2.put("name", aSN1ObjectIdentifier2);
        hashtable2.put("organizationidentifier", aSN1ObjectIdentifier3);
        INSTANCE = new BCStyle();
    }

    public BCStyle() {
        AbstractX500NameStyle.copyHashTable(DefaultLookUp);
    }

    @Override // com.android.org.bouncycastle.asn1.x500.style.AbstractX500NameStyle
    public final String toString(X500Name x500Name) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        for (RDN rdn : x500Name.getRDNs()) {
            if (z) {
                z = false;
            } else {
                stringBuffer.append(',');
            }
            IETFUtils.appendRDN(stringBuffer, rdn, this.defaultSymbols);
        }
        return stringBuffer.toString();
    }
}
