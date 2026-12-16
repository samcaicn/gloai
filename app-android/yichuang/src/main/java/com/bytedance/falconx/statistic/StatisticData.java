package com.bytedance.falconx.statistic;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StatisticData {
    public static final String ERROR_CODE_IO_ERROR = "101";
    public static final String ERROR_CODE_NOT_FOUND = "100";

    @SerializedName("common")
    public Common mCommon;

    @SerializedName("offline")
    public List<InterceptorModel> offline;
}
