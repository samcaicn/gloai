package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkMicGuideMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bz extends i {

    @SerializedName("anchor_info")
    public a a;

    @SerializedName("cue_threshold")
    public int b;

    @SerializedName("guideline_type")
    public long c;
    public c d;

    /* compiled from: LinkMicGuideMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("infoList")
        public List<b> a;
    }

    /* compiled from: LinkMicGuideMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {

        @SerializedName("content")
        public String a;

        @SerializedName("icon")
        public ImageModel b;
    }

    /* compiled from: LinkMicGuideMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c {

        @SerializedName(IHostAction.BUNDLE_TITLE)
        public String a;

        @SerializedName("subtitle")
        public String b;
    }

    public bz() {
        this.type = MessageType.LINK_MIC_GUIDE_MESSAGE;
    }
}
