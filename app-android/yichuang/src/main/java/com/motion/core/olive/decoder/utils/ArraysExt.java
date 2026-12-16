package com.motion.core.olive.decoder.utils;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ArraysExt {
    public static List<String> toByteHexList(byte[] byteArray) {
        List<String> byteList = new ArrayList<>();
        for (byte byteValue : byteArray) {
            byteList.add("0x" + NumberExt.toHexString(byteValue));
        }
        return byteList;
    }

    public static int toInt(byte[] byteArray, boolean reverse) {
        if (byteArray.length > 4) {
            throw new IllegalArgumentException("byteArray must less 4 byte");
        }
        int acc = 0;
        if (reverse) {
            for (int i = byteArray.length - 1; i >= 0; i--) {
                acc = (acc << 8) | (byteArray[i] & 255);
            }
        } else {
            for (byte b : byteArray) {
                acc = (acc << 8) | (b & 255);
            }
        }
        return acc;
    }

    public static short toShort(byte[] byteArray, boolean reverse) {
        int highByte;
        int highByte2;
        if (byteArray.length > 2) {
            throw new IllegalArgumentException("byteArray must less 2 byte");
        }
        if (reverse) {
            highByte2 = byteArray[0];
            highByte = byteArray[1];
        } else {
            int highByte3 = byteArray[1];
            highByte = byteArray[0];
            highByte2 = highByte3;
        }
        return (short) ((highByte2 << 8) | highByte);
    }

    public static String toString(byte[] byteArray, int start, int length, Charset charset) {
        return new String(byteArray, start, length, charset);
    }

    public static byte[] swapTwoByte(byte[] byteArray) {
        if (byteArray.length != 2) {
            throw new IllegalArgumentException("byteArray must be 2 size");
        }
        byte lowByte = byteArray[0];
        byte highByte = byteArray[1];
        byte[] tagByteArray = {highByte, lowByte};
        return tagByteArray;
    }
}
