package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: ImDeleteMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bg extends i {

    @SerializedName("delete_msg_ids")
    List<Long> a;

    public bg() {
        this.type = MessageType.IM_DELETE;
    }

    public List<Long> a() {
        return this.a;
    }
}
