package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: SendGiftResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j {

    @SerializedName("golden_beans_count")
    private long A;

    @SerializedName("left_golden_beans")
    private int B;
    public String a;

    @SerializedName("display_text")
    public Text b;

    @SerializedName("fan_ticket_count")
    public int c;

    @SerializedName("room_fan_ticket_count")
    public long d;

    @SerializedName("left_diamond")
    public long e;

    @SerializedName("describe")
    public String f;

    @SerializedName("gift_id")
    public long g;

    @SerializedName("group_count")
    public int h;

    @SerializedName("group_id")
    public long i;

    @SerializedName("repeat_count")
    public int j;

    @SerializedName("combo_count")
    public int k;

    @SerializedName("msg_id")
    public long l;

    @SerializedName("prop_type")
    public int n;

    @SerializedName("props")
    public List<Prop> o;

    @SerializedName("free_cell")
    public com.bytedance.android.livesdk.gift.b.a.a p;

    @SerializedName("game_gift")
    public a q;

    @SerializedName("gifts")
    public List<g> r;

    @SerializedName("tray_display_text")
    public Text s;
    public transient Prop u;
    public transient int v;
    public transient String w;
    public transient String x;
    private int y;

    @SerializedName("is_aweme_free_gift")
    private int z;

    @SerializedName("prop_def_id")
    public long m = -1;
    public String t = "";

    public int a() {
        return this.n;
    }

    public Text b() {
        return this.b;
    }

    public long c() {
        return this.e;
    }

    public long d() {
        return this.g;
    }

    public void a(long j) {
        this.g = j;
    }

    public long e() {
        return this.l;
    }

    public int f() {
        return this.j;
    }

    public int g() {
        return this.c;
    }

    public long h() {
        return this.d;
    }

    public String i() {
        return this.f;
    }

    public int j() {
        return this.k;
    }

    public int k() {
        return this.h;
    }

    public long l() {
        return this.i;
    }

    public void a(int i) {
        this.y = i;
    }

    public int m() {
        return this.y;
    }

    public int n() {
        return this.B;
    }

    public List<g> o() {
        return this.r;
    }
}
