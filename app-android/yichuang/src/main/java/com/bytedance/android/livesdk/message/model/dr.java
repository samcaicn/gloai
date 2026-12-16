package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: RichChatMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dr extends i {

    @SerializedName("content")
    String a;

    @SerializedName("color")
    String b;

    @SerializedName("traceid")
    String c;

    @SerializedName("icon")
    ImageModel d;

    @SerializedName("action_content")
    String e;

    @SerializedName("action_type")
    String f;

    @SerializedName("push_message_display_time")
    long g;
    private ImageModel h;
    private transient ImageModel i;
    private transient CharSequence j;
    private transient int k;

    public boolean canText() {
        return true;
    }

    public dr() {
        this.type = MessageType.ROOM_RICH_CHAT_MESSAGE;
    }

    public ImageModel a() {
        return this.h;
    }

    public int b() {
        return this.k;
    }

    public CharSequence c() {
        return this.j;
    }

    public ImageModel d() {
        return this.i;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.b;
    }

    public ImageModel g() {
        return this.d;
    }

    public String h() {
        return this.e;
    }

    public String i() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
