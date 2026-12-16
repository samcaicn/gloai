package com.lynx.e.a.h;

import android.content.res.Resources;
import android.graphics.PointF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SmartUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements Interpolator {
    public static int a = 0;
    public static int b = 1;
    private static float d = Resources.getSystem().getDisplayMetrics().density;
    private static final float e;
    private static final float f;
    private int c;

    public b(int i) {
        this.c = i;
    }

    public static int a(View view) {
        int makeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        if (layoutParams.height > 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, makeMeasureSpec);
        return view.getMeasuredHeight();
    }

    public static void a(AbsListView absListView, int i) {
        View childAt;
        if (Build.VERSION.SDK_INT >= 19) {
            absListView.scrollListBy(i);
            return;
        }
        if (ZeusTransformUtils.instanceOf(absListView, ListView.class)) {
            int firstVisiblePosition = absListView.getFirstVisiblePosition();
            if (firstVisiblePosition == -1 || (childAt = absListView.getChildAt(0)) == null) {
                return;
            }
            ((ListView) ZeusTransformUtils.preCheckCast(absListView, ListView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSelectionFromTop(firstVisiblePosition, childAt.getTop() - i);
            return;
        }
        absListView.smoothScrollBy(i, 0);
    }

    public static boolean b(View view) {
        return ZeusTransformUtils.instanceOf(view, AbsListView.class) || ZeusTransformUtils.instanceOf(view, ScrollView.class) || ZeusTransformUtils.instanceOf(view, ScrollingView.class) || ZeusTransformUtils.instanceOf(view, WebView.class) || ZeusTransformUtils.instanceOf(view, NestedScrollingChild.class);
    }

    public static boolean c(View view) {
        return b(view) || ZeusTransformUtils.instanceOf(view, ViewPager.class) || ZeusTransformUtils.instanceOf(view, NestedScrollingParent.class);
    }

    public static void a(View view, int i) {
        if (ZeusTransformUtils.instanceOf(view, ScrollView.class)) {
            ((ScrollView) ZeusTransformUtils.preCheckCast(view, ScrollView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fling(i);
            return;
        }
        if (ZeusTransformUtils.instanceOf(view, AbsListView.class)) {
            if (Build.VERSION.SDK_INT >= 21) {
                ((AbsListView) ZeusTransformUtils.preCheckCast(view, AbsListView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fling(i);
            }
        } else if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
            ((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).flingScroll(0, i);
        } else if (ZeusTransformUtils.instanceOf(view, NestedScrollView.class)) {
            ((NestedScrollView) ZeusTransformUtils.preCheckCast(view, NestedScrollView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fling(i);
        } else if (ZeusTransformUtils.instanceOf(view, RecyclerView.class)) {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(view, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fling(0, i);
        }
    }

    public static boolean a(View view, PointF pointF) {
        if (b(view, -1) && view.getVisibility() == 0) {
            return false;
        }
        if (!ZeusTransformUtils.instanceOf(view, ViewGroup.class) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                if ("fixed".equals(childAt.getTag()) || "fixed-bottom".equals(childAt.getTag())) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean a2 = a(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return a2;
            }
        }
        return true;
    }

    public static boolean a(View view, PointF pointF, boolean z) {
        if (b(view, 1) && view.getVisibility() == 0) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class) && pointF != null && !b(view)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) || "fixed-top".equals(childAt.getTag())) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean a2 = a(childAt, pointF, z);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return a2;
                }
            }
        }
        return z || b(view, -1);
    }

    public static boolean b(View view, int i) {
        int i2;
        if (Build.VERSION.SDK_INT < 14) {
            if (!ZeusTransformUtils.instanceOf(view, AbsListView.class)) {
                return i > 0 ? view.getScrollY() < 0 : view.getScrollY() > 0;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AbsListView absListView = (AbsListView) ZeusTransformUtils.preCheckCast(view, AbsListView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int childCount = viewGroup.getChildCount();
            return i > 0 ? childCount > 0 && (absListView.getLastVisiblePosition() < (i2 = childCount - 1) || viewGroup.getChildAt(i2).getBottom() > view.getPaddingBottom()) : childCount > 0 && (absListView.getFirstVisiblePosition() > 0 || viewGroup.getChildAt(0).getTop() < view.getPaddingTop());
        }
        return view.canScrollVertically(i);
    }

    public static boolean a(View view, View view2, float f2, float f3, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f2, f3};
        fArr[0] = fArr[0] + (view.getScrollX() - view2.getLeft());
        fArr[1] = fArr[1] + (view.getScrollY() - view2.getTop());
        boolean z = fArr[0] >= 0.0f && fArr[1] >= 0.0f && fArr[0] < ((float) view2.getWidth()) && fArr[1] < ((float) view2.getHeight());
        if (z && pointF != null) {
            pointF.set(fArr[0] - f2, fArr[1] - f3);
        }
        return z;
    }

    static {
        float b2 = 1.0f / b(1.0f);
        e = b2;
        f = 1.0f - (b2 * b(1.0f));
    }

    public static int a(float f2) {
        return (int) ((f2 * d) + 0.5f);
    }

    public static float a(int i) {
        return i / d;
    }

    private static float b(float f2) {
        float f3 = f2 * 8.0f;
        if (f3 < 1.0f) {
            return f3 - (1.0f - ((float) Math.exp(-f3)));
        }
        return ((1.0f - ((float) Math.exp(1.0f - f3))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f2) {
        if (this.c == b) {
            float f3 = 1.0f - f2;
            return 1.0f - (f3 * f3);
        }
        float b2 = e * b(f2);
        return b2 > 0.0f ? b2 + f : b2;
    }
}
