package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextPieceUser {

    @SerializedName("user")
    User user;

    @SerializedName("with_colon")
    boolean withColon;

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean isWithColon() {
        return this.withColon;
    }

    public void setWithColon(boolean z) {
        this.withColon = z;
    }
}
