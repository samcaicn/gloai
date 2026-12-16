package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: ChatMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class s extends i {

    @SerializedName("content")
    String a;

    @SerializedName("user")
    User b;
    private transient String c;

    public s() {
        this.type = MessageType.CHAT;
    }

    public void a(String str) {
        this.c = str;
    }

    public String a() {
        return this.a;
    }

    public void b(String str) {
        this.a = str;
    }

    public User b() {
        return this.b;
    }

    public void a(User user) {
        this.b = user;
    }

    public boolean canText() {
        return (this.b == null || StringUtils.isEmpty(this.a)) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    public String c() {
        return this.a;
    }
}
