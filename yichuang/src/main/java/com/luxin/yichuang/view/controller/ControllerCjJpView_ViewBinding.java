package com.luxin.yichuang.view.controller;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerCjJpView_ViewBinding implements Unbinder {
    public ControllerCjJpView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f206f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerCjJpView a;

        public a(ControllerCjJpView_ViewBinding controllerCjJpView_ViewBinding, ControllerCjJpView controllerCjJpView) {
            this.a = controllerCjJpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerCjJpView a;

        public b(ControllerCjJpView_ViewBinding controllerCjJpView_ViewBinding, ControllerCjJpView controllerCjJpView) {
            this.a = controllerCjJpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerCjJpView a;

        public c(ControllerCjJpView_ViewBinding controllerCjJpView_ViewBinding, ControllerCjJpView controllerCjJpView) {
            this.a = controllerCjJpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerCjJpView a;

        public d(ControllerCjJpView_ViewBinding controllerCjJpView_ViewBinding, ControllerCjJpView controllerCjJpView) {
            this.a = controllerCjJpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerCjJpView a;

        public e(ControllerCjJpView_ViewBinding controllerCjJpView_ViewBinding, ControllerCjJpView controllerCjJpView) {
            this.a = controllerCjJpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerCjJpView a;

        public f(ControllerCjJpView_ViewBinding controllerCjJpView_ViewBinding, ControllerCjJpView controllerCjJpView) {
            this.a = controllerCjJpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerCjJpView a;

        public g(ControllerCjJpView_ViewBinding controllerCjJpView_ViewBinding, ControllerCjJpView controllerCjJpView) {
            this.a = controllerCjJpView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerCjJpView_ViewBinding(ControllerCjJpView controllerCjJpView, View view) {
        this.a = controllerCjJpView;
        controllerCjJpView.llJpView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_jp_view, "field 'llJpView'", LinearLayout.class);
        controllerCjJpView.rlPopSaveTc = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_pop_save_tc, "field 'rlPopSaveTc'", RelativeLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_th_cur_cj, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerCjJpView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_th_cur_cjz, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, controllerCjJpView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_set_new_cj, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, controllerCjJpView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_set_new_cj_copy, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, controllerCjJpView));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_close_jp, "method 'onClick'");
        this.f206f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, controllerCjJpView));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_use_to, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, controllerCjJpView));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_no_use_to, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, controllerCjJpView));
    }

    @CallSuper
    public void unbind() {
        ControllerCjJpView controllerCjJpView = this.a;
        if (controllerCjJpView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerCjJpView.llJpView = null;
        controllerCjJpView.rlPopSaveTc = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f206f.setOnClickListener(null);
        this.f206f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}
