package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LinkerRankListResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {

    @SerializedName("ranks")
    public List<a> a = new ArrayList();

    @SerializedName("self_info")
    public a b;

    @SerializedName("currency")
    public String c;

    /* compiled from: LinkerRankListResponse.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a {

        @SerializedName("user")
        public User a;

        @SerializedName("score")
        public long b;

        @SerializedName("rank")
        public int c;

        @SerializedName("gap_description")
        public String d;
    }
}
