package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SpliceLabel {

    @SerializedName("background_color")
    public String background_color;

    @SerializedName("background_image")
    public ImageModel background_image;

    @SerializedName("icon_image")
    public ImageModel icon_image;

    @SerializedName(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    public String text;

    @SerializedName("text_color")
    public String text_color;
}
