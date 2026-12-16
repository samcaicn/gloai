package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: CommentsMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class u extends i {

    @SerializedName("user")
    User a;

    @SerializedName("content")
    String b;

    @SerializedName("color")
    String c;

    @SerializedName("back_ground")
    ImageModel d;

    @SerializedName("action_type")
    long e;

    @SerializedName("action_content")
    String f;

    public boolean canText() {
        return true;
    }

    public u() {
        this.type = MessageType.COMMENT_IMAGE;
    }

    public User a() {
        return this.a;
    }

    public ImageModel b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }
}
