package com.bytedance.android.livesdk.jsbridge.methods.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class Anchor implements Serializable {

    @SerializedName("anchor_content")
    public String content;

    @SerializedName("anchor_icon")
    public a icon;

    @SerializedName("anchor_id")
    public String id;

    @SerializedName("source")
    public int source;

    @SerializedName("anchor_tag")
    public String tag;

    @SerializedName("anchor_title")
    public String title;

    @SerializedName("anchor_business_type")
    public int type;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a implements Serializable {

        @SerializedName("uri")
        protected String a;

        @SerializedName("url_list")
        protected List<String> b;

        @SerializedName("width")
        private int c;

        @SerializedName("height")
        private int d;

        @SerializedName("url_key")
        private String e;

        @SerializedName("data_size")
        private long f;

        @SerializedName("file_hash")
        private String g;
    }
}
