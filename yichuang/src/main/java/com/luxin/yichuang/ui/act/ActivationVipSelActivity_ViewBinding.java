package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivationVipSelActivity_ViewBinding implements Unbinder {
    public ActivationVipSelActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ActivationVipSelActivity a;

        public a(ActivationVipSelActivity_ViewBinding activationVipSelActivity_ViewBinding, ActivationVipSelActivity activationVipSelActivity) {
            this.a = activationVipSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ActivationVipSelActivity a;

        public b(ActivationVipSelActivity_ViewBinding activationVipSelActivity_ViewBinding, ActivationVipSelActivity activationVipSelActivity) {
            this.a = activationVipSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ActivationVipSelActivity a;

        public c(ActivationVipSelActivity_ViewBinding activationVipSelActivity_ViewBinding, ActivationVipSelActivity activationVipSelActivity) {
            this.a = activationVipSelActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ActivationVipSelActivity_ViewBinding(ActivationVipSelActivity activationVipSelActivity, View view) {
        this.a = activationVipSelActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, activationVipSelActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_jh_vip_jhm, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, activationVipSelActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_jh_vip_ddh, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, activationVipSelActivity));
    }

    @CallSuper
    public void unbind() {
        if (this.a == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
