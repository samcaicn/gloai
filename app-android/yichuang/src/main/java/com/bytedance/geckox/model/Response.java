package com.bytedance.geckox.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Response<T> {

    @SerializedName("data")
    public T data;

    @SerializedName("message")
    public String msg;

    @SerializedName("status")
    public int status;
}
