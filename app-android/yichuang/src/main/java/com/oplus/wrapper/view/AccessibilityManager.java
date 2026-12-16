package com.oplus.wrapper.view;

import android.app.RemoteAction;
import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AccessibilityManager {
    android.view.accessibility.AccessibilityManager mAccessibilityManager;

    public AccessibilityManager(android.view.accessibility.AccessibilityManager accessibilityManager) {
        this.mAccessibilityManager = accessibilityManager;
    }

    public boolean isHighTextContrastEnabled() {
        return this.mAccessibilityManager.isHighTextContrastEnabled();
    }

    public void registerSystemAction(RemoteAction action, int actionId) {
        this.mAccessibilityManager.registerSystemAction(action, actionId);
    }

    public void unregisterSystemAction(int actionId) {
        this.mAccessibilityManager.unregisterSystemAction(actionId);
    }

    public static android.view.accessibility.AccessibilityManager getInstance(Context context) {
        return android.view.accessibility.AccessibilityManager.getInstance(context);
    }
}
