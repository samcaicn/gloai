package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleMultipleMatches3 {

    @SerializedName("current_match")
    public long currentMatch;

    @SerializedName("end")
    public boolean end;

    @SerializedName("user_infos")
    public Map<String, BattleMultipleMatchesUserInfo> userInfoMap;

    @SerializedName("winner_open_id")
    public String winnerUid;
}
