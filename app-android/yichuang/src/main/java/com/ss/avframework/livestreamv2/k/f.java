package com.ss.avframework.livestreamv2.k;

import java.nio.ByteBuffer;

/* compiled from: ZlibCompressUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    public static int a = 0;
    public static int b = 1;
    public static int c = 2;

    /* renamed from: d, reason: collision with root package name */
    private static String f868d = "ZlibCompressUtils";

    /* renamed from: e, reason: collision with root package name */
    private static String f869e = "APDT";

    /* renamed from: f, reason: collision with root package name */
    private static String f870f = "MATN";

    public static boolean a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        if (byteBuffer.capacity() < 4) {
            return false;
        }
        byteBuffer.get(bArr, 0, 4);
        byteBuffer.position(0);
        return f870f.equals(new String(bArr));
    }
}
