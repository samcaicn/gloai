package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livehostapi.business.IHostShare;
import com.google.gson.annotations.SerializedName;

/* compiled from: StreamControlInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class am {

    @SerializedName("control_params")
    private String a;

    /* compiled from: StreamControlInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("type")
        public String a;

        @SerializedName(IHostShare.ShareType.COMMAND)
        public String b;

        @SerializedName("params")
        public String c;

        @SerializedName("filter_required")
        public boolean d;

        @SerializedName("filter_rule_id")
        public long e;

        @SerializedName("extra")
        public String f;

        @SerializedName("random")
        public long g;
    }

    public String a() {
        return this.a;
    }
}
