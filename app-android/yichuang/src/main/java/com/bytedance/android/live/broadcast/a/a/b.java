package com.bytedance.android.live.broadcast.a.a;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: RoomCreateInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("cover")
    public ImageModel f2299a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("cover_audit_status")
    public long f2300b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("title")
    public String f2301c;

    @SerializedName("go_live_prompt")
    public String d;

    @SerializedName("live_scenario")
    public com.bytedance.android.live.broadcast.a.a.a e;

    @SerializedName("never_go_live_flag")
    public int f;

    @SerializedName("anchor_prompt_type")
    public int g;

    @SerializedName("block_prompt")
    public String h;

    @SerializedName("block_schema_locale")
    public String i;

    @SerializedName("un_block_time")
    public long j;

    @SerializedName("auto_un_block_prompts")
    public String k;

    @SerializedName("block_status")
    public int l;

    @SerializedName("auto_cover")
    public long m;

    @SerializedName("anchor_fans_info")
    public a n;

    @SerializedName("trial_live_info")
    public e o;

    @SerializedName("push_stream_info")
    public d p;

    @SerializedName("anchor_info_bar_data")
    public C0079b q;

    @SerializedName("mobile_game_tab")
    public c r;

    @SerializedName("new_anchor_flag")
    public int s;

    /* compiled from: RoomCreateInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("online_fans_count")
        public int f2302a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("online_friend_count")
        public int f2303b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("living_friend_count")
        public int f2304c;

        @SerializedName("avatar_type")
        public int d;

        @SerializedName("avatars")
        public List<ImageModel> e;
    }

    /* compiled from: RoomCreateInfo.java */
    /* renamed from: com.bytedance.android.live.broadcast.a.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class C0079b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("icon")
        public ImageModel f2305a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("title")
        public String f2306b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("jump_text")
        public String f2307c;

        @SerializedName("url")
        public String d;
    }

    /* compiled from: RoomCreateInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("is_mobile_game_anchor")
        public boolean f2308a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("nickname")
        public String f2309b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("is_accepted")
        public boolean f2310c;

        @SerializedName("schema")
        public String d;
    }

    /* compiled from: RoomCreateInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("default_resolution_key")
        public String f2311a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("resolutions")
        public List<a> f2312b;

        /* compiled from: RoomCreateInfo.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            @SerializedName("text")
            public String f2313a;

            /* renamed from: b, reason: collision with root package name */
            @SerializedName("key")
            public String f2314b;
        }
    }

    /* compiled from: RoomCreateInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("enable_trial_live")
        public boolean f2315a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("total_times")
        public int f2316b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("current_times")
        public int f2317c;

        @SerializedName("remain_times")
        public int d;

        @SerializedName("prompts")
        public String e;
    }
}
