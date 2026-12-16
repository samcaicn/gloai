package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierGjDuiQiPop_ViewBinding implements Unbinder {
    public TierGjDuiQiPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TierGjDuiQiPop a;

        public a(TierGjDuiQiPop_ViewBinding tierGjDuiQiPop_ViewBinding, TierGjDuiQiPop tierGjDuiQiPop) {
            this.a = tierGjDuiQiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TierGjDuiQiPop a;

        public b(TierGjDuiQiPop_ViewBinding tierGjDuiQiPop_ViewBinding, TierGjDuiQiPop tierGjDuiQiPop) {
            this.a = tierGjDuiQiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TierGjDuiQiPop a;

        public c(TierGjDuiQiPop_ViewBinding tierGjDuiQiPop_ViewBinding, TierGjDuiQiPop tierGjDuiQiPop) {
            this.a = tierGjDuiQiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TierGjDuiQiPop_ViewBinding(TierGjDuiQiPop tierGjDuiQiPop, View view) {
        this.a = tierGjDuiQiPop;
        tierGjDuiQiPop.ivGjCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_gj_cover, "field 'ivGjCover'", ImageView.class);
        tierGjDuiQiPop.tvGjName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gj_name, "field 'tvGjName'", TextView.class);
        tierGjDuiQiPop.rvCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_cj, "field 'rvCj'", RecyclerView.class);
        tierGjDuiQiPop.rvTier = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tier, "field 'rvTier'", RecyclerView.class);
        tierGjDuiQiPop.flGjRootView = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_gj_root_view, "field 'flGjRootView'", FrameLayout.class);
        tierGjDuiQiPop.rvGj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_gj, "field 'rvGj'", RecyclerView.class);
        tierGjDuiQiPop.tvNoGj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_gj, "field 'tvNoGj'", TextView.class);
        tierGjDuiQiPop.llRx = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_rx, "field 'llRx'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tierGjDuiQiPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_dui_qi_rx, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tierGjDuiQiPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_help, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tierGjDuiQiPop));
    }

    @CallSuper
    public void unbind() {
        TierGjDuiQiPop tierGjDuiQiPop = this.a;
        if (tierGjDuiQiPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tierGjDuiQiPop.ivGjCover = null;
        tierGjDuiQiPop.tvGjName = null;
        tierGjDuiQiPop.rvCj = null;
        tierGjDuiQiPop.rvTier = null;
        tierGjDuiQiPop.flGjRootView = null;
        tierGjDuiQiPop.rvGj = null;
        tierGjDuiQiPop.tvNoGj = null;
        tierGjDuiQiPop.llRx = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
