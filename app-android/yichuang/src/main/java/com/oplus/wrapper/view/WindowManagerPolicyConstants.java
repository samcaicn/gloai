package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface WindowManagerPolicyConstants {
    public static final int NAV_BAR_BOTTOM = getNavBarBottom();
    public static final int NAV_BAR_INVALID = getNavBarInvalid();
    public static final int NAV_BAR_LEFT = getNavBarLeft();
    public static final int NAV_BAR_RIGHT = getNavBarRight();
    public static final String NAV_BAR_MODE_3BUTTON_OVERLAY = getNavBarMode3buttonOverlay();
    public static final String NAV_BAR_MODE_GESTURAL_OVERLAY = getNavBarModeGesturalOverlay();
    public static final int NAV_BAR_MODE_2BUTTON = getNavBarMode2button();
    public static final int NAV_BAR_MODE_GESTURAL = getNavBarModeGestural();
    public static final int NAV_BAR_MODE_3BUTTON = getNavBarMode3button();

    static int getNavBarBottom() {
        return 4;
    }

    static int getNavBarInvalid() {
        return -1;
    }

    static int getNavBarLeft() {
        return 1;
    }

    static int getNavBarRight() {
        return 2;
    }

    static String getNavBarMode3buttonOverlay() {
        return "com.android.internal.systemui.navbar.threebutton";
    }

    static String getNavBarModeGesturalOverlay() {
        return "com.android.internal.systemui.navbar.gestural";
    }

    static int getNavBarMode2button() {
        return 1;
    }

    static int getNavBarModeGestural() {
        return 2;
    }

    static int getNavBarMode3button() {
        return 0;
    }
}
