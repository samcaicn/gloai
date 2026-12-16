package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkmicInfo {

    @SerializedName("joinable")
    public boolean isJoinable;

    @SerializedName("access_key")
    public String mAccessKey;

    @SerializedName("rtc_app_id")
    public String mAppId;

    @SerializedName("rtc_app_sign")
    public String mAppSign;

    @SerializedName("confluence_type")
    public int mConfluenceType;

    @SerializedName("link_mic_id")
    public long mInteractId;

    @SerializedName("linkmic_id_str")
    public String mInteractIdStr;

    @SerializedName("rtc_ext_info")
    public String mRtcInfo;

    @SerializedName("vendor")
    public int mVendor;
}
