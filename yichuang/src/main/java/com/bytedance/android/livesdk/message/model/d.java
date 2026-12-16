package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: AudioChatMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends i {

    @SerializedName("content")
    public String b;

    @SerializedName("audio_url")
    public String c;
    public String d;

    @SerializedName("audio_duration")
    public long e;
    public transient String h;
    public ImageModel i;

    @SerializedName("user")
    public User a = null;
    public int f = 0;
    public int g = 0;

    public d() {
        this.type = MessageType.AUDIO_CHAT;
    }

    public boolean canText() {
        return (this.a == null || (StringUtils.isEmpty(this.d) && StringUtils.isEmpty(this.c))) ? false : true;
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(long j) {
        this.e = j;
    }

    public void a(User user) {
        this.a = user;
    }

    public void a(int i) {
        this.f = i;
    }

    public void b(int i) {
        this.g = i;
    }
}
