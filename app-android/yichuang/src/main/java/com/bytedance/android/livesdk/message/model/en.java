package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: ToolBarControlMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class en extends i {

    @SerializedName("component_type")
    public int a;

    @SerializedName("event_type")
    public int b;

    @SerializedName("op_type")
    public int c;

    @SerializedName("text")
    public String d;

    @SerializedName("icon")
    public ImageModel e;

    @SerializedName("schema_url")
    public String f;

    @SerializedName("extra")
    public String g;

    @SerializedName("group_id")
    public int h;

    @SerializedName("show_type")
    public int i = 0;

    public en() {
        this.type = MessageType.TOOLBAR_CONTROL_MESSAGE;
    }
}
