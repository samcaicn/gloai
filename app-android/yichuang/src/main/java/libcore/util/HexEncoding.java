package libcore.util;

import android.annotation.SystemApi;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class HexEncoding {
    private static final char[] LOWER_CASE_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final char[] UPPER_CASE_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private HexEncoding() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static String encodeToString(byte b, boolean upperCase) {
        char[] digits = upperCase ? UPPER_CASE_DIGITS : LOWER_CASE_DIGITS;
        char[] buf = {digits[(b >> 4) & 15], digits[b & 15]};
        return new String(buf, 0, 2);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static char[] encode(byte[] data) {
        return encode(data, 0, data.length, true);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static char[] encode(byte[] data, boolean upperCase) {
        return encode(data, 0, data.length, upperCase);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static char[] encode(byte[] data, int offset, int len) {
        return encode(data, offset, len, true);
    }

    private static char[] encode(byte[] data, int offset, int len, boolean upperCase) {
        char[] digits = upperCase ? UPPER_CASE_DIGITS : LOWER_CASE_DIGITS;
        char[] result = new char[len * 2];
        for (int i = 0; i < len; i++) {
            byte b = data[offset + i];
            int resultIndex = i * 2;
            result[resultIndex] = digits[(b >> 4) & 15];
            result[resultIndex + 1] = digits[b & 15];
        }
        return result;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static String encodeToString(byte[] data) {
        return encodeToString(data, true);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static String encodeToString(byte[] data, boolean upperCase) {
        return new String(encode(data, upperCase));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static byte[] decode(String encoded) throws IllegalArgumentException {
        return decode(encoded.toCharArray());
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static byte[] decode(String encoded, boolean allowSingleChar) throws IllegalArgumentException {
        return decode(encoded.toCharArray(), allowSingleChar);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static byte[] decode(char[] encoded) throws IllegalArgumentException {
        return decode(encoded, false);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static byte[] decode(char[] encoded, boolean allowSingleChar) throws IllegalArgumentException {
        int encodedLength = encoded.length;
        int resultLengthBytes = (encodedLength + 1) / 2;
        byte[] result = new byte[resultLengthBytes];
        int resultOffset = 0;
        int i = 0;
        if (allowSingleChar) {
            if (encodedLength % 2 != 0) {
                result[0] = (byte) toDigit(encoded, 0);
                i = 0 + 1;
                resultOffset = 0 + 1;
            }
        } else if (encodedLength % 2 != 0) {
            throw new IllegalArgumentException("Invalid input length: " + encodedLength);
        }
        while (i < encodedLength) {
            result[resultOffset] = (byte) ((toDigit(encoded, i) << 4) | toDigit(encoded, i + 1));
            i += 2;
            resultOffset++;
        }
        return result;
    }

    private static int toDigit(char[] str, int offset) throws IllegalArgumentException {
        char c = str[offset];
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('a' <= c && c <= 'f') {
            return (c - 'a') + 10;
        }
        if ('A' <= c && c <= 'F') {
            return (c - 'A') + 10;
        }
        throw new IllegalArgumentException("Illegal char: " + str[offset] + " at offset " + offset);
    }
}
