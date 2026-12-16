package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VipRankSettingItem {
    public static final int LEVEL_NO_VIP_SELECTED = 0;
    public static final int LEVEL_VIP_PROTECTED = -1;
    public static final int LEVEL_VIP_UNSELECTED = -2;

    @SerializedName("level")
    private int level;

    @SerializedName("rank_title_icon_url")
    private String rankTitleIcon;

    @SerializedName("rank_top_background")
    private String rankTopBackground;

    @SerializedName("tab_indicator_color")
    private String tabIndicatorColor;

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public String getTabIndicatorColor() {
        return this.tabIndicatorColor;
    }

    public void setTabIndicatorColor(String str) {
        this.tabIndicatorColor = str;
    }

    public String getRankTitleIcon() {
        return this.rankTitleIcon;
    }

    public void setRankTitleIcon(String str) {
        this.rankTitleIcon = str;
    }

    public String getRankTopBackground() {
        return this.rankTopBackground;
    }

    public void setRankTopBackground(String str) {
        this.rankTopBackground = str;
    }
}
