package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ToolbarComponentData {

    @SerializedName("extra")
    public String extraData;

    @SerializedName("group_id")
    public int groupId;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    public String name;

    @SerializedName("schema_url")
    public String scheme;

    @SerializedName("component_type")
    public int id = 0;

    @SerializedName("op_type")
    public int operate = 0;

    @SerializedName("show_type")
    public int showType = 0;

    @SerializedName("data_status")
    public long dataStatus = 0;
}
