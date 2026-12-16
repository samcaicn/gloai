package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ColorConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdkapi/message/ColorConfig;", "", "nameColor", "", "contentColor", "highLightColor", "(III)V", "getContentColor", "()I", "getHighLightColor", "getNameColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class ColorConfig {
    private final int contentColor;
    private final int highLightColor;
    private final int nameColor;

    public static /* synthetic */ ColorConfig copy$default(ColorConfig colorConfig, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = colorConfig.nameColor;
        }
        if ((i4 & 2) != 0) {
            i2 = colorConfig.contentColor;
        }
        if ((i4 & 4) != 0) {
            i3 = colorConfig.highLightColor;
        }
        return colorConfig.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getNameColor() {
        return this.nameColor;
    }

    /* renamed from: component2, reason: from getter */
    public final int getContentColor() {
        return this.contentColor;
    }

    /* renamed from: component3, reason: from getter */
    public final int getHighLightColor() {
        return this.highLightColor;
    }

    public final ColorConfig copy(int nameColor, int contentColor, int highLightColor) {
        return new ColorConfig(nameColor, contentColor, highLightColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ColorConfig.class)) {
            return false;
        }
        ColorConfig colorConfig = (ColorConfig) ZeusTransformUtils.preCheckCast(other, ColorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.nameColor == colorConfig.nameColor && this.contentColor == colorConfig.contentColor && this.highLightColor == colorConfig.highLightColor;
    }

    public int hashCode() {
        return (((this.nameColor * 31) + this.contentColor) * 31) + this.highLightColor;
    }

    public String toString() {
        return "ColorConfig(nameColor=" + this.nameColor + ", contentColor=" + this.contentColor + ", highLightColor=" + this.highLightColor + ")";
    }

    public ColorConfig(int i, int i2, int i3) {
        this.nameColor = i;
        this.contentColor = i2;
        this.highLightColor = i3;
    }

    public final int getContentColor() {
        return this.contentColor;
    }

    public final int getHighLightColor() {
        return this.highLightColor;
    }

    public final int getNameColor() {
        return this.nameColor;
    }
}
