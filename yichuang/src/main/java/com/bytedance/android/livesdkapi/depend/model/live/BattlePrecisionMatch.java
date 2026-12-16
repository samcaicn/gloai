package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattlePrecisionMatch {

    @SerializedName("match_reason")
    public String matchReason;

    @SerializedName("matchers")
    public List<BattlePrecisionMatcher> matcherList;

    @SerializedName("precision_match_id")
    public long precisionMatchId;

    @SerializedName("sponsor_open_id")
    public String sponsorId;

    @SerializedName("wait_seconds")
    public long waitSeconds;
}
