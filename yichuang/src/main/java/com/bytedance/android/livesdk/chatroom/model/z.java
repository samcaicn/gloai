package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LiveEndPageBanner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class z {

    @SerializedName("container_url")
    private String a;

    @SerializedName("banner_list")
    private List<a> b;

    public List<a> a() {
        return this.b;
    }

    /* compiled from: LiveEndPageBanner.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("action_type")
        private int a;

        @SerializedName("banner_type")
        private int b;

        @SerializedName("color")
        private String c;

        @SerializedName("id")
        private long d;

        @SerializedName("priority")
        private int e;

        @SerializedName("schema_url")
        private String f;

        @SerializedName("text")
        private String g;

        @SerializedName(IHostAction.BUNDLE_TITLE)
        private String h;

        public String a() {
            return this.f;
        }

        public String b() {
            return this.h;
        }

        public String c() {
            return this.c;
        }
    }
}
