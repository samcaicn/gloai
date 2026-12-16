package com.bytedance.android.live.network.response;

import com.google.gson.annotations.SerializedName;

/* compiled from: StartLiveResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e<T> {

    @SerializedName("status_code")
    public int a;

    @SerializedName("data")
    public T b;

    @SerializedName("extra")
    public Object c;
    public transient RequestError d;
}
