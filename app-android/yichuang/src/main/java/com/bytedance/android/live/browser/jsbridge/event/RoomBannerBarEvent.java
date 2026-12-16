package com.bytedance.android.live.browser.jsbridge.event;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoomBannerBarEvent {
    public static final int GONE = 0;
    public static final int VISIBLE = 1;
    private String backgroundColor;
    private String color;
    private int fontSize = 9;
    private String title;
    private int visible;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getVisible() {
        return this.visible;
    }

    public boolean isVisible() {
        return this.visible == 1;
    }

    public void setVisible(int i) {
        this.visible = i;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public void setFontSize(int i) {
        this.fontSize = i;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public String toString() {
        return "RoomBannerBarEvent{title='" + this.title + "', visible=" + this.visible + ", backgroundColor='" + this.backgroundColor + "', fontSize=" + this.fontSize + ", color='" + this.color + "'}";
    }
}
