package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: BannerInRoomCollection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i {

    @SerializedName("bottom_right")
    a a;

    @SerializedName("top_right")
    a b;

    @SerializedName("gift_panel")
    a c;

    @SerializedName("middle")
    a d;

    @SerializedName("activity_top_right")
    a e;

    @SerializedName("top_left")
    a f;

    @SerializedName("live_scene")
    a g;

    @SerializedName("retain_consult")
    a h;

    public a a() {
        return this.d;
    }

    public a b() {
        return this.a;
    }

    public a c() {
        return this.b;
    }

    public a d() {
        return this.e;
    }

    public a e() {
        return this.f;
    }

    public a f() {
        return this.g;
    }

    public a g() {
        return this.h;
    }

    /* compiled from: BannerInRoomCollection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("container_url")
        String a;

        @SerializedName("lynx_container_url")
        public String b;

        @SerializedName("banner_list")
        List<BannerInRoom> c;

        @SerializedName("animation_image")
        ImageModel d;

        @SerializedName("collapse")
        public h e;

        @SerializedName("container_height")
        public int f;

        @SerializedName("container_width")
        public int g;

        @SerializedName("container_type")
        int h;

        public String a() {
            return this.a;
        }

        public List<BannerInRoom> b() {
            return this.c;
        }

        public ImageModel c() {
            return this.d;
        }

        public boolean d() {
            return this.h == 1;
        }
    }
}
