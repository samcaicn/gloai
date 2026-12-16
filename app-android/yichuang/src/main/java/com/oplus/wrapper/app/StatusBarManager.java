package com.oplus.wrapper.app;

import com.oplus.zoomwindow.OplusZoomWindowManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StatusBarManager {
    private final android.app.StatusBarManager mStatusBarManager;
    public static final int DISABLE_NONE = getDisableNone();
    public static final int DISABLE_EXPAND = getDisableExpand();
    public static final int DISABLE2_ROTATE_SUGGESTIONS = getDisable2RotateSuggestions();
    public static final int NAVIGATION_HINT_BACK_ALT = getNavigationHintBackAlt();
    public static final int NAVIGATION_HINT_IME_SHOWN = getNavigationHintImeShown();
    public static final int NAVIGATION_HINT_IME_SWITCHER_SHOWN = getNavigationHintImeShown();
    public static final int DISABLE_NOTIFICATION_ICONS = getDisableNotificationIcons();
    public static final int DISABLE_SYSTEM_INFO = getDisableSystemInfo();
    public static final int DISABLE_CLOCK = getDisableClock();
    public static final int DISABLE2_NONE = getDisable2None();
    public static final int WINDOW_NAVIGATION_BAR = getWindowNavigationBar();
    public static final int DISABLE_RECENT = getDisableRecent();
    public static final int DISABLE_BACK = getDisableBack();
    public static final int DISABLE_HOME = getDisableHome();
    public static final int WINDOW_STATE_SHOWING = getWindowStateShowing();

    public StatusBarManager(android.app.StatusBarManager statusBarManager) {
        this.mStatusBarManager = statusBarManager;
    }

    public void expandNotificationsPanel() {
        this.mStatusBarManager.expandNotificationsPanel();
    }

    public void expandSettingsPanel() {
        this.mStatusBarManager.expandSettingsPanel();
    }

    public void collapsePanels() {
        this.mStatusBarManager.collapsePanels();
    }

    public void disable2(int what) {
        this.mStatusBarManager.disable2(what);
    }

    public void disable(int what) {
        this.mStatusBarManager.disable(what);
    }

    public void setDisabledForSetup(boolean disabled) {
        this.mStatusBarManager.setDisabledForSetup(disabled);
    }

    private static int getDisableNone() {
        return 0;
    }

    private static int getDisableExpand() {
        return 65536;
    }

    private static int getDisable2RotateSuggestions() {
        return 16;
    }

    private static int getNavigationHintBackAlt() {
        return 1;
    }

    private static int getNavigationHintImeShown() {
        return 2;
    }

    private static int getDisableNotificationIcons() {
        return 131072;
    }

    private static int getDisableSystemInfo() {
        return 1048576;
    }

    private static int getDisableClock() {
        return 8388608;
    }

    private static int getDisable2None() {
        return 0;
    }

    private static int getWindowNavigationBar() {
        return 2;
    }

    private static int getDisableRecent() {
        return 16777216;
    }

    private static int getDisableBack() {
        return OplusZoomWindowManager.FLAG_TOUCH_OUTSIDE_CONTROL_VIEW;
    }

    private static int getDisableHome() {
        return 2097152;
    }

    private static int getWindowStateShowing() {
        return 0;
    }
}
