package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkerUpdateLinkTypeReplyContent {
    public static final int UPDATE_LINK_TYPE_REPLY_AGREE = 1;
    public static final int UPDATE_LINK_TYPE_REPLY_REJECT = 2;

    @SerializedName("from_open_id")
    public String fromOpenId;

    @SerializedName("reply_prompts")
    public String prompts;

    @SerializedName("reply_type")
    public int replyType;

    @SerializedName("to_open_id")
    public String toOpenId;
}
