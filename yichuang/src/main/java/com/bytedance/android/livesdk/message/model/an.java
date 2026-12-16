package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: FansclubMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class an extends i {

    @SerializedName("action")
    public int a = 0;

    @SerializedName("content")
    public String b;

    @SerializedName("user")
    public User c;

    @SerializedName("upgrade_privilege")
    public a d;

    /* compiled from: FansclubMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("content")
        public String a;

        @SerializedName("description")
        public String b;

        @SerializedName("button_type")
        public int c;
    }

    public an() {
        setType(MessageType.FANS_CLUB);
    }

    public boolean canText() {
        return !StringUtils.isEmpty(this.b);
    }
}
