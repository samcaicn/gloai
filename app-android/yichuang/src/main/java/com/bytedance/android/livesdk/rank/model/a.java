package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CurrentRankItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {

    @SerializedName("user")
    public User b;

    @SerializedName("score")
    public long c;

    @SerializedName("rank")
    public int d;

    @SerializedName("gap_description")
    public String e;

    @SerializedName("delta")
    public long f;
    private transient boolean h;
    public Map<String, Object> a = new HashMap();

    @SerializedName("is_hidden")
    public boolean g = false;
    private boolean i = false;

    public void a(boolean z) {
        this.h = z;
    }

    public User a() {
        return this.b;
    }

    public long b() {
        return this.c;
    }

    public String toString() {
        return "CurrentRankItem{user=" + this.b + ", fanTicketCount=" + this.c + ", rank=" + this.d + ", description='" + this.e + "', delta=" + this.f + ", isHidden=" + this.g + ", isTopFans=" + this.h + ", isAnchorTop=" + this.i + '}';
    }
}
