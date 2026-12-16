package com.motion.core.olive.decoder.utils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NumberExt {
    public static String toHexString(byte byteValue) {
        return Integer.toHexString(byteValue & 255).toUpperCase(Locale.ROOT);
    }

    public static String toHexString(short shortValue) {
        return Integer.toHexString(65535 & shortValue).toUpperCase(Locale.ROOT);
    }

    public static String toHexString(int intValue) {
        return Integer.toHexString(intValue).toUpperCase(Locale.ROOT);
    }

    public static String toHexString(long longValue) {
        return Long.toHexString(longValue).toUpperCase(Locale.ROOT);
    }

    public static byte[] toByteArray(int intValue, ByteOrder byteOrder) {
        return ByteBuffer.allocate(4).order(byteOrder).putInt(intValue).array();
    }

    public static byte[] toByteArray(short shortValue, ByteOrder byteOrder) {
        return ByteBuffer.allocate(2).order(byteOrder).putShort(shortValue).array();
    }
}
