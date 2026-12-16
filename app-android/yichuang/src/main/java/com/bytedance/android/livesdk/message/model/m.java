package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* compiled from: CNYATaskMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class m extends i {

    @SerializedName("watch_duration")
    public int a;

    @SerializedName("watch_total")
    public int b;

    @SerializedName("all_desc")
    public Map<String, String> c;

    @SerializedName("all_image")
    public Map<String, ImageModel> d;

    @SerializedName("current_round")
    public int e;

    @SerializedName("pct")
    public int f;

    @SerializedName("round_target")
    public List<Long> g;

    public m() {
        setType(MessageType.CNY_A_TASK_MESSAGE);
    }
}
