package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: NobleUpgradeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cu extends i implements com.bytedance.android.livesdk.message.d {

    @SerializedName("user")
    User a;

    @SerializedName("open_url")
    String b;

    @SerializedName("background_pop")
    ImageModel c;

    @SerializedName("background_normal")
    ImageModel d;

    @SerializedName("display_style")
    int e;

    @SerializedName("priority")
    ba f;

    @Override // com.bytedance.android.livesdk.message.d
    public boolean b() {
        return false;
    }

    public cu() {
        this.type = MessageType.NOBLE_UPGRADE_MESSAGE;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public ba a() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public String c() {
        if (this.f == null) {
            return "NobleUpgradeMessage: invalid configure";
        }
        return "NobleUpgradeMessage: priority: " + this.f.c + " queue size: " + this.f.a + " self: " + this.f.b;
    }

    public boolean canText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
