package com.bytedance.android.livesdk.chatroom.g.a;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkedUserInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class p {

    @SerializedName("open_id")
    private String a;

    @SerializedName("nick_name")
    private String b;

    @SerializedName("avatar_thumb")
    private ImageModel c;

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public ImageModel c() {
        return this.c;
    }
}
