package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleTask;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinkBattleNotifyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bl extends i {

    @SerializedName("content")
    public String a;

    @SerializedName("notify_type")
    public int b;

    @SerializedName("battle_task")
    public BattleTask c;

    @SerializedName("continue_seconds")
    public long d;

    /* compiled from: LinkBattleNotifyMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        TypeUndefined,
        TypeStarActivity;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public bl() {
        this.type = MessageType.LINK_BATTLE_NOTIFY;
    }
}
