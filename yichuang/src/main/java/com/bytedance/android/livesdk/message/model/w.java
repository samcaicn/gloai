package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: CommonGuideMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class w extends i {

    @SerializedName("message_type")
    public int a;

    @SerializedName("main_content")
    public Text b;

    @SerializedName("secondary_content")
    public List<a> c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("button_content")
    public Text e;

    @SerializedName("button_action_schema")
    public String f;

    @SerializedName("button_icon")
    public ImageModel g;

    @SerializedName("duration")
    public long h;

    @SerializedName("is_rounded_icon")
    public boolean i;

    /* compiled from: CommonGuideMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("type")
        public String a;

        @SerializedName("text")
        public String b;

        @SerializedName("font_color")
        public String c;

        @SerializedName("font_size")
        public int d;

        @SerializedName("weight")
        public int e;

        @SerializedName("img")
        public ImageModel f;
    }

    public w() {
        this.type = MessageType.COMMON_GUIDE;
    }
}
