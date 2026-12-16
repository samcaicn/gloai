package org.apache.xml.serializer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;
import java.util.Properties;
import java.util.StringTokenizer;
import org.apache.xml.serializer.utils.WrappedRuntimeException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class Encodings {
    static final String DEFAULT_MIME_ENCODING = "UTF-8";
    private static final String ENCODINGS_FILE = SerializerBase.PKG_PATH + "/Encodings.properties";
    private static final Hashtable _encodingTableKeyJava = new Hashtable();
    private static final Hashtable _encodingTableKeyMime = new Hashtable();
    private static final EncodingInfo[] _encodings = loadEncodingInfo();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Writer getWriter(OutputStream output, String encoding) throws UnsupportedEncodingException {
        for (int i = 0; i < _encodings.length; i++) {
            if (_encodings[i].name.equalsIgnoreCase(encoding)) {
                try {
                    String javaName = _encodings[i].javaName;
                    OutputStreamWriter osw = new OutputStreamWriter(output, javaName);
                    return osw;
                } catch (UnsupportedEncodingException e) {
                } catch (IllegalArgumentException e2) {
                }
            }
        }
        try {
            return new OutputStreamWriter(output, encoding);
        } catch (IllegalArgumentException e3) {
            throw new UnsupportedEncodingException(encoding);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static EncodingInfo getEncodingInfo(String encoding) {
        String normalizedEncoding = toUpperCaseFast(encoding);
        EncodingInfo ei = (EncodingInfo) _encodingTableKeyJava.get(normalizedEncoding);
        if (ei == null) {
            ei = (EncodingInfo) _encodingTableKeyMime.get(normalizedEncoding);
        }
        if (ei == null) {
            return new EncodingInfo(null, null, (char) 0);
        }
        return ei;
    }

    public static boolean isRecognizedEncoding(String encoding) {
        String normalizedEncoding = encoding.toUpperCase();
        EncodingInfo ei = (EncodingInfo) _encodingTableKeyJava.get(normalizedEncoding);
        if (ei == null) {
            ei = (EncodingInfo) _encodingTableKeyMime.get(normalizedEncoding);
        }
        if (ei != null) {
            return true;
        }
        return false;
    }

    private static String toUpperCaseFast(String s) {
        boolean different = false;
        int mx = s.length();
        char[] chars = new char[mx];
        for (int i = 0; i < mx; i++) {
            char ch = s.charAt(i);
            if ('a' <= ch && ch <= 'z') {
                ch = (char) (ch - ' ');
                different = true;
            }
            chars[i] = ch;
        }
        if (different) {
            String upper = String.valueOf(chars);
            return upper;
        }
        return s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getMimeEncoding(java.lang.String r3) {
        /*
            java.lang.String r0 = "UTF8"
            if (r3 != 0) goto L40
            java.lang.String r1 = "file.encoding"
            java.lang.String r1 = java.lang.System.getProperty(r1, r0)     // Catch: java.lang.SecurityException -> L3c
            r3 = r1
            java.lang.String r1 = "UTF-8"
            if (r3 == 0) goto L3a
            java.lang.String r2 = "Cp1252"
            boolean r2 = r3.equalsIgnoreCase(r2)     // Catch: java.lang.SecurityException -> L3c
            if (r2 != 0) goto L33
            java.lang.String r2 = "ISO8859_1"
            boolean r2 = r3.equalsIgnoreCase(r2)     // Catch: java.lang.SecurityException -> L3c
            if (r2 != 0) goto L33
            java.lang.String r2 = "8859_1"
            boolean r2 = r3.equalsIgnoreCase(r2)     // Catch: java.lang.SecurityException -> L3c
            if (r2 != 0) goto L33
            boolean r0 = r3.equalsIgnoreCase(r0)     // Catch: java.lang.SecurityException -> L3c
            if (r0 == 0) goto L2e
            goto L33
        L2e:
            java.lang.String r0 = convertJava2MimeEncoding(r3)     // Catch: java.lang.SecurityException -> L3c
            goto L34
        L33:
            r0 = r1
        L34:
            if (r0 == 0) goto L38
            r1 = r0
        L38:
            r3 = r1
            goto L3f
        L3a:
            r3 = r1
            goto L3f
        L3c:
            r0 = move-exception
            java.lang.String r3 = "UTF-8"
        L3f:
            goto L44
        L40:
            java.lang.String r3 = convertJava2MimeEncoding(r3)
        L44:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.serializer.Encodings.getMimeEncoding(java.lang.String):java.lang.String");
    }

    private static String convertJava2MimeEncoding(String encoding) {
        EncodingInfo enc = (EncodingInfo) _encodingTableKeyJava.get(toUpperCaseFast(encoding));
        if (enc != null) {
            return enc.name;
        }
        return encoding;
    }

    public static String convertMime2JavaEncoding(String encoding) {
        for (int i = 0; i < _encodings.length; i++) {
            if (_encodings[i].name.equalsIgnoreCase(encoding)) {
                return _encodings[i].javaName;
            }
        }
        return encoding;
    }

    private static EncodingInfo[] loadEncodingInfo() {
        char highChar;
        try {
            SecuritySupport ss = SecuritySupport.getInstance();
            InputStream is = ss.getResourceAsStream(ObjectFactory.findClassLoader(), ENCODINGS_FILE);
            Properties props = new Properties();
            if (is != null) {
                props.load(is);
                is.close();
            }
            int totalEntries = props.size();
            List encodingInfo_list = new ArrayList();
            Enumeration keys = props.keys();
            int i = 0;
            while (i < totalEntries) {
                String javaName = (String) keys.nextElement();
                String val = props.getProperty(javaName);
                int len = lengthOfMimeNames(val);
                if (len != 0) {
                    try {
                        String highVal = val.substring(len).trim();
                        highChar = (char) Integer.decode(highVal).intValue();
                    } catch (NumberFormatException e) {
                        highChar = 0;
                    }
                    String mimeNames = val.substring(0, len);
                    StringTokenizer st = new StringTokenizer(mimeNames, ",");
                    boolean first = true;
                    while (st.hasMoreTokens()) {
                        String mimeName = st.nextToken();
                        EncodingInfo ei = new EncodingInfo(mimeName, javaName, highChar);
                        encodingInfo_list.add(ei);
                        String mimeNames2 = mimeNames;
                        SecuritySupport ss2 = ss;
                        _encodingTableKeyMime.put(mimeName.toUpperCase(), ei);
                        if (first) {
                            _encodingTableKeyJava.put(javaName.toUpperCase(), ei);
                        }
                        first = false;
                        mimeNames = mimeNames2;
                        ss = ss2;
                    }
                }
                i++;
                ss = ss;
            }
            EncodingInfo[] ret_ei = new EncodingInfo[encodingInfo_list.size()];
            encodingInfo_list.toArray(ret_ei);
            return ret_ei;
        } catch (MalformedURLException mue) {
            throw new WrappedRuntimeException(mue);
        } catch (IOException ioe) {
            throw new WrappedRuntimeException(ioe);
        }
    }

    private static int lengthOfMimeNames(String val) {
        int len = val.indexOf(32);
        if (len < 0) {
            return val.length();
        }
        return len;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isHighUTF16Surrogate(char ch) {
        return 55296 <= ch && ch <= 56319;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isLowUTF16Surrogate(char ch) {
        return 56320 <= ch && ch <= 57343;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int toCodePoint(char highSurrogate, char lowSurrogate) {
        int codePoint = ((highSurrogate - 55296) << 10) + (lowSurrogate - 56320) + 65536;
        return codePoint;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int toCodePoint(char ch) {
        return ch;
    }

    public static char getHighChar(String encoding) {
        String normalizedEncoding = toUpperCaseFast(encoding);
        EncodingInfo ei = (EncodingInfo) _encodingTableKeyJava.get(normalizedEncoding);
        if (ei == null) {
            ei = (EncodingInfo) _encodingTableKeyMime.get(normalizedEncoding);
        }
        if (ei != null) {
            char highCodePoint = ei.getHighChar();
            return highCodePoint;
        }
        return (char) 0;
    }
}
