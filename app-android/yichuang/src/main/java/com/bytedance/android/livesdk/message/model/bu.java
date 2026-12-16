package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkMicBattlePunishMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bu extends i {

    @SerializedName("message_type")
    public int a;

    @SerializedName("punish_effect_list")
    public List<com.bytedance.android.livesdk.chatroom.model.interact.l> b;

    @SerializedName("prompts")
    public String c;

    @SerializedName("mvp")
    public User d;

    @SerializedName("medicine_count")
    public int e;

    @SerializedName("target_effect")
    public com.bytedance.android.livesdk.chatroom.model.interact.l f;

    @SerializedName("start_time")
    public long g;

    @SerializedName("target_user")
    public User h;

    @SerializedName("speedy_gift_id")
    public long i;

    @SerializedName("duration")
    public long j;

    @SerializedName("channel_id")
    public long k;

    @SerializedName("battle_id")
    public long l;

    public bu() {
        this.type = MessageType.LINK_MIC_BATTLE_PUNISH;
    }
}
