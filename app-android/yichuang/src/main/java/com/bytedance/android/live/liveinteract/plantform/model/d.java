package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.videotalk.DiffCallBack;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkPlayerInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements h.c, Cloneable {
    public transient boolean A;
    public transient boolean B;
    public transient boolean C;
    public transient boolean D;
    public transient int E;
    public transient MatchEffect F;
    public transient CityEffect G;
    public transient boolean H;
    public transient boolean I;
    public transient boolean J;
    public transient String K;

    @SerializedName("client_version")
    public long L;

    @SerializedName("app_id")
    public long M;

    @SerializedName("device_platform")
    public String N;

    @SerializedName(DiffCallBack.PAYLOAD_KEY_FAN_TICKET)
    private long P;

    @SerializedName("user")
    private User Q;

    @SerializedName("invitor")
    private User R;

    @SerializedName("modify_time")
    private long S;

    @SerializedName("link_status")
    private int T;

    @SerializedName("link_type")
    private int U;

    @SerializedName("role_type")
    private int V;

    @SerializedName("payed_money")
    public int a;

    @SerializedName("link_duration")
    public int b;

    @SerializedName("user_position")
    public int c;

    @SerializedName(DiffCallBack.PAYLOAD_KEY_SILENCE_STATUS)
    public int d;

    @SerializedName("linkmic_id_str")
    public String e;

    @SerializedName("location")
    public String f;

    @SerializedName("user_relation_type")
    public long g;

    @SerializedName("modify_time_in_nano")
    public long h;

    @SerializedName("host_permission")
    public boolean i;

    @SerializedName("is_active")
    public boolean j;

    @SerializedName("list_user_type")
    public int m;

    @SerializedName("list_user_from_type")
    public int n;

    @SerializedName("waiting_list_user_info")
    public WaitingListUserInfo o;

    @SerializedName("mc_status")
    public int p;

    @SerializedName("invite_list_user_info")
    public c q;

    @SerializedName("tags")
    public List<f> r;

    @SerializedName("interested_type")
    public int[] s;

    @SerializedName("invitee_type")
    public int t;
    public transient boolean u;
    public transient boolean v;
    public transient boolean w;
    public transient int x;
    public int y;
    public int z;
    private transient int O = 0;

    @SerializedName("last_active_time_ms")
    public long k = -1;

    @SerializedName("last_invited_time_ms")
    public long l = -1;

    public void update(d dVar) {
        if (dVar == null || !this.Q.getId().equals(dVar.Q.getId())) {
            return;
        }
        long j = dVar.P;
        if (j > this.P) {
            this.P = j;
        }
        this.Q = dVar.Q;
        long j2 = dVar.S;
        if (j2 > this.S) {
            this.S = j2;
        }
        this.T = dVar.T;
        this.U = dVar.U;
        this.V = dVar.V;
        this.a = dVar.a;
        this.i = dVar.i;
    }

    public boolean b() {
        return this.x > 0;
    }

    public long c() {
        return this.P;
    }

    public void a(long j) {
        this.P = j;
    }

    public String d() {
        String str = this.e;
        return str == null ? "" : str;
    }

    public void a(String str) {
        this.e = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.a.h.c
    public User a() {
        return this.Q;
    }

    public void a(User user) {
        this.Q = user;
    }

    public long e() {
        return this.S;
    }

    public void b(long j) {
        this.S = j;
    }

    public int f() {
        return this.T;
    }

    public void a(int i) {
        this.T = i;
    }

    public int g() {
        return this.U;
    }

    public void b(int i) {
        this.U = i;
    }

    public int h() {
        return this.V;
    }

    public void c(int i) {
        this.V = i;
    }

    public int i() {
        return this.O;
    }

    public void d(int i) {
        this.O = i;
    }

    public void e(int i) {
        this.p = i;
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 6) {
            return str;
        }
        return ((Object) str.subSequence(0, 5)) + "...";
    }

    public d j() {
        d dVar = new d();
        dVar.a(c());
        dVar.e = this.e;
        dVar.a(a());
        dVar.b(e());
        dVar.a(f());
        dVar.b(g());
        dVar.c(h());
        dVar.a = this.a;
        dVar.b = this.b;
        dVar.c = this.c;
        dVar.d = this.d;
        dVar.f = this.f;
        dVar.h = this.h;
        dVar.w = this.w;
        dVar.x = this.x;
        dVar.B = this.B;
        dVar.C = this.C;
        dVar.D = this.D;
        dVar.i = this.i;
        dVar.y = this.y;
        dVar.K = this.K;
        dVar.L = this.L;
        dVar.M = this.M;
        dVar.N = this.N;
        dVar.E = this.E;
        dVar.u = this.u;
        dVar.v = this.v;
        dVar.F = this.F;
        dVar.G = this.G;
        dVar.H = this.H;
        dVar.I = this.I;
        return dVar;
    }
}
