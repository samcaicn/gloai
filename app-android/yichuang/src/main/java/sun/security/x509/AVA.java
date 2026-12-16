package sun.security.x509;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.security.AccessController;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import sun.security.action.GetBooleanAction;
import sun.security.jca.Providers;
import sun.security.pkcs.PKCS9Attribute;
import sun.security.util.Debug;
import sun.security.util.DerEncoder;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;
import sun.security.util.ObjectIdentifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AVA implements DerEncoder {
    static final int DEFAULT = 1;
    static final int RFC1779 = 2;
    static final int RFC2253 = 3;
    private static final String escapedDefault = ",+<>;\"";
    private static final String hexDigits = "0123456789ABCDEF";
    private static final String specialChars1779 = ",=\n+<>#;\\\"";
    private static final String specialChars2253 = ",=+<>#;\\\"";
    private static final String specialCharsDefault = ",=\n+<>#;\\\" ";
    final ObjectIdentifier oid;
    final DerValue value;
    private static final Debug debug = Debug.getInstance(X509CertImpl.NAME, "\t[AVA]");
    private static final boolean PRESERVE_OLD_DC_ENCODING = ((Boolean) AccessController.doPrivileged(new GetBooleanAction("com.sun.security.preserveOldDCEncoding"))).booleanValue();

    public AVA(ObjectIdentifier type, DerValue val) {
        if (type == null || val == null) {
            throw new NullPointerException();
        }
        this.oid = type;
        this.value = val;
    }

    AVA(Reader in) throws IOException {
        this(in, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AVA(Reader in, Map<String, String> keywordMap) throws IOException {
        this(in, 1, keywordMap);
    }

    AVA(Reader in, int format) throws IOException {
        this(in, format, Collections.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AVA(Reader in, int format, Map<String, String> keywordMap) throws IOException {
        int c;
        StringBuilder temp = new StringBuilder();
        while (true) {
            int c2 = readChar(in, "Incorrect AVA format");
            if (c2 == 61) {
                break;
            } else {
                temp.append((char) c2);
            }
        }
        this.oid = AVAKeyword.getOID(temp.toString(), format, keywordMap);
        temp.setLength(0);
        if (format != 3) {
            while (true) {
                c = in.read();
                if (c != 32 && c != 10) {
                    break;
                }
            }
        } else {
            c = in.read();
            if (c == 32) {
                throw new IOException("Incorrect AVA RFC2253 format - leading space must be escaped");
            }
        }
        if (c == -1) {
            this.value = new DerValue(String.EMPTY);
            return;
        }
        if (c == 35) {
            this.value = parseHexString(in, format);
        } else if (c == 34 && format != 3) {
            this.value = parseQuotedString(in, temp);
        } else {
            this.value = parseString(in, c, format, temp);
        }
    }

    public ObjectIdentifier getObjectIdentifier() {
        return this.oid;
    }

    public DerValue getDerValue() {
        return this.value;
    }

    public String getValueString() {
        try {
            String s = this.value.getAsString();
            if (s == null) {
                throw new RuntimeException("AVA string is null");
            }
            return s;
        } catch (IOException e) {
            throw new RuntimeException("AVA error: " + ((Object) e), e);
        }
    }

    private static DerValue parseHexString(Reader in, int format) throws IOException {
        int c;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte b = 0;
        int cNdx = 0;
        while (true) {
            c = in.read();
            if (isTerminator(c, format)) {
                break;
            }
            if (c == 32 || c == 10) {
                break;
            }
            int cVal = hexDigits.indexOf(Character.toUpperCase((char) c));
            if (cVal == -1) {
                throw new IOException("AVA parse, invalid hex digit: " + ((char) c));
            }
            if (cNdx % 2 == 1) {
                b = (byte) ((b * 16) + ((byte) cVal));
                baos.write(b);
            } else {
                b = (byte) cVal;
            }
            cNdx++;
        }
        do {
            if (c != 32 && c != 10) {
                throw new IOException("AVA parse, invalid hex digit: " + ((char) c));
            }
            c = in.read();
        } while (!isTerminator(c, format));
        if (cNdx == 0) {
            throw new IOException("AVA parse, zero hex digits");
        }
        if (cNdx % 2 == 1) {
            throw new IOException("AVA parse, odd number of hex digits");
        }
        return new DerValue(baos.toByteArray());
    }

    private DerValue parseQuotedString(Reader in, StringBuilder temp) throws IOException {
        int c;
        int c2 = readChar(in, "Quoted string did not end in quote");
        List<Byte> embeddedHex = new ArrayList<>();
        boolean isPrintableString = true;
        while (c2 != 34) {
            if (c2 == 92) {
                c2 = readChar(in, "Quoted string did not end in quote");
                Byte hexByte = getEmbeddedHexPair(c2, in);
                if (hexByte != null) {
                    isPrintableString = PRESERVE_OLD_DC_ENCODING;
                    embeddedHex.add(hexByte);
                    c2 = in.read();
                } else if (specialChars1779.indexOf((char) c2) < 0) {
                    throw new IOException("Invalid escaped character in AVA: " + ((char) c2));
                }
            }
            if (embeddedHex.size() > 0) {
                String hexString = getEmbeddedHexString(embeddedHex);
                temp.append(hexString);
                embeddedHex.clear();
            }
            isPrintableString &= DerValue.isPrintableStringChar((char) c2);
            temp.append((char) c2);
            c2 = readChar(in, "Quoted string did not end in quote");
        }
        if (embeddedHex.size() > 0) {
            String hexString2 = getEmbeddedHexString(embeddedHex);
            temp.append(hexString2);
            embeddedHex.clear();
        }
        while (true) {
            c = in.read();
            if (c != 10 && c != 32) {
                break;
            }
        }
        if (c != -1) {
            throw new IOException("AVA had characters other than whitespace after terminating quote");
        }
        if (this.oid.equals((Object) PKCS9Attribute.EMAIL_ADDRESS_OID) || (this.oid.equals((Object) X500Name.DOMAIN_COMPONENT_OID) && !PRESERVE_OLD_DC_ENCODING)) {
            return new DerValue((byte) 22, temp.toString());
        }
        if (isPrintableString) {
            return new DerValue(temp.toString());
        }
        return new DerValue((byte) 12, temp.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x017e A[LOOP:0: B:2:0x0017->B:9:0x017e, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private sun.security.util.DerValue parseString(java.io.Reader r17, int r18, int r19, java.lang.StringBuilder r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.x509.AVA.parseString(java.io.Reader, int, int, java.lang.StringBuilder):sun.security.util.DerValue");
    }

    private static Byte getEmbeddedHexPair(int c1, Reader in) throws IOException {
        if (hexDigits.indexOf(Character.toUpperCase((char) c1)) >= 0) {
            int c2 = readChar(in, "unexpected EOF - escaped hex value must include two valid digits");
            if (hexDigits.indexOf(Character.toUpperCase((char) c2)) >= 0) {
                int hi = Character.digit((char) c1, 16);
                int lo = Character.digit((char) c2, 16);
                return new Byte((byte) ((hi << 4) + lo));
            }
            throw new IOException("escaped hex value must include two valid digits");
        }
        return null;
    }

    private static String getEmbeddedHexString(List<Byte> hexList) throws IOException {
        int n = hexList.size();
        byte[] hexBytes = new byte[n];
        for (int i = 0; i < n; i++) {
            hexBytes[i] = hexList.get(i).byteValue();
        }
        return new String(hexBytes, "UTF8");
    }

    private static boolean isTerminator(int ch, int format) {
        switch (ch) {
            case -1:
            case 43:
            case 44:
                return true;
            case 59:
                if (format != 3) {
                    return true;
                }
                return PRESERVE_OLD_DC_ENCODING;
            default:
                return PRESERVE_OLD_DC_ENCODING;
        }
    }

    private static int readChar(Reader in, String errMsg) throws IOException {
        int c = in.read();
        if (c == -1) {
            throw new IOException(errMsg);
        }
        return c;
    }

    private static boolean trailingSpace(Reader in) throws IOException {
        boolean trailing;
        if (!in.markSupported()) {
            return true;
        }
        in.mark(9999);
        while (true) {
            int nextChar = in.read();
            if (nextChar == -1) {
                trailing = true;
                break;
            }
            if (nextChar != 32) {
                if (nextChar == 92) {
                    int followingChar = in.read();
                    if (followingChar != 32) {
                        trailing = PRESERVE_OLD_DC_ENCODING;
                        break;
                    }
                } else {
                    trailing = PRESERVE_OLD_DC_ENCODING;
                    break;
                }
            }
        }
        in.reset();
        return trailing;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AVA(DerValue derval) throws IOException {
        if (derval.tag != 48) {
            throw new IOException("AVA not a sequence");
        }
        this.oid = X500Name.intern(derval.data.getOID());
        this.value = derval.data.getDerValue();
        if (derval.data.available() != 0) {
            throw new IOException("AVA, extra bytes = " + derval.data.available());
        }
    }

    AVA(DerInputStream in) throws IOException {
        this(in.getDerValue());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVA)) {
            return PRESERVE_OLD_DC_ENCODING;
        }
        AVA other = (AVA) obj;
        return toRFC2253CanonicalString().equals(other.toRFC2253CanonicalString());
    }

    public int hashCode() {
        return toRFC2253CanonicalString().hashCode();
    }

    public void encode(DerOutputStream out) throws IOException {
        derEncode(out);
    }

    @Override // sun.security.util.DerEncoder
    public void derEncode(OutputStream out) throws IOException {
        DerOutputStream tmp = new DerOutputStream();
        DerOutputStream tmp2 = new DerOutputStream();
        tmp.putOID(this.oid);
        this.value.encode(tmp);
        tmp2.write((byte) 48, tmp);
        out.write(tmp2.toByteArray());
    }

    private String toKeyword(int format, Map<String, String> oidMap) {
        return AVAKeyword.getKeyword(this.oid, format, oidMap);
    }

    public String toString() {
        return toKeywordValueString(toKeyword(1, Collections.emptyMap()));
    }

    public String toRFC1779String() {
        return toRFC1779String(Collections.emptyMap());
    }

    public String toRFC1779String(Map<String, String> oidMap) {
        return toKeywordValueString(toKeyword(2, oidMap));
    }

    public String toRFC2253String() {
        return toRFC2253String(Collections.emptyMap());
    }

    public String toRFC2253String(Map<String, String> oidMap) {
        StringBuilder typeAndValue = new StringBuilder(100);
        typeAndValue.append(toKeyword(3, oidMap));
        typeAndValue.append('=');
        if ((typeAndValue.charAt(0) >= '0' && typeAndValue.charAt(0) <= '9') || !isDerString(this.value, PRESERVE_OLD_DC_ENCODING)) {
            try {
                byte[] data = this.value.toByteArray();
                typeAndValue.append('#');
                for (byte b : data) {
                    typeAndValue.append(Character.forDigit((b >>> 4) & 15, 16));
                    typeAndValue.append(Character.forDigit(b & 15, 16));
                }
            } catch (IOException e) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        } else {
            try {
                String valStr = new String(this.value.getDataBytes(), "UTF8");
                StringBuilder sbuffer = new StringBuilder();
                for (int i = 0; i < valStr.length(); i++) {
                    char c = valStr.charAt(i);
                    if (DerValue.isPrintableStringChar(c) || ",=+<>#;\"\\".indexOf(c) >= 0) {
                        if (",=+<>#;\"\\".indexOf(c) >= 0) {
                            sbuffer.append('\\');
                        }
                        sbuffer.append(c);
                    } else if (c == 0) {
                        sbuffer.append("\\00");
                    } else if (debug != null && Debug.isOn("ava")) {
                        try {
                            byte[] valueBytes = Character.toString(c).getBytes("UTF8");
                            for (int j = 0; j < valueBytes.length; j++) {
                                sbuffer.append('\\');
                                char hexChar = Character.forDigit((valueBytes[j] >>> 4) & 15, 16);
                                sbuffer.append(Character.toUpperCase(hexChar));
                                char hexChar2 = Character.forDigit(valueBytes[j] & 15, 16);
                                sbuffer.append(Character.toUpperCase(hexChar2));
                            }
                        } catch (IOException e2) {
                            throw new IllegalArgumentException("DER Value conversion");
                        }
                    } else {
                        sbuffer.append(c);
                    }
                }
                char[] chars = sbuffer.toString().toCharArray();
                StringBuilder sbuffer2 = new StringBuilder();
                int lead = 0;
                while (lead < chars.length && (chars[lead] == ' ' || chars[lead] == '\r')) {
                    lead++;
                }
                int trail = chars.length - 1;
                while (trail >= 0 && (chars[trail] == ' ' || chars[trail] == '\r')) {
                    trail--;
                }
                for (int i2 = 0; i2 < chars.length; i2++) {
                    char c2 = chars[i2];
                    if (i2 < lead || i2 > trail) {
                        sbuffer2.append('\\');
                    }
                    sbuffer2.append(c2);
                }
                typeAndValue.append(sbuffer2.toString());
            } catch (IOException e3) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        }
        return typeAndValue.toString();
    }

    public String toRFC2253CanonicalString() {
        StringBuilder typeAndValue = new StringBuilder(40);
        typeAndValue.append(toKeyword(3, Collections.emptyMap()));
        typeAndValue.append('=');
        if ((typeAndValue.charAt(0) >= '0' && typeAndValue.charAt(0) <= '9') || (!isDerString(this.value, true) && this.value.tag != 20)) {
            try {
                byte[] data = this.value.toByteArray();
                typeAndValue.append('#');
                for (byte b : data) {
                    typeAndValue.append(Character.forDigit((b >>> 4) & 15, 16));
                    typeAndValue.append(Character.forDigit(b & 15, 16));
                }
            } catch (IOException e) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        } else {
            try {
                String valStr = new String(this.value.getDataBytes(), "UTF8");
                StringBuilder sbuffer = new StringBuilder();
                boolean previousWhite = PRESERVE_OLD_DC_ENCODING;
                for (int i = 0; i < valStr.length(); i++) {
                    char c = valStr.charAt(i);
                    if (DerValue.isPrintableStringChar(c) || ",+<>;\"\\".indexOf(c) >= 0 || (i == 0 && c == '#')) {
                        if ((i == 0 && c == '#') || ",+<>;\"\\".indexOf(c) >= 0) {
                            sbuffer.append('\\');
                        }
                        if (!Character.isWhitespace(c)) {
                            previousWhite = PRESERVE_OLD_DC_ENCODING;
                            sbuffer.append(c);
                        } else if (!previousWhite) {
                            previousWhite = true;
                            sbuffer.append(c);
                        }
                    } else if (debug != null && Debug.isOn("ava")) {
                        previousWhite = PRESERVE_OLD_DC_ENCODING;
                        try {
                            byte[] valueBytes = Character.toString(c).getBytes("UTF8");
                            for (int j = 0; j < valueBytes.length; j++) {
                                sbuffer.append('\\');
                                sbuffer.append(Character.forDigit((valueBytes[j] >>> 4) & 15, 16));
                                sbuffer.append(Character.forDigit(valueBytes[j] & 15, 16));
                            }
                        } catch (IOException e2) {
                            throw new IllegalArgumentException("DER Value conversion");
                        }
                    } else {
                        previousWhite = PRESERVE_OLD_DC_ENCODING;
                        sbuffer.append(c);
                    }
                }
                typeAndValue.append(sbuffer.toString().trim());
            } catch (IOException e3) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        }
        String canon = typeAndValue.toString();
        return Normalizer.normalize(canon.toUpperCase(Locale.US).toLowerCase(Locale.US), Normalizer.Form.NFKD);
    }

    private static boolean isDerString(DerValue value, boolean canonical) {
        if (canonical) {
            switch (value.tag) {
                case 12:
                case 19:
                    return true;
                default:
                    return PRESERVE_OLD_DC_ENCODING;
            }
        }
        switch (value.tag) {
            case 12:
            case 19:
            case 20:
            case 22:
            case Providers.DEFAULT_MAXIMUM_ALLOWABLE_TARGET_API_LEVEL_FOR_BC_DEPRECATION /* 27 */:
            case 30:
                return true;
            default:
                return PRESERVE_OLD_DC_ENCODING;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasRFC2253Keyword() {
        return AVAKeyword.hasKeyword(this.oid, 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fb, code lost:
    
        if (r14 != 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fd, code lost:
    
        if (r12 == ' ') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0101, code lost:
    
        if (r12 == '\n') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0107, code lost:
    
        if (",+=\n<>#;\\\"".indexOf(r12) < 0) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String toKeywordValueString(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.x509.AVA.toKeywordValueString(java.lang.String):java.lang.String");
    }
}
