package com.oplus.wrapper.os.storage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DiskInfo {
    private final android.os.storage.DiskInfo mDiskInfo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DiskInfo(android.os.storage.DiskInfo diskInfo) {
        this.mDiskInfo = diskInfo;
    }

    public boolean isSd() {
        return this.mDiskInfo.isSd();
    }
}
