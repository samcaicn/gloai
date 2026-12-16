package gov.nist.javax.sip.address;

import java.io.UnsupportedEncodingException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class RFC2396UrlDecoder {
    public static String decode(String str) {
        StringBuffer stringBuffer = new StringBuffer(str.length());
        byte[] bArr = new byte[str.length() / 3];
        int i2 = 0;
        int length = str.length();
        int i3 = 0;
        while (i2 < length) {
            if (str.charAt(i2) == '%') {
                while (i2 < length && str.charAt(i2) == '%') {
                    if (i2 + 2 >= length) {
                        throw new IllegalArgumentException("% character should be followed by 2 hexadecimal characters.");
                    }
                    try {
                        bArr[i3] = (byte) Integer.parseInt(str.substring(i2 + 1, i2 + 3), 16);
                        i3++;
                        i2 += 3;
                    } catch (NumberFormatException e2) {
                        throw new IllegalArgumentException("Illegal hex characters in pattern %" + str.substring(i2 + 1, i2 + 3));
                    }
                }
                try {
                    stringBuffer.append(new String(bArr, 0, i3, "UTF-8"));
                    i3 = 0;
                } catch (UnsupportedEncodingException e3) {
                    throw new RuntimeException("Problem in decodePath: UTF-8 encoding not supported.");
                }
            } else {
                stringBuffer.append(str.charAt(i2));
                i2++;
            }
        }
        return stringBuffer.toString();
    }
}
