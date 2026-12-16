package com.bytedance.android.livesdk.message.linker;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkmicInfoWithRtcInfoData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {

    @SerializedName("scene")
    public int a;

    @SerializedName("linked_user")
    public List<com.bytedance.android.live.liveinteract.multianchor.g.e> b;

    @SerializedName("main_anchor_linkmic_info")
    public a c;

    @SerializedName("backup_anchor_linkmic_info")
    public a d;

    @SerializedName("vendor")
    public int e;

    @SerializedName("support_update_link_type")
    public boolean f;

    @SerializedName("live_core_ext_info")
    public String g;

    @SerializedName("play_modes")
    public List<Integer> h;

    public boolean a() {
        a aVar = this.c;
        return (aVar == null || TextUtils.isEmpty(aVar.b) || TextUtils.isEmpty(this.c.a)) ? false : true;
    }
}
