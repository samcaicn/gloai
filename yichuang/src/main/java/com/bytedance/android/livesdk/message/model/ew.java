package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.GameExtraInfo;
import com.google.gson.annotations.SerializedName;

/* compiled from: WGameXStatusUpdateMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ew extends i {
    public boolean a = false;

    @SerializedName("anchor_id")
    public long b;

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    public long c;

    @SerializedName("game_id")
    public long d;

    @SerializedName("game_kind")
    public int e;

    @SerializedName("round_id")
    public long f;

    @SerializedName("event_time")
    public int g;

    @SerializedName("present_msg_type")
    public int h;

    @SerializedName("config_extra")
    public String i;

    @SerializedName("play_kind")
    public long j;

    @SerializedName("switch_id")
    public long k;

    public ew() {
        this.type = MessageType.GAME_UPDATE_PRESENT_MESSAGE;
    }

    public static ew a(GameExtraInfo gameExtraInfo) {
        ew ewVar = new ew();
        ewVar.h = gameExtraInfo.status;
        ewVar.d = gameExtraInfo.gameId;
        ewVar.e = gameExtraInfo.gameKind;
        ewVar.a = true;
        ewVar.j = gameExtraInfo.kind;
        return ewVar;
    }
}
