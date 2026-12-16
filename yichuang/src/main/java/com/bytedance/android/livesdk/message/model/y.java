package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: CommonToastMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class y extends i {

    @SerializedName("discardable")
    public boolean a;

    @SerializedName("immediate")
    public boolean b;

    @SerializedName("duration")
    public int c;

    @SerializedName("background_color_start")
    public String d = "#ff9d5c";

    @SerializedName("background_color_end")
    public String e = "#ff9d5c";

    @SerializedName("text_color")
    public String f = "#ffffff";

    @SerializedName("position")
    public int g = 1;

    @SerializedName("top_img")
    public ImageModel h;

    @SerializedName("top_img_width")
    public int i;

    @SerializedName("top_img_height")
    public int j;

    @SerializedName("show_mongolia_layer")
    public boolean k;

    public y() {
        this.type = MessageType.COMMON_TOAST;
    }
}
