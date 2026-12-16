package com.luxin.yichuang.view.controller;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerSelCjzCjView_ViewBinding implements Unbinder {
    public ControllerSelCjzCjView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerSelCjzCjView a;

        public a(ControllerSelCjzCjView_ViewBinding controllerSelCjzCjView_ViewBinding, ControllerSelCjzCjView controllerSelCjzCjView) {
            this.a = controllerSelCjzCjView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerSelCjzCjView a;

        public b(ControllerSelCjzCjView_ViewBinding controllerSelCjzCjView_ViewBinding, ControllerSelCjzCjView controllerSelCjzCjView) {
            this.a = controllerSelCjzCjView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerSelCjzCjView a;

        public c(ControllerSelCjzCjView_ViewBinding controllerSelCjzCjView_ViewBinding, ControllerSelCjzCjView controllerSelCjzCjView) {
            this.a = controllerSelCjzCjView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerSelCjzCjView a;

        public d(ControllerSelCjzCjView_ViewBinding controllerSelCjzCjView_ViewBinding, ControllerSelCjzCjView controllerSelCjzCjView) {
            this.a = controllerSelCjzCjView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerSelCjzCjView_ViewBinding(ControllerSelCjzCjView controllerSelCjzCjView, View view) {
        this.a = controllerSelCjzCjView;
        controllerSelCjzCjView.tvCjzName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cjz_name, "field 'tvCjzName'", TextView.class);
        controllerSelCjzCjView.rvCjzCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_cjz_cj, "field 'rvCjzCj'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.fl_one_use_show, "field 'flOneUseShow' and method 'onClick'");
        controllerSelCjzCjView.flOneUseShow = (FrameLayout) Utils.castView(findRequiredView, R.id.fl_one_use_show, "field 'flOneUseShow'", FrameLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerSelCjzCjView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_cj_cover_help, "field 'ivCjCoverHelp' and method 'onClick'");
        controllerSelCjzCjView.ivCjCoverHelp = (ImageView) Utils.castView(findRequiredView2, R.id.iv_cj_cover_help, "field 'ivCjCoverHelp'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, controllerSelCjzCjView));
        controllerSelCjzCjView.tvCjNameHelp = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cj_name_help, "field 'tvCjNameHelp'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_close_pop, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, controllerSelCjzCjView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.iv_zd, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, controllerSelCjzCjView));
    }

    @CallSuper
    public void unbind() {
        ControllerSelCjzCjView controllerSelCjzCjView = this.a;
        if (controllerSelCjzCjView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerSelCjzCjView.tvCjzName = null;
        controllerSelCjzCjView.rvCjzCj = null;
        controllerSelCjzCjView.flOneUseShow = null;
        controllerSelCjzCjView.ivCjCoverHelp = null;
        controllerSelCjzCjView.tvCjNameHelp = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}
