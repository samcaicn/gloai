package com.bytedance.android.livesdk.widget.recyclerview;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: LinearLayoutManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j extends LiveOuterRecyclerView.g implements LiveOuterRecyclerView.r.b {
    private c a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private final b g;
    private int h;
    int i;
    n j;
    boolean k;
    int l;
    int m;
    d n;
    final a o;
    private final int[] z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, a aVar, int i) {
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public boolean e() {
        return true;
    }

    public j(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1, false);
    }

    public j(Context context, int i, boolean z) {
        this.i = 1;
        this.c = false;
        this.k = false;
        this.d = false;
        this.e = true;
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.n = null;
        this.o = new a();
        this.g = new b();
        this.h = 2;
        this.z = new int[2];
        b(i);
        b(z);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public LiveOuterRecyclerView.h b() {
        return new LiveOuterRecyclerView.h(-2, -2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.n nVar) {
        super.a(liveOuterRecyclerView, nVar);
        if (this.f) {
            c(nVar);
            nVar.a();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(AccessibilityEvent accessibilityEvent) {
        super.a(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(n());
            accessibilityEvent.setToIndex(o());
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public Parcelable f() {
        d dVar = this.n;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (v() > 0) {
            j();
            boolean z = this.b ^ this.k;
            dVar2.c = z;
            if (z) {
                View L = L();
                dVar2.b = this.j.d() - this.j.b(L);
                dVar2.a = d(L);
            } else {
                View K = K();
                dVar2.a = d(K);
                dVar2.b = this.j.a(K) - this.j.c();
            }
        } else {
            dVar2.b();
        }
        return dVar2;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(parcelable2, d.class)) {
            this.n = (d) ZeusTransformUtils.preCheckCast(parcelable2, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            p();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public boolean a() {
        return this.i == 0;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public boolean g() {
        return this.i == 1;
    }

    public void a(boolean z) {
        a((String) null);
        if (this.d == z) {
            return;
        }
        this.d = z;
        p();
    }

    public int h() {
        return this.i;
    }

    public void b(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        a((String) null);
        if (i != this.i || this.j == null) {
            n a2 = n.a(this, i);
            this.j = a2;
            this.o.a = a2;
            this.i = i;
            p();
        }
    }

    private void c() {
        if (this.i == 1 || !i()) {
            this.k = this.c;
        } else {
            this.k = !this.c;
        }
    }

    public void b(boolean z) {
        a((String) null);
        if (z == this.c) {
            return;
        }
        this.c = z;
        p();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public View c(int i) {
        int v = v();
        if (v == 0) {
            return null;
        }
        int d2 = i - d(i(0));
        if (d2 >= 0 && d2 < v) {
            View i2 = i(d2);
            if (d(i2) == i) {
                return i2;
            }
        }
        return super.c(i);
    }

    @Deprecated
    public int b(LiveOuterRecyclerView.s sVar) {
        if (sVar.c()) {
            return this.j.f();
        }
        return 0;
    }

    public void a(LiveOuterRecyclerView.s sVar, int[] iArr) {
        int i;
        int b2 = b(sVar);
        if (this.a.f == -1) {
            i = 0;
        } else {
            i = b2;
            b2 = 0;
        }
        iArr[0] = b2;
        iArr[1] = i;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar, int i) {
        k kVar = new k((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveOuterRecyclerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kVar.d(i);
        a(kVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r.b
    public PointF d(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < d(i(0))) != this.k ? -1 : 1;
        if (this.i == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int a2;
        int i5;
        View c2;
        int a3;
        int i6;
        int i7 = -1;
        if ((this.n != null || this.l != -1) && sVar.d() == 0) {
            c(nVar);
            return;
        }
        d dVar = this.n;
        if (dVar != null && dVar.a()) {
            this.l = this.n.a;
        }
        j();
        this.a.a = false;
        c();
        View E = E();
        if (!this.o.e || this.l != -1 || this.n != null) {
            this.o.a();
            this.o.d = this.k ^ this.d;
            a(nVar, sVar, this.o);
            this.o.e = true;
        } else if (E != null && (this.j.a(E) >= this.j.d() || this.j.b(E) <= this.j.c())) {
            this.o.a(E, d(E));
        }
        c cVar = this.a;
        cVar.f = cVar.k >= 0 ? 1 : -1;
        int[] iArr = this.z;
        iArr[0] = 0;
        iArr[1] = 0;
        a(sVar, iArr);
        int max = Math.max(0, this.z[0]) + this.j.c();
        int max2 = Math.max(0, this.z[1]) + this.j.g();
        if (sVar.a() && (i5 = this.l) != -1 && this.m != Integer.MIN_VALUE && (c2 = c(i5)) != null) {
            if (this.k) {
                i6 = this.j.d() - this.j.b(c2);
                a3 = this.m;
            } else {
                a3 = this.j.a(c2) - this.j.c();
                i6 = this.m;
            }
            int i8 = i6 - a3;
            if (i8 > 0) {
                max += i8;
            } else {
                max2 -= i8;
            }
        }
        if (!this.o.d ? !this.k : this.k) {
            i7 = 1;
        }
        a(nVar, sVar, this.o, i7);
        a(nVar);
        this.a.m = l();
        this.a.j = sVar.a();
        this.a.i = 0;
        if (this.o.d) {
            b(this.o);
            this.a.h = max;
            a(nVar, this.a, sVar, false);
            i2 = this.a.b;
            int i9 = this.a.d;
            if (this.a.c > 0) {
                max2 += this.a.c;
            }
            a(this.o);
            this.a.h = max2;
            this.a.d += this.a.e;
            a(nVar, this.a, sVar, false);
            i = this.a.b;
            if (this.a.c > 0) {
                int i10 = this.a.c;
                g(i9, i2);
                this.a.h = i10;
                a(nVar, this.a, sVar, false);
                i2 = this.a.b;
            }
        } else {
            a(this.o);
            this.a.h = max2;
            a(nVar, this.a, sVar, false);
            i = this.a.b;
            int i11 = this.a.d;
            if (this.a.c > 0) {
                max += this.a.c;
            }
            b(this.o);
            this.a.h = max;
            this.a.d += this.a.e;
            a(nVar, this.a, sVar, false);
            i2 = this.a.b;
            if (this.a.c > 0) {
                int i12 = this.a.c;
                a(i11, i);
                this.a.h = i12;
                a(nVar, this.a, sVar, false);
                i = this.a.b;
            }
        }
        if (v() > 0) {
            if (this.k ^ this.d) {
                int a4 = a(i, nVar, sVar, true);
                i3 = i2 + a4;
                i4 = i + a4;
                a2 = b(i3, nVar, sVar, false);
            } else {
                int b2 = b(i2, nVar, sVar, true);
                i3 = i2 + b2;
                i4 = i + b2;
                a2 = a(i4, nVar, sVar, false);
            }
            i2 = i3 + a2;
            i = i4 + a2;
        }
        b(nVar, sVar, i2, i);
        if (!sVar.a()) {
            this.j.a();
        } else {
            this.o.a();
        }
        this.b = this.d;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView.s sVar) {
        super.a(sVar);
        this.n = null;
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.o.a();
    }

    private void b(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i, int i2) {
        if (!sVar.b() || v() == 0 || sVar.a() || !d()) {
            return;
        }
        List<LiveOuterRecyclerView.v> c2 = nVar.c();
        int size = c2.size();
        int d2 = d(i(0));
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            LiveOuterRecyclerView.v vVar = (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(c2.get(i5), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!vVar.q()) {
                if (((vVar.d() < d2) != this.k ? (char) 65535 : (char) 1) == 65535) {
                    i3 += this.j.e(vVar.a);
                } else {
                    i4 += this.j.e(vVar.a);
                }
            }
        }
        this.a.l = c2;
        if (i3 > 0) {
            g(d(K()), i);
            this.a.h = i3;
            this.a.c = 0;
            this.a.a();
            a(nVar, this.a, sVar, false);
        }
        if (i4 > 0) {
            a(d(L()), i2);
            this.a.h = i4;
            this.a.c = 0;
            this.a.a();
            a(nVar, this.a, sVar, false);
        }
        this.a.l = null;
    }

    private void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, a aVar) {
        if (a(sVar, aVar) || b(nVar, sVar, aVar)) {
            return;
        }
        aVar.b();
        aVar.b = this.d ? sVar.d() - 1 : 0;
    }

    private boolean b(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, a aVar) {
        View g;
        int c2;
        if (v() == 0) {
            return false;
        }
        View E = E();
        if (E != null && aVar.a(E, sVar)) {
            aVar.a(E, d(E));
            return true;
        }
        if (this.b != this.d) {
            return false;
        }
        if (aVar.d) {
            g = f(nVar, sVar);
        } else {
            g = g(nVar, sVar);
        }
        if (g == null) {
            return false;
        }
        aVar.b(g, d(g));
        if (!sVar.a() && d()) {
            if (this.j.a(g) >= this.j.d() || this.j.b(g) < this.j.c()) {
                if (aVar.d) {
                    c2 = this.j.d();
                } else {
                    c2 = this.j.c();
                }
                aVar.c = c2;
            }
        }
        return true;
    }

    private boolean a(LiveOuterRecyclerView.s sVar, a aVar) {
        int i;
        int a2;
        if (!sVar.a() && (i = this.l) != -1) {
            if (i < 0 || i >= sVar.d()) {
                this.l = -1;
                this.m = Integer.MIN_VALUE;
            } else {
                aVar.b = this.l;
                d dVar = this.n;
                if (dVar != null && dVar.a()) {
                    aVar.d = this.n.c;
                    if (aVar.d) {
                        aVar.c = this.j.d() - this.n.b;
                    } else {
                        aVar.c = this.j.c() + this.n.b;
                    }
                    return true;
                }
                if (this.m == Integer.MIN_VALUE) {
                    View c2 = c(this.l);
                    if (c2 != null) {
                        if (this.j.e(c2) > this.j.f()) {
                            aVar.b();
                            return true;
                        }
                        if (this.j.a(c2) - this.j.c() < 0) {
                            aVar.c = this.j.c();
                            aVar.d = false;
                            return true;
                        }
                        if (this.j.d() - this.j.b(c2) < 0) {
                            aVar.c = this.j.d();
                            aVar.d = true;
                            return true;
                        }
                        if (aVar.d) {
                            a2 = this.j.b(c2) + this.j.b();
                        } else {
                            a2 = this.j.a(c2);
                        }
                        aVar.c = a2;
                    } else {
                        if (v() > 0) {
                            aVar.d = (this.l < d(i(0))) == this.k;
                        }
                        aVar.b();
                    }
                    return true;
                }
                aVar.d = this.k;
                if (this.k) {
                    aVar.c = this.j.d() - this.m;
                } else {
                    aVar.c = this.j.c() + this.m;
                }
                return true;
            }
        }
        return false;
    }

    private int a(int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, boolean z) {
        int d2;
        int d3 = this.j.d() - i;
        if (d3 <= 0) {
            return 0;
        }
        int i2 = -c(-d3, nVar, sVar);
        int i3 = i + i2;
        if (!z || (d2 = this.j.d() - i3) <= 0) {
            return i2;
        }
        this.j.a(d2);
        return d2 + i2;
    }

    private int b(int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, boolean z) {
        int c2;
        int c3 = i - this.j.c();
        if (c3 <= 0) {
            return 0;
        }
        int i2 = -c(c3, nVar, sVar);
        int i3 = i + i2;
        if (!z || (c2 = i3 - this.j.c()) <= 0) {
            return i2;
        }
        this.j.a(-c2);
        return i2 - c2;
    }

    private void a(a aVar) {
        a(aVar.b, aVar.c);
    }

    private void a(int i, int i2) {
        this.a.c = this.j.d() - i2;
        this.a.e = this.k ? -1 : 1;
        this.a.d = i;
        this.a.f = 1;
        this.a.b = i2;
        this.a.g = Integer.MIN_VALUE;
    }

    private void b(a aVar) {
        g(aVar.b, aVar.c);
    }

    private void g(int i, int i2) {
        this.a.c = i2 - this.j.c();
        this.a.d = i;
        this.a.e = this.k ? 1 : -1;
        this.a.f = -1;
        this.a.b = i2;
        this.a.g = Integer.MIN_VALUE;
    }

    public boolean i() {
        return t() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        if (this.a == null) {
            this.a = k();
        }
    }

    c k() {
        return new c();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void e(int i) {
        this.l = i;
        this.m = Integer.MIN_VALUE;
        d dVar = this.n;
        if (dVar != null) {
            dVar.b();
        }
        p();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int a(int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        if (this.i == 1) {
            return 0;
        }
        return c(i, nVar, sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int b(int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        if (this.i == 0) {
            return 0;
        }
        return c(i, nVar, sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int c(LiveOuterRecyclerView.s sVar) {
        return i(sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int d(LiveOuterRecyclerView.s sVar) {
        return i(sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int e(LiveOuterRecyclerView.s sVar) {
        return j(sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int f(LiveOuterRecyclerView.s sVar) {
        return j(sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int g(LiveOuterRecyclerView.s sVar) {
        return k(sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int h(LiveOuterRecyclerView.s sVar) {
        return k(sVar);
    }

    private int i(LiveOuterRecyclerView.s sVar) {
        if (v() == 0) {
            return 0;
        }
        j();
        return q.a(sVar, this.j, a(!this.e, true), b(!this.e, true), this, this.e, this.k);
    }

    private int j(LiveOuterRecyclerView.s sVar) {
        if (v() == 0) {
            return 0;
        }
        j();
        return q.a(sVar, this.j, a(!this.e, true), b(!this.e, true), this, this.e);
    }

    private int k(LiveOuterRecyclerView.s sVar) {
        if (v() == 0) {
            return 0;
        }
        j();
        return q.b(sVar, this.j, a(!this.e, true), b(!this.e, true), this, this.e);
    }

    private void a(int i, int i2, boolean z, LiveOuterRecyclerView.s sVar) {
        int c2;
        this.a.m = l();
        this.a.f = i;
        int[] iArr = this.z;
        iArr[0] = 0;
        iArr[1] = 0;
        a(sVar, iArr);
        int max = Math.max(0, this.z[0]);
        int max2 = Math.max(0, this.z[1]);
        boolean z2 = i == 1;
        this.a.h = z2 ? max2 : max;
        c cVar = this.a;
        if (!z2) {
            max = max2;
        }
        cVar.i = max;
        if (z2) {
            this.a.h += this.j.g();
            View L = L();
            this.a.e = this.k ? -1 : 1;
            this.a.d = d(L) + this.a.e;
            this.a.b = this.j.b(L);
            c2 = this.j.b(L) - this.j.d();
        } else {
            View K = K();
            this.a.h += this.j.c();
            this.a.e = this.k ? 1 : -1;
            this.a.d = d(K) + this.a.e;
            this.a.b = this.j.a(K);
            c2 = (-this.j.a(K)) + this.j.c();
        }
        this.a.c = i2;
        if (z) {
            this.a.c -= c2;
        }
        this.a.g = c2;
    }

    boolean l() {
        return this.j.h() == 0 && this.j.e() == 0;
    }

    void a(LiveOuterRecyclerView.s sVar, c cVar, LiveOuterRecyclerView.g.a aVar) {
        LiveOuterRecyclerView.g.a aVar2 = (LiveOuterRecyclerView.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, LiveOuterRecyclerView.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i = cVar.d;
        if (i < 0 || i >= sVar.d()) {
            return;
        }
        aVar2.b(i, Math.max(0, cVar.g));
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(int i, LiveOuterRecyclerView.g.a aVar) {
        boolean z;
        int i2;
        LiveOuterRecyclerView.g.a aVar2 = (LiveOuterRecyclerView.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, LiveOuterRecyclerView.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d dVar = this.n;
        if (dVar != null && dVar.a()) {
            z = this.n.c;
            i2 = this.n.a;
        } else {
            c();
            z = this.k;
            i2 = this.l;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.h && i2 >= 0 && i2 < i; i4++) {
            aVar2.b(i2, 0);
            i2 += i3;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(int i, int i2, LiveOuterRecyclerView.s sVar, LiveOuterRecyclerView.g.a aVar) {
        LiveOuterRecyclerView.g.a aVar2 = (LiveOuterRecyclerView.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, LiveOuterRecyclerView.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.i != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        j();
        a(i > 0 ? 1 : -1, Math.abs(i), true, sVar);
        a(sVar, this.a, aVar2);
    }

    int c(int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        j();
        this.a.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        a(i2, abs, true, sVar);
        int a2 = this.a.g + a(nVar, this.a, sVar, false);
        if (a2 < 0) {
            return 0;
        }
        if (abs > a2) {
            i = i2 * a2;
        }
        this.j.a(-i);
        this.a.k = i;
        return i;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(String str) {
        if (this.n == null) {
            super.a(str);
        }
    }

    private void a(LiveOuterRecyclerView.n nVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                a(i, nVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                a(i3, nVar);
            }
        }
    }

    private void b(LiveOuterRecyclerView.n nVar, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int v = v();
        if (!this.k) {
            for (int i4 = 0; i4 < v; i4++) {
                View i5 = i(i4);
                if (this.j.b(i5) > i3 || this.j.c(i5) > i3) {
                    a(nVar, 0, i4);
                    return;
                }
            }
            return;
        }
        int i6 = v - 1;
        for (int i7 = i6; i7 >= 0; i7--) {
            View i8 = i(i7);
            if (this.j.b(i8) > i3 || this.j.c(i8) > i3) {
                a(nVar, i6, i7);
                return;
            }
        }
    }

    private void c(LiveOuterRecyclerView.n nVar, int i, int i2) {
        int v = v();
        if (i < 0) {
            return;
        }
        int e = (this.j.e() - i) + i2;
        if (this.k) {
            for (int i3 = 0; i3 < v; i3++) {
                View i4 = i(i3);
                if (this.j.a(i4) < e || this.j.d(i4) < e) {
                    a(nVar, 0, i3);
                    return;
                }
            }
            return;
        }
        int i5 = v - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View i7 = i(i6);
            if (this.j.a(i7) < e || this.j.d(i7) < e) {
                a(nVar, i5, i6);
                return;
            }
        }
    }

    private void a(LiveOuterRecyclerView.n nVar, c cVar) {
        if (!cVar.a || cVar.m) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            c(nVar, i, i2);
        } else {
            b(nVar, i, i2);
        }
    }

    int a(LiveOuterRecyclerView.n nVar, c cVar, LiveOuterRecyclerView.s sVar, boolean z) {
        int i = cVar.c;
        if (cVar.g != Integer.MIN_VALUE) {
            if (cVar.c < 0) {
                cVar.g += cVar.c;
            }
            a(nVar, cVar);
        }
        int i2 = cVar.c + cVar.h;
        b bVar = this.g;
        while (true) {
            if ((!cVar.m && i2 <= 0) || !cVar.a(sVar)) {
                break;
            }
            bVar.a();
            a(nVar, sVar, cVar, bVar);
            if (!bVar.b) {
                cVar.b += bVar.a * cVar.f;
                if (!bVar.c || cVar.l != null || !sVar.a()) {
                    cVar.c -= bVar.a;
                    i2 -= bVar.a;
                }
                if (cVar.g != Integer.MIN_VALUE) {
                    cVar.g += bVar.a;
                    if (cVar.c < 0) {
                        cVar.g += cVar.c;
                    }
                    a(nVar, cVar);
                }
                if (z && bVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.c;
    }

    void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int f;
        View a2 = cVar.a(nVar);
        if (a2 == null) {
            bVar.b = true;
            return;
        }
        LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(a2.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar.l == null) {
            if (this.k == (cVar.f == -1)) {
                b(a2);
            } else {
                b(a2, 0);
            }
        } else {
            if (this.k == (cVar.f == -1)) {
                a(a2);
            } else {
                a(a2, 0);
            }
        }
        a(a2, 0, 0);
        bVar.a = this.j.e(a2);
        if (this.i == 1) {
            if (i()) {
                f = y() - C();
                i4 = f - this.j.f(a2);
            } else {
                i4 = A();
                f = this.j.f(a2) + i4;
            }
            if (cVar.f == -1) {
                int i5 = cVar.b;
                i2 = cVar.b - bVar.a;
                i = f;
                i3 = i5;
            } else {
                int i6 = cVar.b;
                i3 = cVar.b + bVar.a;
                i = f;
                i2 = i6;
            }
        } else {
            int B = B();
            int f2 = this.j.f(a2) + B;
            if (cVar.f == -1) {
                i2 = B;
                i = cVar.b;
                i3 = f2;
                i4 = cVar.b - bVar.a;
            } else {
                int i7 = cVar.b;
                i = cVar.b + bVar.a;
                i2 = B;
                i3 = f2;
                i4 = i7;
            }
        }
        a(a2, i4, i2, i, i3);
        if (hVar.d() || hVar.e()) {
            bVar.c = true;
        }
        bVar.d = a2.hasFocusable();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    boolean m() {
        return (x() == 1073741824 || w() == 1073741824 || !J()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.i == 1) ? 1 : Integer.MIN_VALUE : this.i == 0 ? 1 : Integer.MIN_VALUE : this.i == 1 ? -1 : Integer.MIN_VALUE : this.i == 0 ? -1 : Integer.MIN_VALUE : (this.i != 1 && i()) ? -1 : 1 : (this.i != 1 && i()) ? 1 : -1;
    }

    private View K() {
        return i(this.k ? v() - 1 : 0);
    }

    private View L() {
        return i(this.k ? 0 : v() - 1);
    }

    View a(boolean z, boolean z2) {
        if (this.k) {
            return a(v() - 1, -1, z, z2);
        }
        return a(0, v(), z, z2);
    }

    View b(boolean z, boolean z2) {
        if (this.k) {
            return a(0, v(), z, z2);
        }
        return a(v() - 1, -1, z, z2);
    }

    private View f(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        return this.k ? h(nVar, sVar) : i(nVar, sVar);
    }

    private View g(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        return this.k ? i(nVar, sVar) : h(nVar, sVar);
    }

    private View h(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        return a(nVar, sVar, 0, v(), sVar.d());
    }

    private View i(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        return a(nVar, sVar, v() - 1, -1, sVar.d());
    }

    View a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i, int i2, int i3) {
        j();
        int c2 = this.j.c();
        int d2 = this.j.d();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View i5 = i(i);
            int d3 = d(i5);
            if (d3 >= 0 && d3 < i3) {
                if (((LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(i5.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d()) {
                    if (view2 == null) {
                        view2 = i5;
                    }
                } else {
                    if (this.j.a(i5) < d2 && this.j.b(i5) >= c2) {
                        return i5;
                    }
                    if (view == null) {
                        view = i5;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    private View M() {
        return this.k ? O() : P();
    }

    private View N() {
        return this.k ? P() : O();
    }

    private View O() {
        return b(0, v());
    }

    private View P() {
        return b(v() - 1, -1);
    }

    public int n() {
        View a2 = a(0, v(), false, true);
        if (a2 == null) {
            return -1;
        }
        return d(a2);
    }

    public int o() {
        View a2 = a(v() - 1, -1, false, true);
        if (a2 == null) {
            return -1;
        }
        return d(a2);
    }

    View a(int i, int i2, boolean z, boolean z2) {
        j();
        int i3 = IDegradeManager.BUSINESS_VERTICAL_VIDEO;
        int i4 = z ? 24579 : IDegradeManager.BUSINESS_VERTICAL_VIDEO;
        if (!z2) {
            i3 = 0;
        }
        if (this.i == 0) {
            return this.r.a(i, i2, i4, i3);
        }
        return this.s.a(i, i2, i4, i3);
    }

    View b(int i, int i2) {
        int i3;
        int i4;
        j();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return i(i);
        }
        if (this.j.a(i(i)) < this.j.c()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        if (this.i == 0) {
            return this.r.a(i, i2, i3, i4);
        }
        return this.s.a(i, i2, i3, i4);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public View a(View view, int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        int f;
        View M;
        View L;
        c();
        if (v() == 0 || (f = f(i)) == Integer.MIN_VALUE) {
            return null;
        }
        j();
        a(f, (int) (this.j.f() * 0.33333334f), false, sVar);
        this.a.g = Integer.MIN_VALUE;
        this.a.a = false;
        a(nVar, this.a, sVar, true);
        if (f == -1) {
            M = N();
        } else {
            M = M();
        }
        if (f == -1) {
            L = K();
        } else {
            L = L();
        }
        if (!L.hasFocusable()) {
            return M;
        }
        if (M == null) {
            return null;
        }
        return L;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public boolean d() {
        return this.n == null && this.b == this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearLayoutManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        int b;
        int c;
        int d;
        int e;
        int f;
        int g;
        int k;
        boolean m;
        boolean a = true;
        int h = 0;
        int i = 0;
        boolean j = false;
        List<LiveOuterRecyclerView.v> l = null;

        c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(LiveOuterRecyclerView.s sVar) {
            int i = this.d;
            return i >= 0 && i < sVar.d();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public View a(LiveOuterRecyclerView.n nVar) {
            if (this.l != null) {
                return b();
            }
            View c = nVar.c(this.d);
            this.d += this.e;
            return c;
        }

        private View b() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                View view = ((LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(this.l.get(i), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
                LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!hVar.d() && this.d == hVar.f()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            a((View) null);
        }

        public void a(View view) {
            View b = b(view);
            if (b == null) {
                this.d = -1;
            } else {
                this.d = ((LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(b.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
            }
        }

        public View b(View view) {
            int f;
            int size = this.l.size();
            View view2 = null;
            int i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = ((LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(this.l.get(i2), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
                LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view3.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (view3 != view && !hVar.d() && (f = (hVar.f() - this.d) * this.e) >= 0 && f < i) {
                    view2 = view3;
                    if (f == 0) {
                        break;
                    }
                    i = f;
                }
            }
            return view2;
        }
    }

    /* compiled from: LinearLayoutManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: com.bytedance.android.livesdk.widget.recyclerview.j.d.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i) {
                return new d[i];
            }
        };
        int a;
        int b;
        boolean c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public d() {
        }

        d(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.a = dVar.a;
            this.b = dVar.b;
            this.c = dVar.c;
        }

        boolean a() {
            return this.a >= 0;
        }

        void b() {
            this.a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearLayoutManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        n a;
        int b;
        int c;
        boolean d;
        boolean e;

        a() {
            a();
        }

        void a() {
            this.b = -1;
            this.c = Integer.MIN_VALUE;
            this.d = false;
            this.e = false;
        }

        void b() {
            int c;
            if (this.d) {
                c = this.a.d();
            } else {
                c = this.a.c();
            }
            this.c = c;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
        }

        boolean a(View view, LiveOuterRecyclerView.s sVar) {
            LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return !hVar.d() && hVar.f() >= 0 && hVar.f() < sVar.d();
        }

        public void a(View view, int i) {
            int b = this.a.b();
            if (b >= 0) {
                b(view, i);
                return;
            }
            this.b = i;
            if (this.d) {
                int d = (this.a.d() - b) - this.a.b(view);
                this.c = this.a.d() - d;
                if (d > 0) {
                    int e = this.c - this.a.e(view);
                    int c = this.a.c();
                    int min = e - (c + Math.min(this.a.a(view) - c, 0));
                    if (min < 0) {
                        this.c += Math.min(d, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int a = this.a.a(view);
            int c2 = a - this.a.c();
            this.c = a;
            if (c2 > 0) {
                int d2 = (this.a.d() - Math.min(0, (this.a.d() - b) - this.a.b(view))) - (a + this.a.e(view));
                if (d2 < 0) {
                    this.c -= Math.min(c2, -d2);
                }
            }
        }

        public void b(View view, int i) {
            if (this.d) {
                this.c = this.a.b(view) + this.a.b();
            } else {
                this.c = this.a.a(view);
            }
            this.b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: LinearLayoutManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;

        void a() {
            this.a = 0;
            this.b = false;
            this.c = false;
            this.d = false;
        }
    }
}
