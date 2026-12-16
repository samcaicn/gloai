package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.broadcast.StampInfoExtra;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class StampMessageInfo {

    @SerializedName("extra")
    public StampInfoExtra extra;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("thumbnail")
    public ImageModel thumbnail;

    @SerializedName("type")
    public int type = 0;

    @SerializedName("id")
    public String id = "";

    @SerializedName(IHostAction.BUNDLE_TITLE)
    public String title = "";

    @SerializedName("open_url")
    public String openUrl = "";

    @SerializedName("web_url")
    public String webUrl = "";

    @SerializedName("description")
    public String description = "";

    @SerializedName("status")
    public int status = 0;
}
