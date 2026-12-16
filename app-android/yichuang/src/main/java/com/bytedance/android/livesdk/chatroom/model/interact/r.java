package com.bytedance.android.livesdk.chatroom.model.interact;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: SwitchSceneResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r {

    @SerializedName("rtc_ext_info")
    public String a;

    @SerializedName("live_core_ext_info")
    public String b;

    @SerializedName("max_mc_num")
    public int c = 1;

    @SerializedName("play_modes")
    public List<Integer> d;

    @SerializedName("linked_users")
    public List<com.bytedance.android.live.liveinteract.multianchor.g.e> e;
}
