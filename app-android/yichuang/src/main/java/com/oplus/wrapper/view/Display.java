package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Display {
    private final android.view.Display mDisplay;
    public static final int TYPE_WIFI = getTypeWifi();
    public static final int TYPE_INTERNAL = getTypeInternal();
    public static final int FLAG_PRIVATE = getFlagPrivate();

    public Display(android.view.Display display) {
        this.mDisplay = display;
    }

    public android.view.Display getDisplay() {
        return this.mDisplay;
    }

    public String getUniqueId() {
        return this.mDisplay.getUniqueId();
    }

    public int getType() {
        return this.mDisplay.getType();
    }

    public String getName() {
        return this.mDisplay.getName();
    }

    public int getOwnerUid() {
        return this.mDisplay.getOwnerUid();
    }

    public static String typeToString(int type) {
        return android.view.Display.typeToString(type);
    }

    private static int getTypeWifi() {
        return 3;
    }

    private static int getTypeInternal() {
        return 1;
    }

    private static int getFlagPrivate() {
        return 4;
    }

    public boolean getDisplayInfo(DisplayInfo outDisplayInfo) {
        return this.mDisplay.getDisplayInfo(outDisplayInfo.getInnerDisplayInfo());
    }
}
