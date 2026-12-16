package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: AnchorTaskMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends i {

    @SerializedName("task_records")
    public List<Object> a;

    @SerializedName("action")
    public int b = 0;

    public b() {
        this.type = MessageType.ANCHOR_TASK_MESSAGE;
    }
}
