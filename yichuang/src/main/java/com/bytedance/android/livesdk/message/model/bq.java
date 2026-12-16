package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinkMicBattleInviteMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bq extends i {

    @SerializedName("invite_type")
    public int a;

    @SerializedName("channel_id")
    public long b;

    public bq() {
        this.type = MessageType.LINK_MIC_BATTLE_INVITE;
    }

    /* compiled from: LinkMicBattleInviteMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        BattleInviteType_Unknown,
        BattleInviteType_Again,
        BattleInviteType_MultipleMatches3;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }
}
