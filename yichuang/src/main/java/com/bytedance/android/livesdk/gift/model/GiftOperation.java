package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftOperation {
    public static final int OPERATION_TYPE_PANEL = 1;
    public static final int OPERATION_TYPE_TAB = 0;

    @SerializedName("event_name")
    public String eventName;

    @SerializedName("left_image")
    public ImageModel leftImage;

    @SerializedName("right_image")
    public ImageModel rightImage;

    @SerializedName("scheme_url")
    public String schemeUrl;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    public String title;

    @SerializedName("title_color")
    public String titleColor;

    @SerializedName("title_size")
    public int titleSize;
}
