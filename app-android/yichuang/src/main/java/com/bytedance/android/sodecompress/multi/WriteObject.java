package com.bytedance.android.sodecompress.multi;

import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WriteObject {
    public static long sAllocationTime;
    public byte[] b;
    public int length;
    public int off;
    public long position;

    public WriteObject(byte[] bArr, int i, int i2, long j) {
        long nanoTime = System.nanoTime();
        this.b = Arrays.copyOf(bArr, bArr.length);
        sAllocationTime += System.nanoTime() - nanoTime;
        this.off = i;
        this.length = i2;
        this.position = j;
    }
}
