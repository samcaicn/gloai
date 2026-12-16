package com.bytedance.android.livesdk.chatroom.model.interact;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkInitResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {

    @SerializedName("access_key")
    public String a;

    @SerializedName("linkmic_id")
    public int b;

    @SerializedName("vendor")
    public int c;

    @SerializedName("app_id")
    public String d;

    @SerializedName("app_sign")
    public String e;

    @SerializedName("linkmic_id_str")
    public String f;

    @SerializedName("rival_linkmic_id")
    public long g;

    @SerializedName("rival_linkmic_id_str")
    public String h;

    @SerializedName("rtc_ext_info")
    public String i = "";

    @SerializedName("live_core_ext_info")
    public String j = "";

    @SerializedName("support_update_link_type")
    public boolean k;

    @SerializedName("play_modes")
    public List<Integer> l;
}
