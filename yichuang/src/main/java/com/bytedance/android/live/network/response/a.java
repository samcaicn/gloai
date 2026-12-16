package com.bytedance.android.live.network.response;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: BaseListResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a<T, R extends Extra> {

    @SerializedName("status_code")
    public int a;

    @SerializedName("data")
    public List<T> b;

    @SerializedName("extra")
    public R c;
    public transient RequestError d;
}
