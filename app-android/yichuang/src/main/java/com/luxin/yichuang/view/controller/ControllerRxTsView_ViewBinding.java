package com.luxin.yichuang.view.controller;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerRxTsView_ViewBinding implements Unbinder {
    public ControllerRxTsView a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerRxTsView a;

        public a(ControllerRxTsView_ViewBinding controllerRxTsView_ViewBinding, ControllerRxTsView controllerRxTsView) {
            this.a = controllerRxTsView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerRxTsView a;

        public b(ControllerRxTsView_ViewBinding controllerRxTsView_ViewBinding, ControllerRxTsView controllerRxTsView) {
            this.a = controllerRxTsView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerRxTsView_ViewBinding(ControllerRxTsView controllerRxTsView, View view) {
        this.a = controllerRxTsView;
        controllerRxTsView.rvTs = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_ts, "field 'rvTs'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_yun_jin_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerRxTsView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_ts_pz, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, controllerRxTsView));
    }

    @CallSuper
    public void unbind() {
        ControllerRxTsView controllerRxTsView = this.a;
        if (controllerRxTsView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerRxTsView.rvTs = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
