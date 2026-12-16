package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TopFanTicket {

    @SerializedName("fan_ticket")
    long fanTicket;
    private int rank;

    @SerializedName("user")
    User user;

    public int getRank() {
        return this.rank;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public long getFanTicket() {
        return this.fanTicket;
    }

    public void setFanTicket(long j) {
        this.fanTicket = j;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
