package com.bytedance.android.live.base.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoomViewStats {

    @SerializedName("display_long")
    String displayLong;

    @SerializedName("display_middle")
    String displayMiddle;

    @SerializedName("display_short")
    String displayShort;

    @SerializedName("display_type")
    int displayType;

    @SerializedName("display_value")
    long displayValue;

    @SerializedName("display_version")
    long displayVersion;

    @SerializedName("incremental")
    boolean incremental;

    @SerializedName("is_hidden")
    boolean isHidden;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static int f2219a = 0;

        /* renamed from: b, reason: collision with root package name */
        public static int f2220b = 1;

        /* renamed from: c, reason: collision with root package name */
        public static int f2221c = 2;
        public static int d = 3;
        public static int e = 4;
        public static int f = 5;
        public static int g = 6;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public boolean isPCU() {
        return this.displayType == a.f2220b;
    }

    public boolean isHidden() {
        return this.isHidden;
    }

    public void setHidden(boolean z) {
        this.isHidden = z;
    }

    public String getDisplayShort() {
        return this.displayShort;
    }

    public void setDisplayShort(String str) {
        this.displayShort = str;
    }

    public String getDisplayMiddle() {
        return this.displayMiddle;
    }

    public void setDisplayMiddle(String str) {
        this.displayMiddle = str;
    }

    public String getDisplayLong() {
        return this.displayLong;
    }

    public void setDisplayLong(String str) {
        this.displayLong = str;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public long getDisplayValue() {
        return this.displayValue;
    }

    public void setDisplayValue(long j) {
        this.displayValue = j;
    }

    public long getDisplayVersion() {
        return this.displayVersion;
    }

    public void setDisplayVersion(long j) {
        this.displayVersion = j;
    }

    public boolean isIncremental() {
        return this.incremental;
    }

    public void setIncremental(boolean z) {
        this.incremental = z;
    }

    public String toString() {
        return "RoomViewStats{isHidden=" + this.isHidden + ", displayShort='" + this.displayShort + "', displayMiddle='" + this.displayMiddle + "', displayLong='" + this.displayLong + "', displayValue=" + this.displayValue + ", displayVersion=" + this.displayVersion + ", incremental=" + this.incremental + '}';
    }
}
