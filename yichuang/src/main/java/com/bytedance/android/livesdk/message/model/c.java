package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: AssetMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends i implements com.bytedance.android.livesdk.message.d {

    @SerializedName("asset_id")
    long a;

    @SerializedName("panel_display_text")
    Text b;

    @SerializedName("show_message")
    boolean c;

    @SerializedName("show_panel")
    boolean d;

    @SerializedName("user")
    User e;

    @SerializedName("to_user")
    User f;

    @SerializedName("priority")
    ba g;

    @SerializedName("log_id")
    String h;

    @Override // com.bytedance.android.livesdk.message.d
    public boolean b() {
        return false;
    }

    public c() {
        this.type = MessageType.ASSET_MESSAGE;
    }

    public String d() {
        return this.h;
    }

    public long e() {
        return this.a;
    }

    public Text f() {
        return this.b;
    }

    public boolean g() {
        return this.c;
    }

    public boolean h() {
        return this.d;
    }

    public User i() {
        return this.e;
    }

    public User j() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public ba a() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public String c() {
        if (this.g == null) {
            return "AssetMessage: invalid configure";
        }
        return "AssetMessage: priority: " + this.g.c + " queue size: " + this.g.a + " self: " + this.g.b;
    }

    public boolean canText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
