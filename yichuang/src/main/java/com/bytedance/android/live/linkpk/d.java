package com.bytedance.android.live.linkpk;

import com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LinkInRoomDataHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends com.bytedance.android.livesdk.c_.a.a<Boolean> implements a {
    private static d w;
    private LinkApplyType A;
    private int C;
    private boolean D;
    private boolean E;
    private String F;

    /* renamed from: a, reason: collision with root package name */
    public int f4396a;

    /* renamed from: b, reason: collision with root package name */
    public long f4397b;

    /* renamed from: c, reason: collision with root package name */
    public String f4398c;
    public String d;
    public int e;
    public boolean f;
    public boolean g;
    public int h;
    public String i;
    public String j;
    public HashMap<String, Long> l;
    public String m;
    public int o;
    public int p;
    public int q;
    public String r;
    public boolean s;
    public String t;
    private boolean x;
    private String y;
    private com.bytedance.android.livesdk.message.linker.a z;
    public Map<String, Long> k = new HashMap();
    public String n = "";
    private LinkMatchType B = LinkMatchType.NONE;

    @Override // com.bytedance.android.live.linkpk.a
    public void a(long j) {
    }

    public /* synthetic */ void a(Object obj) {
        a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
    }

    private d() {
        this.v = false;
        this.l = new HashMap<>();
    }

    public static d h() {
        if (w == null) {
            w = new d();
        }
        return w;
    }

    public void a(Boolean bool) {
        super.a(bool);
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.x = true;
    }

    public String i() {
        return this.y;
    }

    public void d(String str) {
        this.y = str;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void g() {
        this.f4397b = 0L;
        this.f4396a = 0;
        this.v = false;
        this.x = false;
        this.f4398c = null;
        this.d = null;
        this.h = 0;
        this.m = null;
        this.p = 0;
        this.e = 0;
        this.f = false;
        this.q = 0;
        this.i = "";
        this.r = "";
        this.k.clear();
    }

    @Override // com.bytedance.android.live.linkpk.a
    public String a() {
        return this.y;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void a(String str) {
        this.y = str;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public String b() {
        return this.d;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void b(String str) {
        this.d = str;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public int c() {
        return this.h;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void a(int i) {
        this.h = i;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void b(int i) {
        this.o = i;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public String d() {
        return this.i;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void c(String str) {
        this.i = str;
    }

    public void a(String str, Long l) {
        this.k.put(str, l);
    }

    @Override // com.bytedance.android.live.linkpk.a
    public long e() {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            return currentRoom.getId();
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public int f() {
        return this.C;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void c(int i) {
        this.C = i;
    }

    public void a(boolean z) {
        this.E = z;
    }

    public boolean j() {
        return this.E;
    }

    public com.bytedance.android.livesdk.message.linker.a k() {
        return this.z;
    }

    @Override // com.bytedance.android.live.linkpk.a
    public void a(com.bytedance.android.livesdk.message.linker.a aVar) {
        this.z = aVar;
    }

    public void b(boolean z) {
        this.D = z;
    }

    public boolean l() {
        return this.D;
    }

    public void e(String str) {
        this.F = str;
    }

    public String m() {
        return this.F;
    }

    public LinkApplyType n() {
        return this.A;
    }

    public void a(LinkApplyType linkApplyType) {
        this.A = linkApplyType;
    }

    public LinkMatchType o() {
        return this.B;
    }

    public void a(LinkMatchType linkMatchType) {
        this.B = linkMatchType;
    }

    public String p() {
        com.bytedance.android.livesdk.message.linker.a aVar = this.z;
        if (aVar != null && aVar.c) {
            return this.z.b;
        }
        return a();
    }
}
