package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.Lists;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: WebcastEnterMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ex extends i {

    @SerializedName("user")
    public User a;

    @SerializedName("enter_effect_config")
    public a b;

    @SerializedName("background_image")
    public ImageModel c;

    @SerializedName("anchor_display_text")
    public Text d;

    public ex() {
        this.type = MessageType.ENTER;
    }

    public a a() {
        return this.b;
    }

    public ImageModel b() {
        return this.c;
    }

    public Text c() {
        Text text;
        return (!currUserIsAnchor() || (text = this.d) == null) ? getBaseMessage().displayText : text;
    }

    /* compiled from: WebcastEnterMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("type")
        int a;

        @SerializedName("icon")
        ImageModel b;

        @SerializedName("text")
        Text c;

        @SerializedName("avatar_pos")
        int d;

        @SerializedName("text_icon")
        ImageModel e;

        @SerializedName("stay_time")
        int f;

        @SerializedName("anim_asset_id")
        long g;

        @SerializedName("center_anim_asset_id")
        long h;

        @SerializedName("badge")
        ImageModel i;

        @SerializedName("text_icon_overlay")
        ImageModel j;

        @SerializedName("animated_badge")
        ImageModel k;

        @SerializedName("has_sweep_light")
        boolean l;

        @SerializedName("dynamic_image")
        ImageModel m;

        @SerializedName("extra")
        Map<String, String> n;

        public int a() {
            return this.f;
        }

        public int b() {
            return this.d;
        }

        public int getType() {
            return this.a;
        }

        public ImageModel c() {
            return this.b;
        }

        public Text d() {
            return this.c;
        }

        public ImageModel e() {
            return this.e;
        }

        public long f() {
            return this.g;
        }

        public long g() {
            return this.h;
        }

        public ImageModel h() {
            return this.j;
        }

        public ImageModel i() {
            ImageModel imageModel = this.k;
            if (imageModel != null && !Lists.isEmpty(imageModel.getUrls())) {
                return this.k;
            }
            return this.i;
        }

        public ImageModel j() {
            return this.m;
        }

        public Map<String, String> k() {
            return this.n;
        }
    }

    public boolean canText() {
        return this.a != null;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
