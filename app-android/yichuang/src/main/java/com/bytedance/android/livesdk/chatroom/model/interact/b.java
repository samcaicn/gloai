package com.bytedance.android.livesdk.chatroom.model.interact;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AudienceSetting.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {

    @SerializedName("is_turn_on")
    public int a;

    @SerializedName("big_party_accept_need_verified")
    public boolean b;

    @SerializedName("big_party_only_accept_follower_apply")
    public boolean c;

    @SerializedName("settings")
    public List<com.bytedance.android.livesdk.chatroom.g_.a_.r> d = new ArrayList();

    @SerializedName("intimate_chat_only_accept_follower_apply")
    public boolean e;

    @SerializedName("intimate_chat_only_join_through_invitation")
    public boolean f;

    @SerializedName("intimate_chat_accept_need_verified")
    public boolean g;

    @SerializedName("audio_chat_accept_need_verified")
    public boolean h;

    @SerializedName("audio_chat_only_accept_follower_apply")
    public boolean i;

    public String toString() {
        return "AudienceSetting{isTurnOn=" + this.a + ", videoTalkAcceptNeedVerify=" + this.b + ", videoTalkOnlyAcceptFollower=" + this.c + ", intimateOnlyAcceptFollower=" + this.e + ", intimateOnlyJoinByInvitation=" + this.f + ", intimateAcceptNeedVerify=" + this.g + ", audioChatAcceptNeedVerify=" + this.h + ", audioChatOnlyAcceptFollower=" + this.i + ", settings=" + a() + '}';
    }

    private String a() {
        List<com.bytedance.android.livesdk.chatroom.g_.a_.r> list = this.d;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("{");
        Iterator<com.bytedance.android.livesdk.chatroom.g_.a_.r> it = this.d.iterator();
        while (it.hasNext()) {
            sb.append(((com.bytedance.android.livesdk.chatroom.g_.a_.r) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.g_.a_.r.class, "com.byted.broadcast.lite")).toString());
            sb.append(";");
        }
        sb.append("}");
        return sb.toString();
    }
}
