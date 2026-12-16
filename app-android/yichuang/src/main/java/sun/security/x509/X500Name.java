package sun.security.x509;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.Principal;
import java.security.PrivilegedExceptionAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.security.auth.x500.X500Principal;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;
import sun.security.util.ObjectIdentifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class X500Name implements GeneralNameInterface, Principal {
    private static final Constructor<X500Principal> principalConstructor;
    private static final Field principalField;
    private volatile List<AVA> allAvaList;
    private String canonicalDn;
    private String dn;
    private byte[] encoded;
    private RDN[] names;
    private volatile List<RDN> rdnList;
    private String rfc1779Dn;
    private String rfc2253Dn;
    private X500Principal x500Principal;
    private static final Map<ObjectIdentifier, ObjectIdentifier> internedOIDs = new HashMap();
    private static final int[] commonName_data = {2, 5, 4, 3};
    private static final int[] SURNAME_DATA = {2, 5, 4, 4};
    private static final int[] SERIALNUMBER_DATA = {2, 5, 4, 5};
    private static final int[] countryName_data = {2, 5, 4, 6};
    private static final int[] localityName_data = {2, 5, 4, 7};
    private static final int[] stateName_data = {2, 5, 4, 8};
    private static final int[] streetAddress_data = {2, 5, 4, 9};
    private static final int[] orgName_data = {2, 5, 4, 10};
    private static final int[] orgUnitName_data = {2, 5, 4, 11};
    private static final int[] title_data = {2, 5, 4, 12};
    private static final int[] GIVENNAME_DATA = {2, 5, 4, 42};
    private static final int[] INITIALS_DATA = {2, 5, 4, 43};
    private static final int[] GENERATIONQUALIFIER_DATA = {2, 5, 4, 44};
    private static final int[] DNQUALIFIER_DATA = {2, 5, 4, 46};
    private static final int[] ipAddress_data = {1, 3, 6, 1, 4, 1, 42, 2, 11, 2, 1};
    private static final int[] DOMAIN_COMPONENT_DATA = {0, 9, 2342, 19200300, 100, 1, 25};
    private static final int[] userid_data = {0, 9, 2342, 19200300, 100, 1, 1};
    public static final ObjectIdentifier commonName_oid = intern(ObjectIdentifier.newInternal(commonName_data));
    public static final ObjectIdentifier SERIALNUMBER_OID = intern(ObjectIdentifier.newInternal(SERIALNUMBER_DATA));
    public static final ObjectIdentifier countryName_oid = intern(ObjectIdentifier.newInternal(countryName_data));
    public static final ObjectIdentifier localityName_oid = intern(ObjectIdentifier.newInternal(localityName_data));
    public static final ObjectIdentifier orgName_oid = intern(ObjectIdentifier.newInternal(orgName_data));
    public static final ObjectIdentifier orgUnitName_oid = intern(ObjectIdentifier.newInternal(orgUnitName_data));
    public static final ObjectIdentifier stateName_oid = intern(ObjectIdentifier.newInternal(stateName_data));
    public static final ObjectIdentifier streetAddress_oid = intern(ObjectIdentifier.newInternal(streetAddress_data));
    public static final ObjectIdentifier title_oid = intern(ObjectIdentifier.newInternal(title_data));
    public static final ObjectIdentifier DNQUALIFIER_OID = intern(ObjectIdentifier.newInternal(DNQUALIFIER_DATA));
    public static final ObjectIdentifier SURNAME_OID = intern(ObjectIdentifier.newInternal(SURNAME_DATA));
    public static final ObjectIdentifier GIVENNAME_OID = intern(ObjectIdentifier.newInternal(GIVENNAME_DATA));
    public static final ObjectIdentifier INITIALS_OID = intern(ObjectIdentifier.newInternal(INITIALS_DATA));
    public static final ObjectIdentifier GENERATIONQUALIFIER_OID = intern(ObjectIdentifier.newInternal(GENERATIONQUALIFIER_DATA));
    public static final ObjectIdentifier ipAddress_oid = intern(ObjectIdentifier.newInternal(ipAddress_data));
    public static final ObjectIdentifier DOMAIN_COMPONENT_OID = intern(ObjectIdentifier.newInternal(DOMAIN_COMPONENT_DATA));
    public static final ObjectIdentifier userid_oid = intern(ObjectIdentifier.newInternal(userid_data));

    public X500Name(String dname) throws IOException {
        this(dname, (Map<String, String>) Collections.emptyMap());
    }

    public X500Name(String dname, Map<String, String> keywordMap) throws IOException {
        parseDN(dname, keywordMap);
    }

    public X500Name(String dname, String format) throws IOException {
        if (dname == null) {
            throw new NullPointerException("Name must not be null");
        }
        if (format.equalsIgnoreCase(X500Principal.RFC2253)) {
            parseRFC2253DN(dname);
        } else {
            if (format.equalsIgnoreCase("DEFAULT")) {
                parseDN(dname, Collections.emptyMap());
                return;
            }
            throw new IOException("Unsupported format " + format);
        }
    }

    public X500Name(String commonName, String organizationUnit, String organizationName, String country) throws IOException {
        this.names = new RDN[4];
        this.names[3] = new RDN(1);
        this.names[3].assertion[0] = new AVA(commonName_oid, new DerValue(commonName));
        this.names[2] = new RDN(1);
        this.names[2].assertion[0] = new AVA(orgUnitName_oid, new DerValue(organizationUnit));
        this.names[1] = new RDN(1);
        this.names[1].assertion[0] = new AVA(orgName_oid, new DerValue(organizationName));
        this.names[0] = new RDN(1);
        this.names[0].assertion[0] = new AVA(countryName_oid, new DerValue(country));
    }

    public X500Name(String commonName, String organizationUnit, String organizationName, String localityName, String stateName, String country) throws IOException {
        this.names = new RDN[6];
        this.names[5] = new RDN(1);
        this.names[5].assertion[0] = new AVA(commonName_oid, new DerValue(commonName));
        this.names[4] = new RDN(1);
        this.names[4].assertion[0] = new AVA(orgUnitName_oid, new DerValue(organizationUnit));
        this.names[3] = new RDN(1);
        this.names[3].assertion[0] = new AVA(orgName_oid, new DerValue(organizationName));
        this.names[2] = new RDN(1);
        this.names[2].assertion[0] = new AVA(localityName_oid, new DerValue(localityName));
        this.names[1] = new RDN(1);
        this.names[1].assertion[0] = new AVA(stateName_oid, new DerValue(stateName));
        this.names[0] = new RDN(1);
        this.names[0].assertion[0] = new AVA(countryName_oid, new DerValue(country));
    }

    public X500Name(RDN[] rdnArray) throws IOException {
        if (rdnArray == null) {
            this.names = new RDN[0];
            return;
        }
        this.names = (RDN[]) rdnArray.clone();
        for (int i = 0; i < this.names.length; i++) {
            if (this.names[i] == null) {
                throw new IOException("Cannot create an X500Name");
            }
        }
    }

    public X500Name(DerValue value) throws IOException {
        this(value.toDerInputStream());
    }

    public X500Name(DerInputStream in) throws IOException {
        parseDER(in);
    }

    public X500Name(byte[] name) throws IOException {
        DerInputStream in = new DerInputStream(name);
        parseDER(in);
    }

    public List<RDN> rdns() {
        List<RDN> list = this.rdnList;
        if (list == null) {
            List<RDN> list2 = Collections.unmodifiableList(Arrays.asList(this.names));
            this.rdnList = list2;
            return list2;
        }
        return list;
    }

    public int size() {
        return this.names.length;
    }

    public List<AVA> allAvas() {
        List<AVA> list = this.allAvaList;
        if (list == null) {
            List<AVA> list2 = new ArrayList<>();
            for (int i = 0; i < this.names.length; i++) {
                list2.addAll(this.names[i].avas());
            }
            List<AVA> list3 = Collections.unmodifiableList(list2);
            this.allAvaList = list3;
            return list3;
        }
        return list;
    }

    public int avaSize() {
        return allAvas().size();
    }

    public boolean isEmpty() {
        int n = this.names.length;
        for (int i = 0; i < n; i++) {
            if (this.names[i].assertion.length != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return getRFC2253CanonicalName().hashCode();
    }

    @Override // java.security.Principal
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X500Name)) {
            return false;
        }
        X500Name other = (X500Name) obj;
        if (this.canonicalDn != null && other.canonicalDn != null) {
            return this.canonicalDn.equals(other.canonicalDn);
        }
        int n = this.names.length;
        if (n != other.names.length) {
            return false;
        }
        for (int i = 0; i < n; i++) {
            RDN r1 = this.names[i];
            RDN r2 = other.names[i];
            if (r1.assertion.length != r2.assertion.length) {
                return false;
            }
        }
        String thisCanonical = getRFC2253CanonicalName();
        String otherCanonical = other.getRFC2253CanonicalName();
        return thisCanonical.equals(otherCanonical);
    }

    private String getString(DerValue attribute) throws IOException {
        if (attribute == null) {
            return null;
        }
        String value = attribute.getAsString();
        if (value == null) {
            throw new IOException("not a DER string encoding, " + ((int) attribute.tag));
        }
        return value;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 4;
    }

    public String getCountry() throws IOException {
        DerValue attr = findAttribute(countryName_oid);
        return getString(attr);
    }

    public String getOrganization() throws IOException {
        DerValue attr = findAttribute(orgName_oid);
        return getString(attr);
    }

    public String getOrganizationalUnit() throws IOException {
        DerValue attr = findAttribute(orgUnitName_oid);
        return getString(attr);
    }

    public String getCommonName() throws IOException {
        DerValue attr = findAttribute(commonName_oid);
        return getString(attr);
    }

    public String getLocality() throws IOException {
        DerValue attr = findAttribute(localityName_oid);
        return getString(attr);
    }

    public String getState() throws IOException {
        DerValue attr = findAttribute(stateName_oid);
        return getString(attr);
    }

    public String getDomain() throws IOException {
        DerValue attr = findAttribute(DOMAIN_COMPONENT_OID);
        return getString(attr);
    }

    public String getDNQualifier() throws IOException {
        DerValue attr = findAttribute(DNQUALIFIER_OID);
        return getString(attr);
    }

    public String getSurname() throws IOException {
        DerValue attr = findAttribute(SURNAME_OID);
        return getString(attr);
    }

    public String getGivenName() throws IOException {
        DerValue attr = findAttribute(GIVENNAME_OID);
        return getString(attr);
    }

    public String getInitials() throws IOException {
        DerValue attr = findAttribute(INITIALS_OID);
        return getString(attr);
    }

    public String getGeneration() throws IOException {
        DerValue attr = findAttribute(GENERATIONQUALIFIER_OID);
        return getString(attr);
    }

    public String getIP() throws IOException {
        DerValue attr = findAttribute(ipAddress_oid);
        return getString(attr);
    }

    @Override // java.security.Principal
    public String toString() {
        if (this.dn == null) {
            generateDN();
        }
        return this.dn;
    }

    public String getRFC1779Name() {
        return getRFC1779Name(Collections.emptyMap());
    }

    public String getRFC1779Name(Map<String, String> oidMap) throws IllegalArgumentException {
        if (oidMap.isEmpty()) {
            if (this.rfc1779Dn != null) {
                return this.rfc1779Dn;
            }
            this.rfc1779Dn = generateRFC1779DN(oidMap);
            return this.rfc1779Dn;
        }
        return generateRFC1779DN(oidMap);
    }

    public String getRFC2253Name() {
        return getRFC2253Name(Collections.emptyMap());
    }

    public String getRFC2253Name(Map<String, String> oidMap) {
        if (oidMap.isEmpty()) {
            if (this.rfc2253Dn != null) {
                return this.rfc2253Dn;
            }
            this.rfc2253Dn = generateRFC2253DN(oidMap);
            return this.rfc2253Dn;
        }
        return generateRFC2253DN(oidMap);
    }

    private String generateRFC2253DN(Map<String, String> oidMap) {
        if (this.names.length == 0) {
            return String.EMPTY;
        }
        StringBuilder fullname = new StringBuilder(48);
        for (int i = this.names.length - 1; i >= 0; i--) {
            if (i < this.names.length - 1) {
                fullname.append(',');
            }
            fullname.append(this.names[i].toRFC2253String(oidMap));
        }
        return fullname.toString();
    }

    public String getRFC2253CanonicalName() {
        if (this.canonicalDn != null) {
            return this.canonicalDn;
        }
        if (this.names.length == 0) {
            this.canonicalDn = String.EMPTY;
            return this.canonicalDn;
        }
        StringBuilder fullname = new StringBuilder(48);
        for (int i = this.names.length - 1; i >= 0; i--) {
            if (i < this.names.length - 1) {
                fullname.append(',');
            }
            fullname.append(this.names[i].toRFC2253String(true));
        }
        this.canonicalDn = fullname.toString();
        return this.canonicalDn;
    }

    @Override // java.security.Principal
    public String getName() {
        return toString();
    }

    private DerValue findAttribute(ObjectIdentifier attribute) {
        if (this.names != null) {
            for (int i = 0; i < this.names.length; i++) {
                DerValue value = this.names[i].findAttribute(attribute);
                if (value != null) {
                    return value;
                }
            }
            return null;
        }
        return null;
    }

    public DerValue findMostSpecificAttribute(ObjectIdentifier attribute) {
        if (this.names != null) {
            for (int i = this.names.length - 1; i >= 0; i--) {
                DerValue value = this.names[i].findAttribute(attribute);
                if (value != null) {
                    return value;
                }
            }
            return null;
        }
        return null;
    }

    private void parseDER(DerInputStream in) throws IOException {
        DerValue[] nameseq;
        byte[] derBytes = in.toByteArray();
        try {
            nameseq = in.getSequence(5);
        } catch (IOException e) {
            if (derBytes == null) {
                nameseq = null;
            } else {
                DerValue derVal = new DerValue((byte) 48, derBytes);
                nameseq = new DerInputStream(derVal.toByteArray()).getSequence(5);
            }
        }
        if (nameseq == null) {
            this.names = new RDN[0];
            return;
        }
        this.names = new RDN[nameseq.length];
        for (int i = 0; i < nameseq.length; i++) {
            this.names[i] = new RDN(nameseq[i]);
        }
    }

    @Deprecated
    public void emit(DerOutputStream out) throws IOException {
        encode(out);
    }

    @Override // sun.security.x509.GeneralNameInterface
    public void encode(DerOutputStream out) throws IOException {
        DerOutputStream tmp = new DerOutputStream();
        for (int i = 0; i < this.names.length; i++) {
            this.names[i].encode(tmp);
        }
        out.write((byte) 48, tmp);
    }

    public byte[] getEncodedInternal() throws IOException {
        if (this.encoded == null) {
            DerOutputStream out = new DerOutputStream();
            DerOutputStream tmp = new DerOutputStream();
            for (int i = 0; i < this.names.length; i++) {
                this.names[i].encode(tmp);
            }
            out.write((byte) 48, tmp);
            this.encoded = out.toByteArray();
        }
        return this.encoded;
    }

    public byte[] getEncoded() throws IOException {
        return (byte[]) getEncodedInternal().clone();
    }

    private void parseDN(String input, Map<String, String> keywordMap) throws IOException {
        int rdnEnd;
        if (input == null || input.length() == 0) {
            this.names = new RDN[0];
            return;
        }
        checkNoNewLinesNorTabsAtBeginningOfDN(input);
        List<RDN> dnVector = new ArrayList<>();
        int dnOffset = 0;
        int quoteCount = 0;
        int searchOffset = 0;
        int nextComma = input.indexOf(44);
        int nextSemiColon = input.indexOf(59);
        while (true) {
            if (nextComma >= 0 || nextSemiColon >= 0) {
                if (nextSemiColon < 0) {
                    rdnEnd = nextComma;
                } else if (nextComma < 0) {
                    rdnEnd = nextSemiColon;
                } else {
                    rdnEnd = Math.min(nextComma, nextSemiColon);
                }
                quoteCount += countQuotes(input, searchOffset, rdnEnd);
                if (rdnEnd >= 0 && quoteCount != 1 && !escaped(rdnEnd, searchOffset, input)) {
                    String rdnString = input.substring(dnOffset, rdnEnd);
                    RDN rdn = new RDN(rdnString, keywordMap);
                    dnVector.add(rdn);
                    dnOffset = rdnEnd + 1;
                    quoteCount = 0;
                }
                searchOffset = rdnEnd + 1;
                nextComma = input.indexOf(44, searchOffset);
                nextSemiColon = input.indexOf(59, searchOffset);
            } else {
                String rdnString2 = input.substring(dnOffset);
                RDN rdn2 = new RDN(rdnString2, keywordMap);
                dnVector.add(rdn2);
                Collections.reverse(dnVector);
                this.names = (RDN[]) dnVector.toArray(new RDN[dnVector.size()]);
                return;
            }
        }
    }

    private void checkNoNewLinesNorTabsAtBeginningOfDN(String input) {
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c != ' ') {
                if (c == '\t' || c == '\n') {
                    throw new IllegalArgumentException("DN cannot start with newline nor tab");
                }
                return;
            }
        }
    }

    private void parseRFC2253DN(String dnString) throws IOException {
        if (dnString.length() == 0) {
            this.names = new RDN[0];
            return;
        }
        List<RDN> dnVector = new ArrayList<>();
        int dnOffset = 0;
        int searchOffset = 0;
        int rdnEnd = dnString.indexOf(44);
        while (rdnEnd >= 0) {
            if (rdnEnd > 0 && !escaped(rdnEnd, searchOffset, dnString)) {
                String rdnString = dnString.substring(dnOffset, rdnEnd);
                RDN rdn = new RDN(rdnString, X500Principal.RFC2253);
                dnVector.add(rdn);
                dnOffset = rdnEnd + 1;
            }
            searchOffset = rdnEnd + 1;
            rdnEnd = dnString.indexOf(44, searchOffset);
        }
        String rdnString2 = dnString.substring(dnOffset);
        RDN rdn2 = new RDN(rdnString2, X500Principal.RFC2253);
        dnVector.add(rdn2);
        Collections.reverse(dnVector);
        this.names = (RDN[]) dnVector.toArray(new RDN[dnVector.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int countQuotes(String string, int from, int to) {
        int count = 0;
        int escape = 0;
        for (int i = from; i < to; i++) {
            if (string.charAt(i) == '\"' && escape % 2 == 0) {
                count++;
            }
            escape = string.charAt(i) == '\\' ? escape + 1 : 0;
        }
        return count;
    }

    private static boolean escaped(int rdnEnd, int searchOffset, String dnString) {
        if (rdnEnd == 1 && dnString.charAt(rdnEnd - 1) == '\\') {
            return true;
        }
        if (rdnEnd > 1 && dnString.charAt(rdnEnd - 1) == '\\' && dnString.charAt(rdnEnd - 2) != '\\') {
            return true;
        }
        if (rdnEnd <= 1 || dnString.charAt(rdnEnd - 1) != '\\' || dnString.charAt(rdnEnd - 2) != '\\') {
            return false;
        }
        int count = 0;
        for (int rdnEnd2 = rdnEnd - 1; rdnEnd2 >= searchOffset; rdnEnd2--) {
            if (dnString.charAt(rdnEnd2) == '\\') {
                count++;
            }
        }
        return count % 2 != 0;
    }

    private void generateDN() {
        if (this.names.length == 1) {
            this.dn = this.names[0].toString();
            return;
        }
        StringBuilder sb = new StringBuilder(48);
        if (this.names != null) {
            for (int i = this.names.length - 1; i >= 0; i--) {
                if (i != this.names.length - 1) {
                    sb.append(", ");
                }
                sb.append(this.names[i].toString());
            }
        }
        this.dn = sb.toString();
    }

    private String generateRFC1779DN(Map<String, String> oidMap) {
        if (this.names.length == 1) {
            return this.names[0].toRFC1779String(oidMap);
        }
        StringBuilder sb = new StringBuilder(48);
        if (this.names != null) {
            for (int i = this.names.length - 1; i >= 0; i--) {
                if (i != this.names.length - 1) {
                    sb.append(", ");
                }
                sb.append(this.names[i].toRFC1779String(oidMap));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ObjectIdentifier intern(ObjectIdentifier oid) {
        ObjectIdentifier interned = internedOIDs.putIfAbsent(oid, oid);
        return interned == null ? oid : interned;
    }

    static {
        PrivilegedExceptionAction<Object[]> pa = new PrivilegedExceptionAction<Object[]>() { // from class: sun.security.x509.X500Name.1
            @Override // java.security.PrivilegedExceptionAction
            public Object[] run() throws Exception {
                Class<?>[] args = {X500Name.class};
                Constructor<X500Principal> cons = X500Principal.class.getDeclaredConstructor(args);
                cons.setAccessible(true);
                Field field = X500Principal.class.getDeclaredField("thisX500Name");
                field.setAccessible(true);
                return new Object[]{cons, field};
            }
        };
        try {
            Object[] result = (Object[]) AccessController.doPrivileged(pa);
            Constructor<X500Principal> constr = (Constructor) result[0];
            principalConstructor = constr;
            principalField = (Field) result[1];
        } catch (Exception e) {
            throw new InternalError("Could not obtain X500Principal access", e);
        }
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int constrains(GeneralNameInterface inputName) throws UnsupportedOperationException {
        if (inputName == null) {
            return -1;
        }
        int constraintType = inputName.getType();
        if (constraintType != 4) {
            return -1;
        }
        X500Name inputX500 = (X500Name) inputName;
        if (inputX500.equals(this)) {
            return 0;
        }
        if (inputX500.names.length == 0) {
            return 2;
        }
        if (this.names.length != 0 && !inputX500.isWithinSubtree(this)) {
            if (isWithinSubtree(inputX500)) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    private boolean isWithinSubtree(X500Name other) {
        if (this == other) {
            return true;
        }
        if (other == null) {
            return false;
        }
        if (other.names.length == 0) {
            return true;
        }
        if (this.names.length == 0 || this.names.length < other.names.length) {
            return false;
        }
        for (int i = 0; i < other.names.length; i++) {
            if (!this.names[i].equals(other.names[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() throws UnsupportedOperationException {
        return this.names.length;
    }

    public X500Name commonAncestor(X500Name other) {
        if (other == null) {
            return null;
        }
        int otherLen = other.names.length;
        int thisLen = this.names.length;
        if (thisLen == 0 || otherLen == 0) {
            return null;
        }
        int minLen = thisLen < otherLen ? thisLen : otherLen;
        int i = 0;
        while (true) {
            if (i >= minLen) {
                break;
            }
            if (this.names[i].equals(other.names[i])) {
                i++;
            } else if (i == 0) {
                return null;
            }
        }
        RDN[] ancestor = new RDN[i];
        for (int j = 0; j < i; j++) {
            ancestor[j] = this.names[j];
        }
        try {
            X500Name commonAncestor = new X500Name(ancestor);
            return commonAncestor;
        } catch (IOException e) {
            return null;
        }
    }

    public X500Principal asX500Principal() {
        if (this.x500Principal == null) {
            try {
                Object[] args = {this};
                this.x500Principal = principalConstructor.newInstance(args);
            } catch (Exception e) {
                throw new RuntimeException("Unexpected exception", e);
            }
        }
        return this.x500Principal;
    }

    public static X500Name asX500Name(X500Principal p) {
        try {
            X500Name name = (X500Name) principalField.get(p);
            name.x500Principal = p;
            return name;
        } catch (Exception e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
}
