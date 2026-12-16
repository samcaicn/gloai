package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RoomAuthStatus {

    @SerializedName("CommerceCard")
    public long commerceCard;

    @SerializedName("CountType")
    public int countType;

    @SerializedName("DanmakuDefault")
    public int danmakuDefault;

    @SerializedName("AudioChat")
    public int enableAudioComment;

    @SerializedName("Banner")
    public int enableBanner;

    @SerializedName("Chat")
    public boolean enableChat;

    @SerializedName("Danmaku")
    public boolean enableDanmaku;

    @SerializedName("Digg")
    public boolean enableDigg;

    @SerializedName("Gift")
    public boolean enableGift;

    @SerializedName("POI")
    boolean enablePoi;

    @SerializedName("UserCard")
    boolean enableUserCard;

    @SerializedName("HourRank")
    public long hourRank;

    @SerializedName("Landscape")
    long landscape;

    @SerializedName("LandscapeChat")
    long landscapeChat;

    @SerializedName("MoreAnchor")
    public int moreAnchor;

    @SerializedName("OffReason")
    public OffReason offReason;

    @SerializedName("RecordScreen")
    long recordScreen;

    @SerializedName("Share")
    public int showShare;

    @SerializedName("UseHostInfo")
    public int useHostInfo;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class OffReason {

        @SerializedName("gift")
        public String gift;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class Action {
        public static final int DEFAULT = 0;
        public static final int DISABLE = 2;
        public static final int ENABLE = 1;

        public Action() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class CountType {
        public static final int ACCUMULATED_ENTER_COUNT = 1;
        public static final int DEFAULT = 0;
        public static final int REAL_TIME_USER_COUNT = 2;

        public CountType() {
        }
    }

    public boolean isEnableChat() {
        return this.enableChat;
    }

    public void setEnableChat(boolean z) {
        this.enableChat = z;
    }

    public boolean isEnableDanmaku() {
        return this.enableDanmaku;
    }

    public void setEnableDanmaku(boolean z) {
        this.enableDanmaku = z;
    }

    public boolean isEnableGift() {
        return this.enableGift;
    }

    public void setEnableGift(boolean z) {
        this.enableGift = z;
    }

    public boolean isEnableDigg() {
        return this.enableDigg;
    }

    public void setEnableDigg(boolean z) {
        this.enableDigg = z;
    }

    public boolean isEnableUserCard() {
        return this.enableUserCard;
    }

    public void setEnableUserCard(boolean z) {
        this.enableUserCard = z;
    }

    public boolean isEnablePoi() {
        return this.enablePoi;
    }

    public void setEnablePoi(boolean z) {
        this.enablePoi = z;
    }

    public void setLandscape(long j) {
        this.landscape = j;
    }

    public boolean isEnableSwitchLandscape() {
        long j = this.landscape;
        return j == 0 || j == 1;
    }

    public void setLandscapeChat(long j) {
        this.landscapeChat = j;
    }

    public boolean isEnableLandscapeChat() {
        long j = this.landscapeChat;
        return j == 0 || j == 1;
    }

    public boolean isEnableRecordScreen() {
        return this.recordScreen == 1;
    }

    public void setRecordScreen(long j) {
        this.recordScreen = j;
    }
}
