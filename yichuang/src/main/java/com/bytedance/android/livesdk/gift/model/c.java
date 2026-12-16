package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Gift.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {

    @SerializedName("noble_level")
    long A;

    @SerializedName("item_type")
    int B;

    @SerializedName("scheme_url")
    String C;

    @SerializedName("gift_operation")
    GiftOperation D;

    @SerializedName("event_name")
    String E;

    @SerializedName("for_portal")
    boolean F;

    @SerializedName("business_text")
    String G;

    @SerializedName("cny_gift")
    boolean H;

    @SerializedName("vip_level")
    long I;

    @SerializedName("is_gray")
    boolean J;

    @SerializedName("gray_scheme_url")
    String K;

    @SerializedName("gift_banner")
    GiftBanner L;

    @SerializedName("banner_scheme_url")
    String M;

    @SerializedName("req_extra_type")
    int O;

    @SerializedName("gift_offline_time")
    public long Q;

    @SerializedName("dynamic_img_for_selected")
    ImageModel V;

    @SerializedName("top_right_avatar")
    ImageModel W;

    @SerializedName("top_bar_text")
    String Z;

    @SerializedName("name")
    String a;

    @SerializedName("image")
    ImageModel b;

    @SerializedName("describe")
    String c;

    @SerializedName("id")
    long d;

    @SerializedName("type")
    int e;

    @SerializedName("diamond_count")
    int f;

    @SerializedName("combo")
    boolean g;

    @SerializedName("doodle")
    boolean i;

    @SerializedName("duration")
    int j;

    @SerializedName("for_linkmic")
    boolean k;

    @SerializedName("action_type")
    int n;

    @SerializedName("watermelon_seeds")
    int o;

    @SerializedName("gift_label_icon")
    ImageModel p;

    @SerializedName("is_displayed_on_panel")
    boolean q;

    @SerializedName("special_effects")
    Map<String, Long> r;

    @SerializedName("primary_effect_id")
    long s;

    @SerializedName("manual")
    String t;

    @SerializedName("guide_url")
    String u;

    @SerializedName("gold_effect")
    String v;

    @SerializedName("golden_beans")
    long w;

    @SerializedName("honor_level")
    long x;

    @SerializedName("for_fansclub")
    boolean y;

    @SerializedName("fansclub_info")
    h z;

    @SerializedName("subs")
    List<Object> h = new ArrayList();

    @SerializedName("nameColor")
    int l = -1;

    @SerializedName("describeColor")
    int m = -1711276033;

    @SerializedName("trigger_words")
    List<String> N = new ArrayList();

    @SerializedName("gift_tip")
    public GiftTip P = new GiftTip();
    public long R = 0;

    @SerializedName("need_sweep_light_count")
    int S = 0;
    boolean T = false;

    @SerializedName("gift_preview_info")
    GiftPreviewInfo U = new GiftPreviewInfo();
    Text X = null;

    @SerializedName("asset_ids")
    List<Long> Y = new ArrayList();

    /* compiled from: Gift.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        ANCHOR,
        GUEST,
        OTHER_ANCHORS,
        OFFICIAL_GUEST;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public String a() {
        return this.a;
    }

    public ImageModel b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    @SerializedName("id")
    public void a(long j) {
        this.d = j;
    }

    public int getType() {
        return this.e;
    }

    public int e() {
        return this.f;
    }

    public boolean f() {
        return this.g;
    }

    public boolean g() {
        return this.g && this.e != 12;
    }

    public boolean h() {
        return this.g && this.e != 12;
    }

    public boolean i() {
        int i = this.e;
        return i == 2 || i == 4 || i == 8;
    }

    public boolean j() {
        return this.i;
    }

    @SerializedName("doodle")
    public void a(boolean z) {
        this.i = z;
    }

    public boolean k() {
        return this.k;
    }

    public int l() {
        return this.l;
    }

    public int m() {
        return this.m;
    }

    public ImageModel n() {
        return this.p;
    }

    public int o() {
        return this.o;
    }

    public boolean p() {
        return this.q;
    }

    public long q() {
        return this.s;
    }

    public Map<String, Long> r() {
        return this.r;
    }

    public String s() {
        return this.t;
    }

    public String t() {
        return this.u;
    }

    public long u() {
        return this.w;
    }

    public long v() {
        return this.x;
    }

    public boolean w() {
        return this.x > 0;
    }

    public boolean x() {
        return this.y;
    }

    public h y() {
        return this.z;
    }

    public long z() {
        return this.A;
    }

    public boolean A() {
        return this.A > 0;
    }

    public int B() {
        return this.B;
    }

    public String C() {
        return this.C;
    }

    public GiftOperation D() {
        return this.D;
    }

    public boolean E() {
        return this.F;
    }

    public boolean F() {
        return this.H;
    }

    public boolean G() {
        return this.J;
    }

    public String H() {
        return this.K;
    }

    public void a(GiftBanner giftBanner) {
        this.L = giftBanner;
    }

    public GiftBanner I() {
        return this.L;
    }

    public String J() {
        return this.M;
    }

    public String K() {
        return this.G;
    }

    public List<String> L() {
        return this.N;
    }

    public int M() {
        return this.O;
    }

    public int N() {
        return this.S;
    }

    public boolean O() {
        return this.T;
    }

    public void b(boolean z) {
        this.T = z;
    }

    public GiftPreviewInfo P() {
        return this.U;
    }

    public ImageModel Q() {
        return this.V;
    }

    public ImageModel R() {
        return this.W;
    }

    public Text S() {
        return this.X;
    }

    @Deprecated
    public void c(boolean z) {
        GiftPreviewInfo giftPreviewInfo = this.U;
        if (giftPreviewInfo != null) {
            if (z) {
                giftPreviewInfo.a = 2;
            } else {
                giftPreviewInfo.a = 0;
            }
        }
    }

    public List<Long> T() {
        return this.Y;
    }
}
