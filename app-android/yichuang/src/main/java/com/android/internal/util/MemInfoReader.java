package com.android.internal.util;

import android.os.Debug;
import android.os.StrictMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class MemInfoReader {
    final long[] mInfos = new long[26];

    public void readMemInfo() {
        StrictMode.ThreadPolicy savedPolicy = StrictMode.allowThreadDiskReads();
        try {
            Debug.getMemInfo(this.mInfos);
        } finally {
            StrictMode.setThreadPolicy(savedPolicy);
        }
    }

    public long getTotalSize() {
        return this.mInfos[0] * 1024;
    }

    public long getFreeSize() {
        return this.mInfos[1] * 1024;
    }

    public long getCachedSize() {
        return getCachedSizeKb() * 1024;
    }

    public long getKernelUsedSize() {
        return getKernelUsedSizeKb() * 1024;
    }

    public long getTotalSizeKb() {
        return this.mInfos[0];
    }

    public long getFreeSizeKb() {
        return this.mInfos[1];
    }

    public long getCachedSizeKb() {
        long kReclaimable = this.mInfos[15];
        if (kReclaimable == 0) {
            kReclaimable = this.mInfos[6];
        }
        return ((this.mInfos[2] + kReclaimable) + this.mInfos[3]) - this.mInfos[11];
    }

    public long getKernelUsedSizeKb() {
        long size = this.mInfos[4] + this.mInfos[7] + this.mInfos[12] + this.mInfos[13];
        if (!Debug.isVmapStack()) {
            return size + this.mInfos[14];
        }
        return size;
    }

    public long getSwapTotalSizeKb() {
        return this.mInfos[8];
    }

    public long getSwapFreeSizeKb() {
        return this.mInfos[9];
    }

    public long getZramTotalSizeKb() {
        return this.mInfos[10];
    }

    public long[] getRawInfo() {
        return this.mInfos;
    }
}
