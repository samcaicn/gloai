package com.lynx.tasm.behavior.ui.list;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.lynx.react.bridge.Callback;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.list.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: ListScroller.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private static int a = 80;
    private final RecyclerView b;
    private a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context, RecyclerView recyclerView) {
        a = a(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics());
        this.b = recyclerView;
        this.c = new a(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        a(i, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2, Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar = this.c;
        if (aVar != null && aVar.i) {
            if (UIList.f) {
                LLog.e("UIList", "ListScroller scrollToPositionSmoothly is scrolling ");
            }
            if (callback2 != null) {
                callback2.invoke(1, "dumplicated, scrollToPositionSmoothly is working");
                return;
            }
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.b.getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).scrollToPositionWithOffset(i, i2);
        } else if (ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class)) {
            ((StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).scrollToPositionWithOffset(i, i2);
        }
        if (callback2 != null) {
            callback2.invoke(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, String str, int i2, Callback callback) {
        this.c.a(i, str, i2, (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListScroller.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements Runnable {
        private WeakReference<RecyclerView> a;
        private int c;
        private String d;
        private int e;
        private int f;
        private int g;
        private RecyclerView.SimpleOnItemTouchListener j = new RecyclerView.SimpleOnItemTouchListener() { // from class: com.lynx.tasm.behavior.ui.list.f.a.1
            public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                a.this.i = false;
                return false;
            }
        };
        private Callback b = null;
        private View h = null;
        private boolean i = false;

        a(RecyclerView recyclerView) {
            this.a = new WeakReference<>(recyclerView);
        }

        void a(int i, String str, int i2, Callback callback) {
            Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(this.a.get(), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (recyclerView == null || recyclerView.getLayoutManager() == null || recyclerView.getChildCount() == 0) {
                this.i = false;
                callback2.invoke(4, "can not scroll before init");
                return;
            }
            this.b = callback2;
            this.c = i;
            this.d = str;
            this.e = i2;
            this.h = null;
            if (this.i) {
                return;
            }
            this.i = true;
            recyclerView.stopScroll();
            recyclerView.stopNestedScroll();
            recyclerView.addOnItemTouchListener(this.j);
            recyclerView.post(this);
        }

        private void a() {
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(this.a.get(), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.i = false;
            if (recyclerView != null) {
                recyclerView.removeOnItemTouchListener(this.j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(this.a.get(), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (recyclerView == null || recyclerView.getLayoutManager() == null || recyclerView.getChildCount() == 0) {
                a();
                return;
            }
            if (!this.i) {
                this.b.invoke(0);
                a();
            } else if (a(recyclerView)) {
                recyclerView.post(this);
            } else {
                a();
            }
        }

        private boolean a(RecyclerView recyclerView) {
            int i;
            int min = Math.min(this.c, recyclerView.getLayoutManager().getItemCount() - 1);
            this.c = min;
            this.c = Math.max(min, 0);
            if (!c(recyclerView)) {
                return true;
            }
            d(recyclerView);
            if (this.h == null) {
                int i2 = this.f;
                int i3 = this.c;
                int i4 = i2 > i3 ? -1 : 1;
                int i5 = this.g;
                int i6 = (i5 - i2) + 1;
                int i7 = i4 == -1 ? i2 - i3 : i3 - i5;
                if (!a(recyclerView, i7, (recyclerView.getHeight() * i7) / i6)) {
                    i = Math.min(recyclerView.getHeight(), f.a * i7) * i4;
                } else {
                    int i8 = this.f;
                    int i9 = this.c;
                    if (i8 <= i9) {
                        i8 = this.g;
                    }
                    recyclerView.scrollToPosition(((i8 - i9) / 2) + i9);
                    return true;
                }
            } else {
                int b = b(recyclerView);
                if (b != 0) {
                    int min2 = Math.min(Math.max(Math.abs(b) / 3, 1), f.a);
                    i = b > 0 ? min2 : -min2;
                    if (this.h.getHeight() == 0 && i == 1) {
                        this.b.invoke(0);
                        return false;
                    }
                } else {
                    this.b.invoke(0);
                    return false;
                }
            }
            boolean c = f.c(recyclerView, i);
            if (!c) {
                this.b.invoke(4, "can not scroll when come to border");
            }
            return c;
        }

        private boolean a(RecyclerView recyclerView, int i, int i2) {
            return i > 30 && i2 > recyclerView.getHeight() * 10;
        }

        private int b(RecyclerView recyclerView) {
            if (this.h == null) {
                return 0;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int decoratedTop = layoutManager.getDecoratedTop(this.h);
            int decoratedMeasuredHeight = layoutManager.getDecoratedMeasuredHeight(this.h);
            int height = (layoutManager.getHeight() - layoutManager.getPaddingTop()) - layoutManager.getPaddingBottom();
            if (TextUtils.equals(this.d, "middle")) {
                return decoratedTop - ((this.e + layoutManager.getPaddingTop()) + ((height - decoratedMeasuredHeight) / 2));
            }
            if (TextUtils.equals(this.d, "bottom")) {
                return decoratedTop - (((this.e + layoutManager.getPaddingTop()) + height) - decoratedMeasuredHeight);
            }
            return decoratedTop - (this.e + layoutManager.getPaddingTop());
        }

        private boolean c(RecyclerView recyclerView) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                h.a aVar = (h.a) ZeusTransformUtils.preCheckCast(recyclerView.getChildAt(i), h.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar.a != 3 && ((h) ZeusTransformUtils.preCheckCast(recyclerView.getChildViewHolder(aVar), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b() != null) {
                    return false;
                }
            }
            return true;
        }

        private void d(RecyclerView recyclerView) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int childCount = recyclerView.getChildCount();
            this.f = layoutManager.getItemCount();
            this.g = 0;
            for (int i = 0; i < childCount; i++) {
                h.a aVar = (h.a) ZeusTransformUtils.preCheckCast(recyclerView.getChildAt(i), h.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int viewLayoutPosition = ((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(aVar.getLayoutParams(), RecyclerView.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getViewLayoutPosition();
                this.g = Math.max(viewLayoutPosition, this.g);
                this.f = Math.min(viewLayoutPosition, this.f);
                if (viewLayoutPosition == this.c) {
                    this.h = aVar;
                    return;
                }
            }
        }
    }

    private int a(DisplayMetrics displayMetrics) {
        return displayMetrics.densityDpi / 4;
    }

    private static boolean b(RecyclerView recyclerView, int i) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int childCount = recyclerView.getChildCount();
        boolean z = recyclerView.findViewHolderForLayoutPosition(0) != null;
        boolean z2 = recyclerView.findViewHolderForLayoutPosition(layoutManager.getItemCount() - 1) != null;
        if ((z && -1 == i) || (z2 && 1 == i)) {
            int i2 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            int i3 = Integer.MIN_VALUE;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = recyclerView.getChildAt(i4);
                i2 = Math.min(layoutManager.getDecoratedTop(childAt), i2);
                i3 = Math.max(layoutManager.getDecoratedBottom(childAt), i3);
            }
            return (z && -1 == i) ? i2 < layoutManager.getPaddingTop() : (z2 && 1 == i && i3 <= layoutManager.getHeight() - layoutManager.getPaddingBottom()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(RecyclerView recyclerView, int i) {
        if (i == 0) {
            return false;
        }
        if (!b(recyclerView, i > 0 ? 1 : -1)) {
            return false;
        }
        recyclerView.scrollBy(0, i);
        return true;
    }
}
