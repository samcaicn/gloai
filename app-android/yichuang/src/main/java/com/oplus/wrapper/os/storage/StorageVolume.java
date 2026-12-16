package com.oplus.wrapper.os.storage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StorageVolume {
    private final android.os.storage.StorageVolume mStorageVolume;

    public StorageVolume(android.os.storage.StorageVolume storageVolume) {
        this.mStorageVolume = storageVolume;
    }

    public String getPath() {
        return this.mStorageVolume.getPath();
    }

    public int getFatVolumeId() {
        return this.mStorageVolume.getFatVolumeId();
    }
}
