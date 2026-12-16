package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: ProjectDTaskInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class df extends i {
    public String a;

    @SerializedName("award_url")
    public String b = "https://s3.bytecdn.cn/ies/venus/webcast_activity/douyin/task_gift/package/index.html?web_bg_color=%2300FFFFFF&type=2";

    @SerializedName("left_task_count")
    public long c;

    @SerializedName("fallback_context")
    public String d;

    @SerializedName("icon")
    public ImageModel e;

    @SerializedName("task_begin")
    public boolean f;
    public int g;
    public long h;

    public df() {
        this.type = MessageType.DOUYIN_OFFICIAL_TASK_INFO;
    }
}
