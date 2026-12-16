package com.bytedance.android.live.liveinteract.multianchor.g;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.google.gson.annotations.SerializedName;

/* compiled from: AnchorLinkUser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e implements h.c {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("user")
    public User f5656a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("linkmic_id")
    public long f5657b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("linkmic_id_str")
    public String f5658c;

    @SerializedName("link_status")
    public int d;

    @SerializedName("link_type")
    public int e;

    @SerializedName("user_position")
    public int f;

    @SerializedName("silence_status")
    public int g;

    @SerializedName("modify_time")
    public long h;

    @SerializedName("linker_id")
    public long i;

    @SerializedName("role_type")
    public int j;

    @SerializedName("mc_status")
    public int k;

    @SerializedName("is_background")
    public int l;
    public transient int m;
    public transient MatchEffect n;
    public transient CityEffect o;
    public transient boolean p;
    public transient boolean q;

    @SerializedName("extra")
    public String r;

    @SerializedName("content")
    public h s;
    public i t;

    public User a() {
        return this.f5656a;
    }

    public String b() {
        if (TextUtils.isEmpty(this.f5658c)) {
            return String.valueOf(this.f5657b);
        }
        return this.f5658c;
    }

    public int c() {
        h hVar = this.s;
        if (hVar == null || hVar.f5668b == null) {
            return 0;
        }
        return this.s.f5668b.f5678c;
    }
}
