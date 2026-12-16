package com.oplus.wrapper.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class UiModeManager {
    private final android.app.UiModeManager mUiModeManager;

    public UiModeManager(android.app.UiModeManager uiModeManager) {
        this.mUiModeManager = uiModeManager;
    }

    public boolean setNightModeActivated(boolean active) {
        return this.mUiModeManager.setNightModeActivated(active);
    }
}
