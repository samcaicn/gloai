package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveToolbarData {

    @SerializedName("landscape_up_right")
    public List<ToolbarComponentData> landscapeUpRight;

    @SerializedName("max_entrance_cnt")
    public int maxCount;

    @SerializedName("more_panel")
    public List<ToolbarComponentData> morePanelDataList;

    @SerializedName("entrance_list")
    public List<ToolbarComponentData> toolbarDataList;
}
