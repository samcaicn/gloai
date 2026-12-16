package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleConsecutiveRecordInfo {
    public static final int DRAW = 3;
    public static final int LOSE = 2;
    public static final int UNDEFINED = 0;
    public static final int WIN = 1;

    @SerializedName("battle_result_type")
    public int battleResultType;

    @SerializedName("consecutive_count")
    public long consecutiveCount;
}
