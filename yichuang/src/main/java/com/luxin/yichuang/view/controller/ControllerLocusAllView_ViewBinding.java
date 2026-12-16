package com.luxin.yichuang.view.controller;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerLocusAllView_ViewBinding implements Unbinder {
    public ControllerLocusAllView a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerLocusAllView a;

        public a(ControllerLocusAllView_ViewBinding controllerLocusAllView_ViewBinding, ControllerLocusAllView controllerLocusAllView) {
            this.a = controllerLocusAllView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerLocusAllView a;

        public b(ControllerLocusAllView_ViewBinding controllerLocusAllView_ViewBinding, ControllerLocusAllView controllerLocusAllView) {
            this.a = controllerLocusAllView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerLocusAllView_ViewBinding(ControllerLocusAllView controllerLocusAllView, View view) {
        this.a = controllerLocusAllView;
        controllerLocusAllView.tvTcTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tc_title, "field 'tvTcTitle'", TextView.class);
        controllerLocusAllView.rvRxAllLocus = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_rx_all_locus, "field 'rvRxAllLocus'", RecyclerView.class);
        controllerLocusAllView.tvNoData = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_data, "field 'tvNoData'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_locus_use, "field 'tvLocusUse' and method 'onClick'");
        controllerLocusAllView.tvLocusUse = (TextView) Utils.castView(findRequiredView, R.id.tv_locus_use, "field 'tvLocusUse'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerLocusAllView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_locus_close_tc, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, controllerLocusAllView));
    }

    @CallSuper
    public void unbind() {
        ControllerLocusAllView controllerLocusAllView = this.a;
        if (controllerLocusAllView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerLocusAllView.tvTcTitle = null;
        controllerLocusAllView.rvRxAllLocus = null;
        controllerLocusAllView.tvNoData = null;
        controllerLocusAllView.tvLocusUse = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
