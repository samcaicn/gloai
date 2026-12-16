package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LinkerContributeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cg extends i {

    @SerializedName("open_id")
    public String a;

    @SerializedName("union_id")
    public String b;

    @SerializedName("total_score")
    public long c;

    @SerializedName("micro_time_stamp")
    public long d;

    @SerializedName("user_contribute_list")
    public List<a> e = new ArrayList();

    @SerializedName("scene")
    public long f;

    /* compiled from: LinkerContributeMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("open_id")
        public String a;

        @SerializedName("union_id")
        public String b;

        @SerializedName("rank")
        public long c;

        @SerializedName("score")
        public long d;

        @SerializedName("nickname")
        public String e;

        @SerializedName("avatar_thumb")
        public ImageModel f;
    }

    public cg() {
        this.type = MessageType.LINKER_CONTRIBUTE_MESSAGE;
    }
}
