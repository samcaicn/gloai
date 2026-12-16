package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginSetMmTipPop_ViewBinding implements Unbinder {
    public LoginSetMmTipPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LoginSetMmTipPop a;

        public a(LoginSetMmTipPop_ViewBinding loginSetMmTipPop_ViewBinding, LoginSetMmTipPop loginSetMmTipPop) {
            this.a = loginSetMmTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LoginSetMmTipPop_ViewBinding(LoginSetMmTipPop loginSetMmTipPop, View view) {
        this.a = loginSetMmTipPop;
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, loginSetMmTipPop));
    }

    @CallSuper
    public void unbind() {
        if (this.a == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
