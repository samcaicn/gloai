package com.bytedance.android.livesdk.config;

import com.byted.broadcast.lite.R;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveRandomPkTitleConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ap {
    public static int a = 30;

    @SerializedName("except_time_title")
    public String b = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_title_waiting, "string", "ttlive_pk_random_title_waiting"));

    @SerializedName("except_time_subTitle")
    public String c = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_subtitle_waiting, "string", "ttlive_pk_random_subtitle_waiting"));

    @SerializedName("unexcept_time_title")
    public String d = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_title_waited, "string", "ttlive_pk_random_title_waited"));

    @SerializedName("unexcept_time_subTitle")
    public String e = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_subtitle_waited, "string", "ttlive_pk_random_subtitle_waited"));

    @SerializedName("plus_30_second_tips")
    public String f = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_pop_1, "string", "ttlive_pk_random_pop_1"));

    @SerializedName("less_30_second_tips")
    public String g = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_pop_2, "string", "ttlive_pk_random_pop_2"));

    @SerializedName("zero_second_tips")
    public String h = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_pop_3, "string", "ttlive_pk_random_pop_3"));
}
