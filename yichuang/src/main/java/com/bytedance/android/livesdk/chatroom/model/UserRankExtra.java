package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UserRankExtra extends Extra {

    @SerializedName("gap_score")
    private int gapScore;

    @SerializedName("history_rank")
    private int historyRank;

    @SerializedName("notice_text")
    private String noticeText;

    @SerializedName("self_rank")
    private String selfRank;

    @SerializedName("self_score")
    private long selfScore;

    @SerializedName("top_fans")
    private boolean topFans;

    @SerializedName("total")
    public int total;

    public boolean isHasMore() {
        return this.hasMore;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public long getNow() {
        return this.now;
    }

    public void setNow(long j) {
        this.now = j;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public long getSelfScore() {
        return this.selfScore;
    }

    public void setSelfScore(long j) {
        this.selfScore = j;
    }

    public String getSelfRank() {
        String str = this.selfRank;
        return str == null ? "" : str;
    }

    public void setSelfRank(String str) {
        this.selfRank = str;
    }

    public int getGapScore() {
        return this.gapScore;
    }

    public void setGapScore(int i) {
        this.gapScore = i;
    }

    public int getHistoryRank() {
        return this.historyRank;
    }

    public void setHistoryRank(int i) {
        this.historyRank = i;
    }

    public boolean isTopFans() {
        return this.topFans;
    }

    public void setTopFans(boolean z) {
        this.topFans = z;
    }

    public String getNoticeText() {
        return this.noticeText;
    }

    public void setNoticeText(String str) {
        this.noticeText = str;
    }
}
