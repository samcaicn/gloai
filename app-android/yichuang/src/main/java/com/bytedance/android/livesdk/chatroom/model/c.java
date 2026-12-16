package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.liveinteract.videotalk.DiffCallBack;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: ApplyResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {

    @SerializedName("linkmic_id")
    public int a;

    @SerializedName("prompts")
    public String b;

    @SerializedName("vendor")
    public int c;

    @SerializedName("linkmic_id_str")
    public String d;

    @SerializedName("auto_join")
    public Boolean e;

    @SerializedName("waiting_list_offset")
    public long f;

    @SerializedName("auto_join_full")
    public boolean g;

    @SerializedName(DiffCallBack.PAYLOAD_KEY_SILENCE_STATUS)
    public int h;

    @SerializedName("fast_match_display_text")
    public Text i;

    @SerializedName("link_type")
    public int j;
}
