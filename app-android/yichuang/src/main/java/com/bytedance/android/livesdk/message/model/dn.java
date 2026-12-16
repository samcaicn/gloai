package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;

/* compiled from: RedEnvelopeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dn extends i {

    @SerializedName("user")
    public User a;

    @SerializedName("luckymoney_id")
    public long b;

    @SerializedName("diamond_count")
    public int c;

    @SerializedName("send_time")
    public int d;

    @SerializedName("delay_time")
    public int e;

    @SerializedName("style")
    public int f;

    @SerializedName("lucky_icon")
    public ImageModel g;

    @SerializedName("is_official")
    public boolean h;

    @SerializedName("background")
    public ImageModel i;
    private transient boolean j;
    private transient WeakReference<com.bytedance.android.livesdk.chatroom.textmessage.b> k;

    public boolean canText() {
        return true;
    }

    public dn() {
        this.type = MessageType.LUCKY_BOX;
    }

    public boolean a() {
        return this.j;
    }

    public WeakReference<com.bytedance.android.livesdk.chatroom.textmessage.b> b() {
        return this.k;
    }

    public void a(WeakReference<com.bytedance.android.livesdk.chatroom.textmessage.b> weakReference) {
        this.k = weakReference;
    }
}
