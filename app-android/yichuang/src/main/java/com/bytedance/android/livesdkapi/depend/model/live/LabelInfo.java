package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LabelInfo {

    @SerializedName("display_type")
    public int displayType;

    @SerializedName("label_type")
    public int labelType;

    @SerializedName("splice_label")
    public SpliceLabel spliceabel;

    @SerializedName("whole_label")
    public ImageModel wholeLabel;
}
