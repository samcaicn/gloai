package com.oplus.datanormalization;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public enum Type {
    INTERNAL("internal"),
    INTERNAL_PENDING("internal_pending"),
    EXTERNAL("external");

    private final String type;

    Type(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }
}
