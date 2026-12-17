package com.bytedance.android.livesdk.widget.CommonBottomDialog;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GridPagerSnapHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends c {
    private static final int DEFAULT_COLUMN = 1;
    private static final int DEFAULT_ROW = 1;
    private static final int MAX_SCROLL_ON_FLING_DURATION = 100;
    private b mHorizontalHelper;
    private b mVerticalHelper;
    private int mRow = 1;
    private int mColumn = 1;

    public a setRow(int i) {
        if (this.mRow <= 0) {
            throw new IllegalArgumentException("row must be greater than zero");
        }
        this.mRow = i;
        return this;
    }

    public a setColumn(int i) {
        if (this.mColumn <= 0) {
            throw new IllegalArgumentException("column must be greater than zero");
        }
        this.mColumn = i;
        return this;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog.c
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(layoutManager, view, getHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = distanceToCenter(layoutManager, view, getVerticalHelper(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    private int distanceToCenter(RecyclerView.LayoutManager layoutManager, View view, b bVar) {
        int itemsPerPage;
        int a;
        boolean a2 = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mRecyclerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (layoutManager.canScrollHorizontally()) {
            int width = this.mRecyclerView.getWidth() / this.mColumn;
            int position = layoutManager.getPosition(view);
            int pageIndex = pageIndex(position) * itemsPerPage();
            itemsPerPage = a2 ? ((itemsPerPage() - (position - pageIndex)) / this.mRow) * width : ((position - pageIndex) / this.mRow) * width;
            if (a2) {
                a = bVar.b(view);
            } else {
                a = bVar.a(view);
            }
        } else {
            int height = this.mRecyclerView.getHeight() / this.mRow;
            int position2 = layoutManager.getPosition(view);
            int pageIndex2 = pageIndex(position2) * itemsPerPage();
            itemsPerPage = a2 ? ((itemsPerPage() - (position2 - pageIndex2)) / this.mColumn) * height : ((position2 - pageIndex2) / this.mColumn) * height;
            if (a2) {
                a = bVar.b(view);
            } else {
                a = bVar.a(view);
            }
        }
        int i = a - itemsPerPage;
        if (Math.abs(i) > this.mColumn + 1) {
            return i;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog.c
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return findCenterView(layoutManager, getVerticalHelper(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return findCenterView(layoutManager, getHorizontalHelper(layoutManager));
        }
        return null;
    }

    private int pageIndex(int i) {
        return i / itemsPerPage();
    }

    private int itemsPerPage() {
        return this.mRow * this.mColumn;
    }

    private View findCenterView(RecyclerView.LayoutManager layoutManager, b bVar) {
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
        int i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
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

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog.c
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int position;
        PointF computeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        if (layoutManager.canScrollVertically()) {
            view = findStartView(layoutManager, getVerticalHelper(layoutManager));
        } else if (layoutManager.canScrollHorizontally()) {
            view = findStartView(layoutManager, getHorizontalHelper(layoutManager));
        }
        if (view == null || (position = layoutManager.getPosition(view)) == -1) {
            return -1;
        }
        boolean z = false;
        boolean z2 = !layoutManager.canScrollHorizontally() ? i2 <= 0 : i <= 0;
        if (ZeusTransformUtils.instanceOf(layoutManager, RecyclerView.SmoothScroller.ScrollVectorProvider.class) && (computeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) ZeusTransformUtils.preCheckCast(layoutManager, RecyclerView.SmoothScroller.ScrollVectorProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).computeScrollVectorForPosition(itemCount - 1)) != null && (computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f)) {
            z = true;
        }
        int pageIndex = pageIndex(position) * itemsPerPage();
        return z ? z2 ? pageIndex - itemsPerPage() : pageIndex : z2 ? pageIndex + itemsPerPage() : (pageIndex + itemsPerPage()) - 1;
    }

    private View findStartView(RecyclerView.LayoutManager layoutManager, b bVar) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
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

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog.c
    public LinearSmoothScroller createSnapScroller(RecyclerView.LayoutManager layoutManager) {
        if (ZeusTransformUtils.instanceOf(layoutManager, RecyclerView.SmoothScroller.ScrollVectorProvider.class)) {
            return new LinearSmoothScroller(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mRecyclerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.livesdk.widget.CommonBottomDialog.a.1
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.CommonBottomDialog.a.AnonymousClass1.<init>(com.bytedance.android.livesdk.widget.CommonBottomDialog.a, android.content.Context):void");
                }

                public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    a aVar = this.a;
                    int[] calculateDistanceToFinalSnap = aVar.calculateDistanceToFinalSnap(aVar.mRecyclerView.getLayoutManager(), view);
                    int i = calculateDistanceToFinalSnap[0];
                    int i2 = calculateDistanceToFinalSnap[1];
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

    private b getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        b bVar = this.mVerticalHelper;
        if (bVar == null || bVar.a != layoutManager) {
            this.mVerticalHelper = b.b(layoutManager);
        }
        return this.mVerticalHelper;
    }

    private b getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        b bVar = this.mHorizontalHelper;
        if (bVar == null || bVar.a != layoutManager) {
            this.mHorizontalHelper = b.a(layoutManager);
        }
        return this.mHorizontalHelper;
    }
}
