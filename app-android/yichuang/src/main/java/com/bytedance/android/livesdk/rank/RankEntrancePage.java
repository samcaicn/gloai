package com.bytedance.android.livesdk.rank;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.StreamTrafficObservable;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RankEntrancePage {
    public static final int DefaultContent = 0;
    public static final int GapContent = 2;
    public static final int RankContent = 1;

    @SerializedName("jump_rank_type")
    public int rankType = 0;

    @SerializedName("content")
    public String content = "";

    @SerializedName(StreamTrafficObservable.STREAM_CONTENTTYPE)
    public int contentType = 0;

    public int getRankType() {
        return this.rankType;
    }

    public void setRankType(int i) {
        this.rankType = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String toString() {
        return "RankEntrancePage{rankType=" + this.rankType + ", content='" + this.content + "', contentType='" + this.contentType + "'}";
    }
}
