package com.oplus.obpf;

import android.os.ParcelFileDescriptor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BpfMapFileDescriptor {
    public final ParcelFileDescriptor mMapFd;
    public final AtomicInteger mNum = new AtomicInteger(1);

    public BpfMapFileDescriptor(ParcelFileDescriptor mMapFd) {
        this.mMapFd = mMapFd;
    }
}
