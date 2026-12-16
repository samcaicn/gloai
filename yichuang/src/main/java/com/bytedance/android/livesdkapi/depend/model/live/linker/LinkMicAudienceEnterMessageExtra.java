package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkMicAudienceEnterMessageExtra {

    @SerializedName("enter_user")
    public UserInfo enterUser;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class UserInfo {

        @SerializedName("fan_ticket")
        public long fanTicket;

        @SerializedName(Api.KEY_USER_ID)
        public String userId;

        public String toString() {
            return "UserInfo{userId=" + this.userId + ", fanTicket=" + this.fanTicket + '}';
        }
    }

    public String toString() {
        return "Extra{enterUser=" + this.enterUser + '}';
    }
}
