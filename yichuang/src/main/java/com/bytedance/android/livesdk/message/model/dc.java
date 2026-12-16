package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.google.gson.annotations.SerializedName;

/* compiled from: PrivilegeScreenChatMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dc extends i {
    public static long e = 1;
    public static long f = 2;
    public static long g = 3;

    @SerializedName("user")
    public User a;

    @SerializedName("content")
    public String b;

    @SerializedName("public_area_common")
    public PublicAreaCommon c;

    @SerializedName("style")
    public long d;

    public boolean canText() {
        return true;
    }

    public dc() {
        this.type = MessageType.PRIVILEGE_BARRAGE;
    }
}
