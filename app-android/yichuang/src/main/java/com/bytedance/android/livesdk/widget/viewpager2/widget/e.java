package com.bytedance.android.livesdk.widget.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.j;
import com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScrollEventAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class e extends LiveOuterRecyclerView.l {
    private LiveOuterViewPager2.e a;
    private final LiveOuterViewPager2 b;
    private final LiveOuterRecyclerView c;
    private final j d;
    private int e;
    private int f;
    private a g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(LiveOuterViewPager2 liveOuterViewPager2) {
        this.b = liveOuterViewPager2;
        LiveOuterRecyclerView liveOuterRecyclerView = liveOuterViewPager2.d;
        this.c = liveOuterRecyclerView;
        this.d = (j) ZeusTransformUtils.preCheckCast(liveOuterRecyclerView.getLayoutManager(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = new a();
        f();
    }

    private void f() {
        this.e = 0;
        this.f = 0;
        this.g.a();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.m = false;
        this.l = false;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.l
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i) {
        boolean z = true;
        if ((this.e != 1 || this.f != 1) && i == 1) {
            a(false);
            return;
        }
        if (h() && i == 2) {
            if (this.k) {
                a(2);
                this.j = true;
                return;
            }
            return;
        }
        if (h() && i == 0) {
            g();
            if (!this.k) {
                if (this.g.a != -1) {
                    a(this.g.a, 0.0f, 0);
                }
            } else if (this.g.c != 0) {
                z = false;
            } else if (this.h != this.g.a) {
                b(this.g.a);
            }
            if (z) {
                a(0);
                f();
            }
        }
        if (this.e == 2 && i == 0 && this.l) {
            g();
            if (this.g.c == 0) {
                if (this.i != this.g.a) {
                    b(this.g.a == -1 ? 0 : this.g.a);
                }
                a(0);
                f();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if ((r5 < 0) == r3.b.b()) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.k = r4
            r3.g()
            boolean r0 = r3.j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L3f
            r3.j = r2
            if (r6 > 0) goto L22
            if (r6 != 0) goto L20
            if (r5 >= 0) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2 r6 = r3.b
            boolean r6 = r6.b()
            if (r5 != r6) goto L20
            goto L22
        L20:
            r5 = 0
            goto L23
        L22:
            r5 = 1
        L23:
            if (r5 == 0) goto L31
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.c
            if (r5 == 0) goto L31
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.a
            int r5 = r5 + r4
            goto L35
        L31:
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.a
        L35:
            r3.i = r5
            int r6 = r3.h
            if (r6 == r5) goto L4d
            r3.b(r5)
            goto L4d
        L3f:
            int r5 = r3.e
            if (r5 != 0) goto L4d
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.a
            if (r5 != r1) goto L4a
            r5 = 0
        L4a:
            r3.b(r5)
        L4d:
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.a
            if (r5 != r1) goto L55
            r5 = 0
            goto L59
        L55:
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.a
        L59:
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r6 = r3.g
            float r6 = r6.b
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r0 = r3.g
            int r0 = r0.c
            r3.a(r5, r6, r0)
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.a
            int r6 = r3.i
            if (r5 == r6) goto L6e
            if (r6 != r1) goto L7e
        L6e:
            com.bytedance.android.livesdk.widget.viewpager2.widget.e$a r5 = r3.g
            int r5 = r5.c
            if (r5 != 0) goto L7e
            int r5 = r3.f
            if (r5 == r4) goto L7e
            r3.a(r2)
            r3.f()
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.viewpager2.widget.e.a(com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView, int, int):void");
    }

    private void g() {
        int top;
        a aVar = this.g;
        aVar.a = this.d.n();
        if (aVar.a == -1) {
            aVar.a();
            return;
        }
        View c = this.d.c(aVar.a);
        if (c == null) {
            aVar.a();
            return;
        }
        int n = this.d.n(c);
        int o = this.d.o(c);
        int l = this.d.l(c);
        int m = this.d.m(c);
        ViewGroup.LayoutParams layoutParams = c.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            n += marginLayoutParams.leftMargin;
            o += marginLayoutParams.rightMargin;
            l += marginLayoutParams.topMargin;
            m += marginLayoutParams.bottomMargin;
        }
        int height = c.getHeight() + l + m;
        int width = c.getWidth() + n + o;
        if (this.d.h() == 0) {
            top = (c.getLeft() - n) - this.c.getPaddingLeft();
            if (this.b.b()) {
                top = -top;
            }
            height = width;
        } else {
            top = (c.getTop() - l) - this.c.getPaddingTop();
        }
        aVar.c = -top;
        if (aVar.c < 0) {
            if (new com.bytedance.android.livesdk.widget.viewpager2.widget.a(this.d).a()) {
                throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
            }
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.c)));
        }
        aVar.b = height == 0 ? 0.0f : aVar.c / height;
    }

    private void a(boolean z) {
        this.m = z;
        this.e = z ? 4 : 1;
        int i = this.i;
        if (i != -1) {
            this.h = i;
            this.i = -1;
        } else if (this.h == -1) {
            this.h = i();
        }
        a(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, boolean z) {
        this.e = z ? 2 : 3;
        this.m = false;
        boolean z2 = this.i != i;
        this.i = i;
        a(2);
        if (z2) {
            b(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LiveOuterViewPager2.e eVar) {
        this.a = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.m;
    }

    private boolean h() {
        int i = this.e;
        return i == 1 || i == 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public double e() {
        g();
        return this.g.a + this.g.b;
    }

    private void a(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        LiveOuterViewPager2.e eVar = this.a;
        if (eVar != null) {
            eVar.b(i);
        }
    }

    private void b(int i) {
        LiveOuterViewPager2.e eVar = this.a;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    private void a(int i, float f, int i2) {
        LiveOuterViewPager2.e eVar = this.a;
        if (eVar != null) {
            eVar.a(i, f, i2);
        }
    }

    private int i() {
        return this.d.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollEventAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        int a;
        float b;
        int c;

        a() {
        }

        void a() {
            this.a = -1;
            this.b = 0.0f;
            this.c = 0;
        }
    }
}
