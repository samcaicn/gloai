package com.bytedance.android.live.base.model.feed;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* compiled from: FeedExtra.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends Extra {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("cost")
    public long f2192a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("rank_round_banner")
    public com.bytedance.android.live.base.model.b_.c f2193b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("unread_extra")
    public String f2194c;
    transient C0076a d;

    @SerializedName("max_time")
    public long e;

    @SerializedName("req_id")
    public String f;

    @SerializedName("banner")
    public com.bytedance.android.live.base.model.b_.b g;

    @SerializedName("total")
    public int h;

    @SerializedName("log_pb")
    private JsonObject i;

    /* compiled from: FeedExtra.java */
    /* renamed from: com.bytedance.android.live.base.model.feed.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class C0076a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("impr_id")
        public String f2195a;
    }

    public JsonObject a() {
        if (this.d != null) {
            JsonObject asJsonObject = GsonHelper.get().toJsonTree(this.d).getAsJsonObject();
            this.i = asJsonObject;
            this.d = null;
            return asJsonObject;
        }
        return this.i;
    }
}
