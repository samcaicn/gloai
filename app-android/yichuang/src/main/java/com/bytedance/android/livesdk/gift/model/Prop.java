package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class Prop {
    public static final int CNY_PROP_SEND_COUNT = 10;
    public static final long PROP_TYPE_PERIOD_CARD = 9;
    public static final long PROP_TYPE_POPULAR_CARD = 4;

    @SerializedName("banner")
    public BannerInRoom banner;

    @SerializedName("count")
    public int count;

    @SerializedName("description")
    public String description;

    @SerializedName("diamond")
    public int diamond;

    @SerializedName("diamond_icon")
    public ImageModel diamondLabel;

    @SerializedName("gift")
    public c gift = new c();

    @SerializedName("guide_url")
    public String guideUrl;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("prop_def_id")
    public long id;

    @SerializedName("is_aweme_free_gift")
    public int isAwemeFreeGift;

    @SerializedName("label_icon")
    public ImageModel labelIcon;

    @SerializedName("manual")
    public String manual;

    @SerializedName("name")
    public String name;

    @SerializedName("next_expire")
    public long nextExpire;
    private long nowTimeDiff;

    @SerializedName("primary_effect_id")
    public int primaryEffectId;

    @SerializedName("prop_def_type")
    public long propType;

    @SerializedName("reddot_tip")
    public boolean reddotTip;

    @SerializedName("scheme_url")
    public String schemeUrl;

    public static Prop newInstance(Prop prop) {
        Prop prop2 = new Prop();
        if (prop == null) {
            return prop2;
        }
        prop2.primaryEffectId = prop.primaryEffectId;
        prop2.nextExpire = prop.nextExpire;
        prop2.description = prop.description;
        prop2.id = prop.id;
        prop2.manual = prop.manual;
        prop2.guideUrl = prop.guideUrl;
        prop2.diamond = prop.diamond;
        prop2.reddotTip = prop.reddotTip;
        prop2.icon = prop.icon;
        prop2.count = prop.count;
        prop2.name = prop.name;
        prop2.gift = prop.gift;
        prop2.labelIcon = prop.labelIcon;
        prop2.diamondLabel = prop.diamondLabel;
        prop2.isAwemeFreeGift = prop.isAwemeFreeGift;
        prop2.nowTimeDiff = prop.nowTimeDiff;
        prop2.schemeUrl = prop.schemeUrl;
        return prop2;
    }

    public long getNowTimeDiff() {
        return this.nowTimeDiff;
    }

    public void setNowTimeDiff(long j) {
        this.nowTimeDiff = j;
    }
}
