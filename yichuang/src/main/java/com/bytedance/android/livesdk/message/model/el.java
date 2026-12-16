package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: TextEffect.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class el {

    @SerializedName("portrait")
    a a;

    @SerializedName("landscape")
    a b;

    public a a() {
        return this.a;
    }

    public a b() {
        return this.b;
    }

    /* compiled from: TextEffect.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("text")
        Text a;

        @SerializedName("text_font_size")
        int b;

        @SerializedName("background")
        ImageModel c;

        @SerializedName("start")
        long d;

        @SerializedName("duration")
        long e;

        @SerializedName("x")
        int f;

        @SerializedName("y")
        int g;

        @SerializedName("width")
        int h;

        @SerializedName("height")
        int i;

        @SerializedName("shadow_dx")
        int j;

        @SerializedName("shadow_dy")
        int k;

        @SerializedName("shadow_radius")
        int l;

        @SerializedName("shadow_color")
        String m;

        @SerializedName("stroke_color")
        String n;

        @SerializedName("stroke_width")
        int o;

        public Text a() {
            return this.a;
        }

        public int b() {
            return this.b / 100;
        }

        public ImageModel c() {
            return this.c;
        }

        public long d() {
            return this.d;
        }

        public long e() {
            return this.e;
        }

        public float f() {
            return this.f / 10000.0f;
        }

        public float g() {
            return this.g / 10000.0f;
        }

        public float h() {
            return this.h / 10000.0f;
        }

        public float i() {
            return this.i / 10000.0f;
        }

        public String j() {
            return this.m;
        }

        public float k() {
            return this.j / 100;
        }

        public float l() {
            return this.k / 100;
        }

        public float m() {
            return this.l / 100;
        }
    }
}
