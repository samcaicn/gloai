package libcore.util;

import dalvik.annotation.optimization.FastNative;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class CharsetUtils {
    @FastNative
    public static native void asciiBytesToChars(byte[] bArr, int i, int i2, char[] cArr);

    @FastNative
    public static native byte[] toAsciiBytes(String str, int i, int i2);

    @FastNative
    public static native byte[] toIsoLatin1Bytes(String str, int i, int i2);

    @FastNative
    public static native byte[] toUtf8Bytes(String str, int i, int i2);

    public static byte[] toBigEndianUtf16Bytes(String s, int offset, int length) {
        byte[] result = new byte[length * 2];
        int end = offset + length;
        int resultIndex = 0;
        for (int i = offset; i < end; i++) {
            char ch = s.charAt(i);
            int resultIndex2 = resultIndex + 1;
            result[resultIndex] = (byte) (ch >> '\b');
            resultIndex = resultIndex2 + 1;
            result[resultIndex2] = (byte) ch;
        }
        return result;
    }

    private CharsetUtils() {
    }
}
