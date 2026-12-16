package com.oplus.wrapper.content.om;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OverlayInfo {
    private final android.content.om.OverlayInfo mOverlayInfo;

    public OverlayInfo(android.content.om.OverlayInfo overlayInfo) {
        this.mOverlayInfo = overlayInfo;
    }

    public final String getPackageName() {
        return this.mOverlayInfo.packageName;
    }

    public final String getCategory() {
        return this.mOverlayInfo.category;
    }

    public final String getBaseCodePath() {
        return this.mOverlayInfo.baseCodePath;
    }

    public final boolean getIsMutable() {
        return this.mOverlayInfo.isMutable;
    }

    public final boolean getIsFabricated() {
        return this.mOverlayInfo.isFabricated;
    }

    public boolean isEnabled() {
        return this.mOverlayInfo.isEnabled();
    }
}
