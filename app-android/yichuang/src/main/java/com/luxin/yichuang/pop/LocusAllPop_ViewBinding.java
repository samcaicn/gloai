package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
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
public class LocusAllPop_ViewBinding implements Unbinder {
    public LocusAllPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LocusAllPop a;

        public a(LocusAllPop_ViewBinding locusAllPop_ViewBinding, LocusAllPop locusAllPop) {
            this.a = locusAllPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LocusAllPop a;

        public b(LocusAllPop_ViewBinding locusAllPop_ViewBinding, LocusAllPop locusAllPop) {
            this.a = locusAllPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ LocusAllPop a;

        public c(LocusAllPop_ViewBinding locusAllPop_ViewBinding, LocusAllPop locusAllPop) {
            this.a = locusAllPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LocusAllPop_ViewBinding(LocusAllPop locusAllPop, View view) {
        this.a = locusAllPop;
        locusAllPop.llRootView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_root_view, "field 'llRootView'", LinearLayout.class);
        locusAllPop.rvLocusAll = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_locus_all, "field 'rvLocusAll'", RecyclerView.class);
        locusAllPop.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_help, "field 'tvHelp' and method 'onClick'");
        locusAllPop.tvHelp = (TextView) Utils.castView(findRequiredView, R.id.tv_help, "field 'tvHelp'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, locusAllPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_fold, "field 'tvFold' and method 'onClick'");
        locusAllPop.tvFold = (TextView) Utils.castView(findRequiredView2, R.id.tv_fold, "field 'tvFold'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, locusAllPop));
        locusAllPop.flBottomBtn = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_bottom_btn, "field 'flBottomBtn'", FrameLayout.class);
        locusAllPop.flRvRoot = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_rv_root, "field 'flRvRoot'", FrameLayout.class);
        locusAllPop.tvNoData = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_data, "field 'tvNoData'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_sel_locus_use, "field 'tvSelLocusUse' and method 'onClick'");
        locusAllPop.tvSelLocusUse = (TextView) Utils.castView(findRequiredView3, R.id.tv_sel_locus_use, "field 'tvSelLocusUse'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, locusAllPop));
    }

    @CallSuper
    public void unbind() {
        LocusAllPop locusAllPop = this.a;
        if (locusAllPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        locusAllPop.llRootView = null;
        locusAllPop.rvLocusAll = null;
        locusAllPop.tvTitle = null;
        locusAllPop.tvHelp = null;
        locusAllPop.tvFold = null;
        locusAllPop.flBottomBtn = null;
        locusAllPop.flRvRoot = null;
        locusAllPop.tvNoData = null;
        locusAllPop.tvSelLocusUse = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
