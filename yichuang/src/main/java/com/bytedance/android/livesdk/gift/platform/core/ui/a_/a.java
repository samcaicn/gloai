package com.bytedance.android.livesdk.gift.platform.core.ui.a_;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GridPagerSnapHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends c {
    private int a = 1;
    private int c = 1;
    private int d = 5;
    private b e;
    private b f;

    public a a(int i) {
        if (this.a <= 0) {
            throw new IllegalArgumentException("row must be greater than zero");
        }
        this.a = i;
        return this;
    }

    public a b(int i) {
        if (this.c <= 0) {
            throw new IllegalArgumentException("column must be greater than zero");
        }
        this.c = i;
        return this;
    }

    public a c(int i) {
        this.d = i;
        return this;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
    public int[] a(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = a(layoutManager, view, d(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = a(layoutManager, view, c(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    private int a(RecyclerView.LayoutManager layoutManager, View view, b bVar) {
        int a;
        int a2;
        boolean a3 = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (layoutManager.canScrollHorizontally()) {
            int width = this.b.getWidth() / this.c;
            int position = layoutManager.getPosition(view);
            int d = d(position) * b();
            int b = a3 ? ((b() - (position - d)) / this.a) * width : ((position - d) / this.a) * width;
            if (a3) {
                a2 = bVar.b(view);
            } else {
                a2 = bVar.a(view);
            }
            int i = a2 - b;
            int i2 = this.d;
            if (i > i2 || i < (-i2)) {
                return i;
            }
            return 0;
        }
        int height = this.b.getHeight() / this.a;
        int position2 = layoutManager.getPosition(view);
        int d2 = d(position2) * b();
        int b2 = a3 ? ((b() - (position2 - d2)) / this.c) * height : ((position2 - d2) / this.c) * height;
        if (a3) {
            a = bVar.b(view);
        } else {
            a = bVar.a(view);
        }
        int i3 = a - b2;
        int i4 = this.d;
        if (i3 > i4 || i3 < (-i4)) {
            return i3;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
    public View a(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return a(layoutManager, c(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return a(layoutManager, d(layoutManager));
        }
        return null;
    }

    private int d(int i) {
        return i / b();
    }

    private int b() {
        return this.a * this.c;
    }

    private View a(RecyclerView.LayoutManager layoutManager, b bVar) {
        int b;
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        if (layoutManager.getClipToPadding()) {
            b = bVar.a() + (bVar.c() / 2);
        } else {
            b = bVar.b() / 2;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int abs = Math.abs((bVar.a(childAt) + (bVar.c(childAt) / 2)) - b);
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
    public int a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int position;
        PointF computeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        if (layoutManager.canScrollVertically()) {
            view = b(layoutManager, c(layoutManager));
        } else if (layoutManager.canScrollHorizontally()) {
            view = b(layoutManager, d(layoutManager));
        }
        if (view == null || (position = layoutManager.getPosition(view)) == -1) {
            return -1;
        }
        boolean z = false;
        boolean z2 = !layoutManager.canScrollHorizontally() ? i2 <= 0 : i <= 0;
        if (ZeusTransformUtils.instanceOf(layoutManager, RecyclerView.SmoothScroller.ScrollVectorProvider.class) && (computeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) ZeusTransformUtils.preCheckCast(layoutManager, RecyclerView.SmoothScroller.ScrollVectorProvider.class, "com.byted.broadcast.lite")).computeScrollVectorForPosition(itemCount - 1)) != null && (computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f)) {
            z = true;
        }
        int d = d(position) * b();
        return z ? z2 ? d - b() : d : z2 ? d + b() : (d + b()) - 1;
    }

    private View b(RecyclerView.LayoutManager layoutManager, b bVar) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int a = bVar.a(childAt);
            if (a < i) {
                view = childAt;
                i = a;
            }
        }
        return view;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
    public LinearSmoothScroller b(RecyclerView.LayoutManager layoutManager) {
        if (ZeusTransformUtils.instanceOf(layoutManager, RecyclerView.SmoothScroller.ScrollVectorProvider.class)) {
            return new LinearSmoothScroller(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.a_.a.1
                final /* synthetic */ a a;

                public PointF computeScrollVectorForPosition(int i) {
                    return null;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<android.content.Context> r0 = android.content.Context.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        android.content.Context r4 = (android.content.Context) r4
                        r2.a = r3
                        r2.<init>(r4)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.ui.a_.a.AnonymousClass1.<init>(com.bytedance.android.livesdk.gift.platform.core.ui.a_.a, android.content.Context):void");
                }

                public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    a aVar = this.a;
                    int[] a = aVar.a(aVar.b.getLayoutManager(), view);
                    int i = a[0];
                    int i2 = a[1];
                    int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                    if (calculateTimeForDeceleration > 0) {
                        action.update(i, i2, calculateTimeForDeceleration, this.mDecelerateInterpolator);
                    }
                }

                public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }

                public int calculateTimeForScrolling(int i) {
                    return Math.min(100, super.calculateTimeForScrolling(i));
                }
            };
        }
        return null;
    }

    private b c(RecyclerView.LayoutManager layoutManager) {
        b bVar = this.e;
        if (bVar == null || bVar.a != layoutManager) {
            this.e = b.b(layoutManager);
        }
        return this.e;
    }

    private b d(RecyclerView.LayoutManager layoutManager) {
        b bVar = this.f;
        if (bVar == null || bVar.a != layoutManager) {
            this.f = b.a(layoutManager);
        }
        return this.f;
    }
}
