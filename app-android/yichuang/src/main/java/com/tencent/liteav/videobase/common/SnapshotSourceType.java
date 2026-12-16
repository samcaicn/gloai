package com.tencent.liteav.videobase.common;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public enum SnapshotSourceType {
    STREAM(0),
    VIEW(1);

    private static final SnapshotSourceType[] c = values();
    private final int mValue;

    SnapshotSourceType(int i) {
        this.mValue = i;
    }

    public static SnapshotSourceType a(int i) {
        for (SnapshotSourceType snapshotSourceType : c) {
            if (i == snapshotSourceType.mValue) {
                return snapshotSourceType;
            }
        }
        return VIEW;
    }
}
