package com.bytedance.android.livesdk.widget.recyclerview;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.j;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GridLayoutManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends j {
    boolean a;
    int b;
    int[] c;
    View[] d;
    final SparseIntArray e;
    final SparseIntArray f;
    c g;
    final Rect h;

    public i(Context context, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new a();
        this.h = new Rect();
        a(i);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j
    public void a(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.a(false);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int b(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        if (this.i == 0) {
            return this.b;
        }
        if (sVar.d() < 1) {
            return 0;
        }
        return a(nVar, sVar, sVar.d() - 1) + 1;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int c(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        if (this.i == 1) {
            return this.b;
        }
        if (sVar.d() < 1) {
            return 0;
        }
        return a(nVar, sVar, sVar.d() - 1) + 1;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams, b.class)) {
            super.a(view, accessibilityNodeInfoCompat);
            return;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(layoutParams, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int a2 = a(nVar, sVar, bVar.f());
        if (this.i == 0) {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(bVar.a(), bVar.b(), a2, 1, this.b > 1 && bVar.b() == this.b, false));
        } else {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(a2, 1, bVar.a(), bVar.b(), this.b > 1 && bVar.b() == this.b, false));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        if (sVar.a()) {
            L();
        }
        super.a(nVar, sVar);
        K();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView.s sVar) {
        super.a(sVar);
        this.a = false;
    }

    private void K() {
        this.e.clear();
        this.f.clear();
    }

    private void L() {
        int v = v();
        for (int i = 0; i < v; i++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(i(i).getLayoutParams(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int f = bVar.f();
            this.e.put(f, bVar.b());
            this.f.put(f, bVar.a());
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
        this.g.a();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView liveOuterRecyclerView) {
        this.g.a();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void b(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
        this.g.a();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2, Object obj) {
        this.g.a();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2, int i3) {
        this.g.a();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public LiveOuterRecyclerView.h b() {
        if (this.i == 0) {
            return new b(-2, -1);
        }
        return new b(-1, -2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public LiveOuterRecyclerView.h a(Context context, AttributeSet attributeSet) {
        return new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public LiveOuterRecyclerView.h a(ViewGroup.LayoutParams layoutParams) {
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            return new b((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return new b(layoutParams);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public boolean a(LiveOuterRecyclerView.h hVar) {
        return ZeusTransformUtils.instanceOf(hVar, b.class);
    }

    public void a(c cVar) {
        this.g = cVar;
    }

    private void M() {
        int z;
        int B;
        if (h() == 1) {
            z = y() - C();
            B = A();
        } else {
            z = z() - D();
            B = B();
        }
        m(z - B);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public void a(Rect rect, int i, int i2) {
        int a2;
        int a3;
        if (this.c == null) {
            super.a(rect, i, i2);
        }
        int A = A() + C();
        int B = B() + D();
        if (this.i == 1) {
            a3 = a(i2, rect.height() + B, H());
            int[] iArr = this.c;
            a2 = a(i, iArr[iArr.length - 1] + A, G());
        } else {
            a2 = a(i, rect.width() + A, G());
            int[] iArr2 = this.c;
            a3 = a(i2, iArr2[iArr2.length - 1] + B, H());
        }
        f(a2, a3);
    }

    private void m(int i) {
        this.c = a(this.c, this.b, i);
    }

    static int[] a(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    int a(int i, int i2) {
        if (this.i == 1 && i()) {
            int[] iArr = this.c;
            int i3 = this.b;
            return iArr[i3 - i] - iArr[(i3 - i) - i2];
        }
        int[] iArr2 = this.c;
        return iArr2[i2 + i] - iArr2[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.widget.recyclerview.j
    public void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, j.a aVar, int i) {
        super.a(nVar, sVar, aVar, i);
        M();
        if (sVar.d() > 0 && !sVar.a()) {
            b(nVar, sVar, aVar, i);
        }
        N();
    }

    private void N() {
        View[] viewArr = this.d;
        if (viewArr == null || viewArr.length != this.b) {
            this.d = new View[this.b];
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int a(int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        M();
        N();
        return super.a(i, nVar, sVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public int b(int i, LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar) {
        M();
        N();
        return super.b(i, nVar, sVar);
    }

    private void b(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, j.a aVar, int i) {
        boolean z = i == 1;
        int b2 = b(nVar, sVar, aVar.b);
        if (z) {
            while (b2 > 0 && aVar.b > 0) {
                aVar.b--;
                b2 = b(nVar, sVar, aVar.b);
            }
            return;
        }
        int d = sVar.d() - 1;
        int i2 = aVar.b;
        while (i2 < d) {
            int i3 = i2 + 1;
            int b3 = b(nVar, sVar, i3);
            if (b3 <= b2) {
                break;
            }
            i2 = i3;
            b2 = b3;
        }
        aVar.b = i2;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j
    View a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i, int i2, int i3) {
        j();
        int c2 = this.j.c();
        int d = this.j.d();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View i5 = i(i);
            int d2 = d(i5);
            if (d2 >= 0 && d2 < i3 && b(nVar, sVar, d2) == 0) {
                if (((LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(i5.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d()) {
                    if (view2 == null) {
                        view2 = i5;
                    }
                } else {
                    if (this.j.a(i5) < d && this.j.b(i5) >= c2) {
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

    private int a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i) {
        if (!sVar.a()) {
            return this.g.c(i, this.b);
        }
        int b2 = nVar.b(i);
        if (b2 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
            return 0;
        }
        return this.g.c(b2, this.b);
    }

    private int b(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i) {
        if (!sVar.a()) {
            return this.g.b(i, this.b);
        }
        int i2 = this.f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b2 = nVar.b(i);
        if (b2 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 0;
        }
        return this.g.b(b2, this.b);
    }

    private int c(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i) {
        if (!sVar.a()) {
            return this.g.a(i);
        }
        int i2 = this.e.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b2 = nVar.b(i);
        if (b2 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 1;
        }
        return this.g.a(b2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j
    void a(LiveOuterRecyclerView.s sVar, j.c cVar, LiveOuterRecyclerView.g.a aVar) {
        LiveOuterRecyclerView.g.a aVar2 = (LiveOuterRecyclerView.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, LiveOuterRecyclerView.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i = this.b;
        for (int i2 = 0; i2 < this.b && cVar.a(sVar) && i > 0; i2++) {
            int i3 = cVar.d;
            aVar2.b(i3, Math.max(0, cVar.g));
            i -= this.g.a(i3);
            cVar.d += cVar.e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a1, code lost:
    
        r23.b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a3, code lost:
    
        return;
     */
    @Override // com.bytedance.android.livesdk.widget.recyclerview.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.n r20, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.s r21, com.bytedance.android.livesdk.widget.recyclerview.j.c r22, com.bytedance.android.livesdk.widget.recyclerview.j.b r23) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.i.a(com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$n, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$s, com.bytedance.android.livesdk.widget.recyclerview.j$c, com.bytedance.android.livesdk.widget.recyclerview.j$b):void");
    }

    private void a(View view, int i, boolean z) {
        int i2;
        int i3;
        b bVar = (b) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Rect rect = bVar.d;
        int i4 = rect.top + rect.bottom + bVar.topMargin + bVar.bottomMargin;
        int i5 = rect.left + rect.right + bVar.leftMargin + bVar.rightMargin;
        int a2 = a(bVar.a, bVar.b);
        if (this.i == 1) {
            i3 = a(a2, i, i5, bVar.width, false);
            i2 = a(this.j.f(), x(), i4, bVar.height, true);
        } else {
            int a3 = a(a2, i, i4, bVar.height, false);
            int a4 = a(this.j.f(), w(), i5, bVar.width, true);
            i2 = a3;
            i3 = a4;
        }
        a(view, i3, i2, z);
    }

    private void a(float f, int i) {
        m(Math.max(Math.round(f * this.b), i));
    }

    private void a(View view, int i, int i2, boolean z) {
        boolean b2;
        LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z) {
            b2 = a(view, i, i2, hVar);
        } else {
            b2 = b(view, i, i2, hVar);
        }
        if (b2) {
            view.measure(i, i2);
        }
    }

    private void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5 = 0;
        int i6 = -1;
        if (z) {
            i6 = i;
            i3 = 0;
            i4 = 1;
        } else {
            i3 = i - 1;
            i4 = -1;
        }
        while (i3 != i6) {
            View view = this.d[i3];
            b bVar = (b) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            bVar.b = c(nVar, sVar, d(view));
            bVar.a = i5;
            i5 += bVar.b;
            i3 += i4;
        }
    }

    public int c() {
        return this.b;
    }

    public void a(int i) {
        if (i == this.b) {
            return;
        }
        this.a = true;
        if (i < 1) {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
        this.b = i;
        this.g.a();
        p();
    }

    /* compiled from: GridLayoutManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class c {
        final SparseIntArray c = new SparseIntArray();
        private boolean a = false;

        public abstract int a(int i);

        public void a(boolean z) {
            this.a = z;
        }

        public void a() {
            this.c.clear();
        }

        int b(int i, int i2) {
            if (!this.a) {
                return a(i, i2);
            }
            int i3 = this.c.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int a = a(i, i2);
            this.c.put(i, a);
            return a;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0031 -> B:12:0x0036). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0035 -> B:12:0x0036). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int a(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.a(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.a
                if (r2 == 0) goto L26
                android.util.SparseIntArray r2 = r5.c
                int r2 = r2.size()
                if (r2 <= 0) goto L26
                int r2 = r5.b(r6)
                if (r2 < 0) goto L26
                android.util.SparseIntArray r3 = r5.c
                int r3 = r3.get(r2)
                int r4 = r5.a(r2)
                int r3 = r3 + r4
                goto L36
            L26:
                r2 = 0
                r3 = 0
            L28:
                if (r2 >= r6) goto L39
                int r4 = r5.a(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L33
                r3 = 0
                goto L36
            L33:
                if (r3 <= r7) goto L36
                r3 = r4
            L36:
                int r2 = r2 + 1
                goto L28
            L39:
                int r0 = r0 + r3
                if (r0 > r7) goto L3d
                return r3
            L3d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.i.c.a(int, int):int");
        }

        int b(int i) {
            int size = this.c.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (this.c.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= this.c.size()) {
                return -1;
            }
            return this.c.keyAt(i4);
        }

        public int c(int i, int i2) {
            int a = a(i);
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int a2 = a(i5);
                i3 += a2;
                if (i3 == i2) {
                    i4++;
                    i3 = 0;
                } else if (i3 > i2) {
                    i4++;
                    i3 = a2;
                }
            }
            return i3 + a > i2 ? i4 + 1 : i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e7, code lost:
    
        if (r14 == (r12 > r9)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0105, code lost:
    
        if (r14 == (r12 > r7)) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View a(android.view.View r24, int r25, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.n r26, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.s r27) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.i.a(android.view.View, int, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$n, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$s):android.view.View");
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.j, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
    public boolean d() {
        return this.n == null && !this.a;
    }

    /* compiled from: GridLayoutManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends c {
        @Override // com.bytedance.android.livesdk.widget.recyclerview.i.c
        public int a(int i) {
            return 1;
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.i.c
        public int a(int i, int i2) {
            return i % i2;
        }
    }

    /* compiled from: GridLayoutManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends LiveOuterRecyclerView.h {
        int a;
        int b;

        public b(Context context, AttributeSet attributeSet) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a = -1;
            this.b = 0;
        }

        public b(int i, int i2) {
            super(i, i2);
            this.a = -1;
            this.b = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = -1;
            this.b = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = -1;
            this.b = 0;
        }

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }
}
