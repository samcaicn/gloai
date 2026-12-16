package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: RoomIntroMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dx extends i {

    @SerializedName("user")
    public User a;

    @SerializedName("style")
    public int b;

    @SerializedName("intro")
    public String c;

    @SerializedName("label")
    public List<String> d;

    public dx() {
        this.type = MessageType.ROOM_INTRO_MESSAGE;
    }

    public boolean canText() {
        return !StringUtils.isEmpty(this.c);
    }
}
