package com.bytedance.android.livesdk.rank.model;

import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: PopularStatus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {

    @SerializedName("status")
    public int a;

    @SerializedName("prompt")
    public String b;

    @SerializedName("local_status")
    public int c;

    @SerializedName(Api.KEY_OPTIONS)
    public List<Long> d;
}
