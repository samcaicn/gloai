package com.luxin.yichuang.view.controller;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerTieZhiView_ViewBinding implements Unbinder {
    public ControllerTieZhiView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerTieZhiView a;

        public a(ControllerTieZhiView_ViewBinding controllerTieZhiView_ViewBinding, ControllerTieZhiView controllerTieZhiView) {
            this.a = controllerTieZhiView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerTieZhiView a;

        public b(ControllerTieZhiView_ViewBinding controllerTieZhiView_ViewBinding, ControllerTieZhiView controllerTieZhiView) {
            this.a = controllerTieZhiView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerTieZhiView a;

        public c(ControllerTieZhiView_ViewBinding controllerTieZhiView_ViewBinding, ControllerTieZhiView controllerTieZhiView) {
            this.a = controllerTieZhiView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerTieZhiView a;

        public d(ControllerTieZhiView_ViewBinding controllerTieZhiView_ViewBinding, ControllerTieZhiView controllerTieZhiView) {
            this.a = controllerTieZhiView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerTieZhiView_ViewBinding(ControllerTieZhiView controllerTieZhiView, View view) {
        this.a = controllerTieZhiView;
        controllerTieZhiView.tvShowLoopDes = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_show_loop_des, "field 'tvShowLoopDes'", TextView.class);
        controllerTieZhiView.ivBtnPendantSound = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_btn_pendant_sound, "field 'ivBtnPendantSound'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_pendant_hide, "field 'tvBtnPendantHide' and method 'onClick'");
        controllerTieZhiView.tvBtnPendantHide = (TextView) Utils.castView(findRequiredView, R.id.tv_btn_pendant_hide, "field 'tvBtnPendantHide'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerTieZhiView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_btn_pendant_pause_play, "field 'tvBtnPendantPausePlay' and method 'onClick'");
        controllerTieZhiView.tvBtnPendantPausePlay = (TextView) Utils.castView(findRequiredView2, R.id.tv_btn_pendant_pause_play, "field 'tvBtnPendantPausePlay'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, controllerTieZhiView));
        controllerTieZhiView.rvTzClassify = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tz_classify, "field 'rvTzClassify'", RecyclerView.class);
        controllerTieZhiView.rvTieZhi = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tie_zhi, "field 'rvTieZhi'", RecyclerView.class);
        controllerTieZhiView.rgTzRxUpDown = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_tz_rx_up_down, "field 'rgTzRxUpDown'", RadioGroup.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_btn_pendant_sound, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, controllerTieZhiView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_btn_change_pendant, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, controllerTieZhiView));
    }

    @CallSuper
    public void unbind() {
        ControllerTieZhiView controllerTieZhiView = this.a;
        if (controllerTieZhiView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerTieZhiView.tvShowLoopDes = null;
        controllerTieZhiView.ivBtnPendantSound = null;
        controllerTieZhiView.tvBtnPendantHide = null;
        controllerTieZhiView.tvBtnPendantPausePlay = null;
        controllerTieZhiView.rvTzClassify = null;
        controllerTieZhiView.rvTieZhi = null;
        controllerTieZhiView.rgTzRxUpDown = null;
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
