package com.bytedance.android.live.network.response;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;

/* compiled from: BaseResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b<T, R extends Extra> {

    @SerializedName("data")
    public T data;
    public transient RequestError error;

    @SerializedName("extra")
    public R extra;
    public String logId;

    @SerializedName("status_code")
    public int statusCode;
}
