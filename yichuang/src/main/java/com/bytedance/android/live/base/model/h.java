package com.bytedance.android.live.base.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: ShortTouchInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("short_touch_url")
    public String f2205a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("short_touch_fallback_url")
    public String f2206b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("container_type")
    public int f2207c;

    @SerializedName("width")
    public int d;

    @SerializedName("height")
    public int e;

    @SerializedName("img_url")
    public String f;

    @SerializedName("img_layers")
    public a g;

    @SerializedName("jump_schema")
    public String h;

    @SerializedName("show_animation")
    public int i;

    @SerializedName("animation_type")
    public int j;

    @SerializedName("sub_item_list")
    public List<String> k;

    @SerializedName("animation_quota")
    public int l;
    public boolean m = true;

    /* compiled from: ShortTouchInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("layers")
        public List<C0077a> f2208a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("base_width")
        public int f2209b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("base_height")
        public int f2210c;

        /* compiled from: ShortTouchInfo.java */
        /* renamed from: com.bytedance.android.live.base.model.h$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0077a {

            /* renamed from: a, reason: collision with root package name */
            @SerializedName("url")
            public String f2211a = "";

            /* renamed from: b, reason: collision with root package name */
            @SerializedName("x")
            public int f2212b;

            /* renamed from: c, reason: collision with root package name */
            @SerializedName("y")
            public int f2213c;

            @SerializedName("width")
            public int d;

            @SerializedName("height")
            public int e;

            @SerializedName("radius")
            public int f;
        }
    }
}
