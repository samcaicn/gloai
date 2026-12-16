package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TopFanTicket {

    @SerializedName("fan_ticket")
    private long fanTicket;

    @SerializedName("user")
    private User user;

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
