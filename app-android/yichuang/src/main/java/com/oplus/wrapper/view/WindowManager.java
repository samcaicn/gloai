package com.oplus.wrapper.view;

import android.telephony.OplusTelephonyManager;
import android.view.WindowManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WindowManager {
    public static final int TRANSIT_OPEN = getTransitOpen();
    public static final int TRANSIT_TO_FRONT = getTransitToFront();
    public static final int TRANSIT_CLOSE = getTransitClose();
    public static final int TRANSIT_TO_BACK = getTransitToBack();
    public static final int TRANSIT_OLD_NONE = getTransitOldNone();
    public static final int TRANSIT_OLD_WALLPAPER_OPEN = getTransitOldWallpaperOpen();
    public static final int TRANSIT_OLD_KEYGUARD_GOING_AWAY_ON_WALLPAPER = getTransitOldKeyguardGoingAwayOnWallpaper();
    public static final int TRANSIT_CHANGE = getTransitChange();
    public static final int TRANSIT_FLAG_KEYGUARD_GOING_AWAY = getTransitFlagKeyguardGoingAway();
    public static final String INPUT_CONSUMER_RECENTS_ANIMATION = getInputConsumerRecentsAnimation();
    public static final int TRANSIT_FLAG_KEYGUARD_LOCKED = getTransitFlagKeyguardLocked();
    public static final int TRANSIT_SLEEP = getTransitSleep();
    public static final int TAKE_SCREENSHOT_PROVIDED_IMAGE = getTakeScreenshotProvidedImage();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    @interface ScreenshotSource {
        public static final int SCREENSHOT_OVERVIEW = WindowManager.m1431$$Nest$smgetScreenshotOverview();
    }

    /* renamed from: -$$Nest$smgetInvalidWindowType, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m1430$$Nest$smgetInvalidWindowType() {
        return getInvalidWindowType();
    }

    /* renamed from: -$$Nest$smgetScreenshotOverview, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m1431$$Nest$smgetScreenshotOverview() {
        return getScreenshotOverview();
    }

    private static int getTransitOpen() {
        return 1;
    }

    private static int getTransitToFront() {
        return 3;
    }

    private static int getTransitClose() {
        return 2;
    }

    private static int getTransitToBack() {
        return 4;
    }

    private static int getTransitOldNone() {
        return 0;
    }

    private static int getTransitOldWallpaperOpen() {
        return 13;
    }

    private static int getTransitOldKeyguardGoingAwayOnWallpaper() {
        return 21;
    }

    private static int getTransitChange() {
        return 6;
    }

    private static int getTransitFlagKeyguardGoingAway() {
        return 256;
    }

    private static String getInputConsumerRecentsAnimation() {
        return "recents_animation_input_consumer";
    }

    private static int getInvalidWindowType() {
        return -1;
    }

    private static int getTransitFlagKeyguardLocked() {
        return 64;
    }

    private static int getTransitSleep() {
        return 12;
    }

    private static int getScreenshotOverview() {
        return 3;
    }

    private static int getTakeScreenshotProvidedImage() {
        return 3;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class LayoutParams {
        private final WindowManager.LayoutParams mLayoutParams;
        public static final int TYPE_VOLUME_OVERLAY = getTypeVolumeOverlay();
        public static final int SYSTEM_FLAG_SHOW_FOR_ALL_USERS = getSystemFlagShowForAllUsers();
        public static final int TYPE_NAVIGATION_BAR_PANEL = getTypeNavigationBarPanel();
        public static final int TYPE_NAVIGATION_BAR = getTypeNavigationBar();
        public static final int TYPE_ACCESSIBILITY_MAGNIFICATION_OVERLAY = getTypeAccessibilityMagnificationOverlay();
        public static final int TYPE_DISPLAY_OVERLAY = getTypeDisplayOverlay();
        public static final int TYPE_DRAG = getTypeDrag();
        public static final int TYPE_MAGNIFICATION_OVERLAY = getTypeMagnificationOverlay();
        public static final int TYPE_SCREENSHOT = getTypeScreenshot();
        public static final int TYPE_SECURE_SYSTEM_OVERLAY = getTypeSecureSystemOverlay();
        public static final int TYPE_STATUS_BAR_SUB_PANEL = getTypeStatusBarSubPanel();
        public static final int PRIVATE_FLAG_NO_MOVE_ANIMATION = getPrivateFlagNoMoveAnimation();
        public static final int PRIVATE_FLAG_FORCE_HARDWARE_ACCELERATED = getPrivateFlagForceHardwareAccelerated();
        public static final int SYSTEM_FLAG_HIDE_NON_SYSTEM_OVERLAY_WINDOWS = getSystemFlagHideNonSystemOverlayWindows();
        public static final int INVALID_WINDOW_TYPE = WindowManager.m1430$$Nest$smgetInvalidWindowType();
        public static final int FLAG_SLIPPERY = getFlagSlippery();
        public static final int TYPE_VOICE_INTERACTION = getTypeVoiceInterAction();
        public static final int TYPE_DOCK_DIVIDER = getTypeDockDivider();
        public static final int PRIVATE_FLAG_EXCLUDE_FROM_SCREEN_MAGNIFICATION = getPrivateFlagExcludeFromScreenMagnification();
        public static final int PRIVATE_FLAG_COLOR_SPACE_AGNOSTIC = getPrivateFlagColorSpaceAgnostic();
        public static final int PRIVATE_FLAG_INTERCEPT_GLOBAL_DRAG_AND_DROP = getPrivateFlagInterceptGlobalDragAndDrop();

        public LayoutParams(WindowManager.LayoutParams layoutParams) {
            this.mLayoutParams = layoutParams;
        }

        private static int getTypeVolumeOverlay() {
            return 2020;
        }

        private static int getSystemFlagShowForAllUsers() {
            return 16;
        }

        private static int getTypeNavigationBarPanel() {
            return 2024;
        }

        private static int getTypeNavigationBar() {
            return 2019;
        }

        private static int getTypeAccessibilityMagnificationOverlay() {
            return 2039;
        }

        private static int getTypeDisplayOverlay() {
            return 2026;
        }

        private static int getTypeDrag() {
            return 2016;
        }

        private static int getTypeMagnificationOverlay() {
            return 2027;
        }

        private static int getTypeScreenshot() {
            return 2036;
        }

        private static int getTypeSecureSystemOverlay() {
            return OplusTelephonyManager.EVENT_REG_IS_CAPABILITY_SWITCH;
        }

        private static int getTypeStatusBarSubPanel() {
            return 2017;
        }

        private static int getPrivateFlagNoMoveAnimation() {
            return 64;
        }

        private static int getPrivateFlagForceHardwareAccelerated() {
            return 2;
        }

        private static int getSystemFlagHideNonSystemOverlayWindows() {
            return 524288;
        }

        private static int getTypeVoiceInterAction() {
            return 2031;
        }

        private static int getTypeDockDivider() {
            return 2034;
        }

        private static int getFlagSlippery() {
            return 536870912;
        }

        private static int getPrivateFlagExcludeFromScreenMagnification() {
            return 2097152;
        }

        private static int getPrivateFlagColorSpaceAgnostic() {
            return 16777216;
        }

        private static int getPrivateFlagInterceptGlobalDragAndDrop() {
            return Integer.MIN_VALUE;
        }

        public void addPrivateFlags(int flag) {
            this.mLayoutParams.privateFlags |= flag;
        }

        public int getPrivateFlags() {
            return this.mLayoutParams.privateFlags;
        }

        public void setPrivateFlags(int flags) {
            this.mLayoutParams.privateFlags = flags;
        }

        @Deprecated
        public boolean getInsetsRoundedCornerFrame() {
            return false;
        }

        @Deprecated
        public void setInsetsRoundedCornerFrame(boolean value) {
        }

        public void setSystemApplicationOverlay(boolean isSystemApplicationOverlay) {
            this.mLayoutParams.setSystemApplicationOverlay(isSystemApplicationOverlay);
        }

        public boolean getReceiveInsetsIgnoringZOrder() {
            return this.mLayoutParams.receiveInsetsIgnoringZOrder;
        }

        public void setReceiveInsetsIgnoringZOrder(boolean value) {
            this.mLayoutParams.receiveInsetsIgnoringZOrder = value;
        }
    }
}
