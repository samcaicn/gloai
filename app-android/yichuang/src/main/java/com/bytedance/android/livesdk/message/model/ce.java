package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkOChannelMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ce extends i {

    @SerializedName("message_type")
    public long a;

    @SerializedName("show_3_hours_before_start_content")
    public d b;

    @SerializedName("show_10_secs_before_start_content")
    public c c;

    @SerializedName("kick_out_guest_content")
    public b d;

    @SerializedName("host_modify_content")
    public a e;

    /* compiled from: LinkOChannelMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("host_open_ids")
        public List<String> a;
    }

    /* compiled from: LinkOChannelMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {

        @SerializedName("kick_out_open_id")
        public String a;

        @SerializedName("toast_msg")
        public String b;
    }

    /* compiled from: LinkOChannelMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c {
    }

    /* compiled from: LinkOChannelMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d {

        @SerializedName("toast_msg")
        public String a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ce() {
        this.type = MessageType.OFFICIAL_CHANNEL_MESSAGE;
    }
}
