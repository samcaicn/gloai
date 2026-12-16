package com.bytedance.android.livesdk.rank.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CurrentRankListResponse {

    @SerializedName("currency")
    public String currency;

    @SerializedName("has_more")
    public boolean hasMore;
    public boolean isFake;

    @SerializedName("music_wave")
    public String musicWave;

    @SerializedName("ranks")
    public List<a> ranks;

    @SerializedName("rules_url")
    public String rulesUrl;

    @SerializedName("seats")
    public List<a> seats;

    @SerializedName("self_info")
    public i selfInfo;

    @SerializedName("total")
    public long total;

    @SerializedName("user_count_desc")
    public String userCountStr;
}
