package com.lynx.tasm.behavior.ui.list;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ListLayoutManager {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        float a();
    }

    private static int a(int i, int i2, int i3, int i4) {
        int i5 = i - i2;
        if (i5 <= 0) {
            return 0;
        }
        int i6 = i4 + i3;
        int i7 = i5 - i6;
        if (i7 >= 0) {
            return i3;
        }
        return i3 + ((int) (i7 * (i3 / i6)));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ListLinearLayoutManager extends LinearLayoutManager implements a {
        private UIList a;
        private float b;

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public ListLinearLayoutManager(Context context, UIList uIList) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a = uIList;
        }

        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            if (this.a.c().a(((RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getViewAdapterPosition())) {
                ListLayoutManager.b(this, view, i2, i4);
            } else {
                super.layoutDecoratedWithMargins(view, i, i2, i3, i4);
            }
        }

        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            this.a.e();
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.a
        public float a() {
            return this.b;
        }

        public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            this.b = super.scrollVerticallyBy(i, recycler, state);
            this.a.c.a(i, (int) this.b);
            return (int) this.b;
        }

        public boolean canScrollVertically() {
            if (this.a.d) {
                return super.canScrollVertically();
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ListGridLayoutManager extends GridLayoutManager implements a {
        private UIList a;
        private int b;
        private float c;

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public ListGridLayoutManager(Context context, int i, int i2, UIList uIList) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
            this.b = i2;
            this.a = uIList;
        }

        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            if (((GridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), GridLayoutManager.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpanSize() != getSpanCount()) {
                int b = ListLayoutManager.b(this.a, getSpanCount(), this.b, i, i3);
                super.layoutDecoratedWithMargins(view, b, i2, b + view.getMeasuredWidth(), i4);
            } else {
                ListLayoutManager.b(this, view, i2, i4);
            }
        }

        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            this.a.e();
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.a
        public float a() {
            return this.c;
        }

        public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            this.c = super.scrollVerticallyBy(i, recycler, state);
            this.a.c.a(i, (int) this.c);
            return (int) this.c;
        }

        public boolean canScrollVertically() {
            if (this.a.d) {
                return super.canScrollVertically();
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends StaggeredGridLayoutManager implements a {
        private UIList a;
        private int b;
        private float c;

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public b(int i, int i2, int i3, UIList uIList) {
            super(i, i3);
            this.b = i2;
            this.a = uIList;
        }

        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            if (!((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), StaggeredGridLayoutManager.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isFullSpan()) {
                int b = ListLayoutManager.b(this.a, getSpanCount(), this.b, i, i3);
                super.layoutDecoratedWithMargins(view, b, i2, b + view.getMeasuredWidth(), i4);
            } else {
                ListLayoutManager.b(this, view, i2, i4);
            }
        }

        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            this.a.e();
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.a
        public float a() {
            return this.c;
        }

        public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                int scrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
                this.a.c.a(i, scrollVerticallyBy);
                return scrollVerticallyBy;
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        public boolean canScrollVertically() {
            if (this.a.d) {
                return super.canScrollVertically();
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(RecyclerView.LayoutManager layoutManager, View view, int i, int i2) {
        int a2 = a(layoutManager.getWidth(), view.getMeasuredWidth(), layoutManager.getPaddingLeft(), layoutManager.getPaddingRight());
        view.layout(a2, i, view.getMeasuredWidth() + a2, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(UIList uIList, int i, int i2, int i3, int i4) {
        if (i2 <= 0) {
            return i3;
        }
        return ((i2 + (i4 - i3)) * ((i3 - uIList.getPaddingLeft()) / (((uIList.getWidth() - uIList.getPaddingLeft()) - uIList.getPaddingRight()) / i))) + uIList.getPaddingLeft();
    }
}
