package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.vip.UserVipInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VIPInfoMessage extends i {
    public static final int VIP_ACTION_OPEN = 1;
    public static final int VIP_ACTION_RENEW = 2;

    @SerializedName("action")
    public long action;

    @SerializedName("user_vip_info")
    public UserVipInfo userVipInfo;

    public VIPInfoMessage() {
        this.type = MessageType.VIP_INFO_MESSAGE;
    }

    public long getAction() {
        return this.action;
    }

    public void setAction(long j) {
        this.action = j;
    }

    public UserVipInfo getUserVipInfo() {
        return this.userVipInfo;
    }

    public void setUserVipInfo(UserVipInfo userVipInfo) {
        this.userVipInfo = userVipInfo;
    }
}
