package com.android.icu.charset;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import libcore.util.NativeAllocationRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class NativeConverter {
    static final int U_BUFFER_OVERFLOW_ERROR = 15;
    static final int U_ILLEGAL_CHAR_FOUND = 12;
    static final int U_INVALID_CHAR_FOUND = 10;
    static final int U_TRUNCATED_CHAR_FOUND = 11;
    static final int U_ZERO_ERROR = 0;
    private static final NativeAllocationRegistry registry = NativeAllocationRegistry.createMalloced(NativeConverter.class.getClassLoader(), getNativeFinalizer());

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native Charset charsetForName(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void closeConverter(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native boolean contains(String str, String str2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int decode(long j, byte[] bArr, int i, char[] cArr, int i2, int[] iArr, boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int encode(long j, char[] cArr, int i, byte[] bArr, int i2, int[] iArr, boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native String[] getAvailableCharsetNames();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native float getAveBytesPerChar(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native float getAveCharsPerByte(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int getMaxBytesPerChar(long j);

    private static native long getNativeFinalizer();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native byte[] getSubstitutionBytes(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long openConverter(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void resetByteToChar(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void resetCharToByte(long j);

    private static native void setCallbackDecode(long j, int i, int i2, String str);

    private static native void setCallbackEncode(long j, int i, int i2, byte[] bArr);

    private NativeConverter() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void registerConverter(Object referrent, long converterHandle) {
        registry.registerNativeAllocation(referrent, converterHandle);
    }

    private static int translateCodingErrorAction(CodingErrorAction action) {
        if (action == CodingErrorAction.REPORT) {
            return 0;
        }
        if (action == CodingErrorAction.IGNORE) {
            return 1;
        }
        if (action == CodingErrorAction.REPLACE) {
            return 2;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setCallbackDecode(long converterHandle, CharsetDecoder decoder) {
        setCallbackDecode(converterHandle, translateCodingErrorAction(decoder.malformedInputAction()), translateCodingErrorAction(decoder.unmappableCharacterAction()), decoder.replacement());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setCallbackEncode(long converterHandle, CharsetEncoder encoder) {
        setCallbackEncode(converterHandle, translateCodingErrorAction(encoder.malformedInputAction()), translateCodingErrorAction(encoder.unmappableCharacterAction()), encoder.replacement());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean U_FAILURE(int error) {
        return error > 0;
    }
}
