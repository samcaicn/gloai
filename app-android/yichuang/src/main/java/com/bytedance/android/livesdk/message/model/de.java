package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: ProjectDModifyH5Message.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class de extends i {

    @SerializedName("top_left")
    public String a;

    @SerializedName("buttom_right")
    public String b;

    public de() {
        this.type = MessageType.D_H5_MESSAGE;
    }
}
