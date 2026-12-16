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
public class ControllerYunJinView_ViewBinding implements Unbinder {
    public ControllerYunJinView a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerYunJinView a;

        public a(ControllerYunJinView_ViewBinding controllerYunJinView_ViewBinding, ControllerYunJinView controllerYunJinView) {
            this.a = controllerYunJinView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerYunJinView_ViewBinding(ControllerYunJinView controllerYunJinView, View view) {
        this.a = controllerYunJinView;
        controllerYunJinView.rvYunJin = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_yun_jin, "field 'rvYunJin'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_yun_jin_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerYunJinView));
    }

    @CallSuper
    public void unbind() {
        ControllerYunJinView controllerYunJinView = this.a;
        if (controllerYunJinView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerYunJinView.rvYunJin = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
