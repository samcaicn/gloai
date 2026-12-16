package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GameExtraInfo {
    public static final int AIRDROP_KIND = 2002;
    public static final int CROWD_FUNDING_KIND = 2003;

    @SerializedName("game_id")
    public long gameId;

    @SerializedName("game_kind")
    public int gameKind;

    @SerializedName("kind")
    public int kind;

    @SerializedName("status")
    public int status;
}
