package com.ss.bytertc.engine.utils;

import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ByteBufferUtils {
    public static native ByteBuffer nativeAllocateBuffer(int i);

    public static native void nativeReleaseBuffer(ByteBuffer byteBuffer);
}
