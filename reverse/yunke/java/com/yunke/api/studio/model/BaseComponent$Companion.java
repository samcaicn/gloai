package com.yunke.api.studio.model;
public final class BaseComponent$Companion {

    private BaseComponent$Companion()
    {
        return;
    }

    public synthetic BaseComponent$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final int defaultGreenMattingLevel()
    {
        try {
            return com.LanSongSDK.box.LSOColorNative.greenMattingLevelDefault();
        } catch (Throwable) {
            return 40;
        }
    }

    public final int defaultMattingGreenMaxThreshold()
    {
        try {
            return ((int) com.LanSongSDK.box.LSOColorNative.greenMaxDefault());
        } catch (Throwable) {
            return 250;
        }
    }

    public final int defaultMattingGreenMinThreshold()
    {
        try {
            return ((int) com.LanSongSDK.box.LSOColorNative.greenMinDefault());
        } catch (Throwable) {
            return 0;
        }
    }

    public final int getDEFAULT_CANVAS_HEIGHT()
    {
        return ((Number) com.yunke.api.studio.model.BaseComponent.access$getDEFAULT_CANVAS_HEIGHT$delegate$cp().getValue()).intValue();
    }

    public final int getDEFAULT_CANVAS_WIDTH()
    {
        return ((Number) com.yunke.api.studio.model.BaseComponent.access$getDEFAULT_CANVAS_WIDTH$delegate$cp().getValue()).intValue();
    }

    public final int mattingGreenMaxEnd()
    {
        try {
            return ((int) com.LanSongSDK.box.LSOColorNative.greenMaxEnd());
        } catch (Throwable) {
            return 250;
        }
    }

    public final int mattingGreenMaxStart()
    {
        try {
            return ((int) com.LanSongSDK.box.LSOColorNative.greenMaxStart());
        } catch (Throwable) {
            return 150;
        }
    }

    public final int mattingGreenMinEnd()
    {
        try {
            return ((int) com.LanSongSDK.box.LSOColorNative.greenMinEnd());
        } catch (Throwable) {
            return 150;
        }
    }

    public final int mattingGreenMinStart()
    {
        try {
            return ((int) com.LanSongSDK.box.LSOColorNative.greenMinStart());
        } catch (Throwable) {
            return 0;
        }
    }
}
