package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ParcelFileDescriptor {
    private final android.os.ParcelFileDescriptor mFileDescriptor;

    public ParcelFileDescriptor(android.os.ParcelFileDescriptor fileDescriptor) {
        this.mFileDescriptor = fileDescriptor;
    }

    public void releaseResources() {
        this.mFileDescriptor.releaseResources();
    }
}
