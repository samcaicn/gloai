package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: ScreenMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class eg extends i {

    @SerializedName("chat_id")
    long a;

    @SerializedName("content")
    String b;

    @SerializedName("user")
    User c;

    @SerializedName("screen_chat_type")
    int d;

    @SerializedName("priority")
    int e;

    @SerializedName("effect_v2")
    q f;

    @SerializedName("background_image_v2")
    ImageModel g;

    @SerializedName("public_area_common")
    public PublicAreaCommon h;

    public eg() {
        this.type = MessageType.SCREEN;
    }

    public ImageModel a() {
        PublicAreaCommon publicAreaCommon = this.h;
        if (publicAreaCommon != null) {
            return publicAreaCommon.userLabel;
        }
        return null;
    }

    public ImageModel b() {
        return this.g;
    }

    public String c() {
        return this.b;
    }

    public User d() {
        return this.c;
    }

    public boolean e() {
        return this.e != 0;
    }

    public q f() {
        return this.f;
    }

    public boolean canText() {
        return (this.c == null || StringUtils.isEmpty(this.b)) ? false : true;
    }

    public String g() {
        return this.b;
    }
}
