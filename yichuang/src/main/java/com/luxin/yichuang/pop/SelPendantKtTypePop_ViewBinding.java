package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelPendantKtTypePop_ViewBinding implements Unbinder {
    public SelPendantKtTypePop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SelPendantKtTypePop a;

        public a(SelPendantKtTypePop_ViewBinding selPendantKtTypePop_ViewBinding, SelPendantKtTypePop selPendantKtTypePop) {
            this.a = selPendantKtTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SelPendantKtTypePop a;

        public b(SelPendantKtTypePop_ViewBinding selPendantKtTypePop_ViewBinding, SelPendantKtTypePop selPendantKtTypePop) {
            this.a = selPendantKtTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SelPendantKtTypePop a;

        public c(SelPendantKtTypePop_ViewBinding selPendantKtTypePop_ViewBinding, SelPendantKtTypePop selPendantKtTypePop) {
            this.a = selPendantKtTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SelPendantKtTypePop a;

        public d(SelPendantKtTypePop_ViewBinding selPendantKtTypePop_ViewBinding, SelPendantKtTypePop selPendantKtTypePop) {
            this.a = selPendantKtTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SelPendantKtTypePop_ViewBinding(SelPendantKtTypePop selPendantKtTypePop, View view) {
        this.a = selPendantKtTypePop;
        View findRequiredView = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, selPendantKtTypePop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_kl, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, selPendantKtTypePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_klan, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, selPendantKtTypePop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.ll_no_kl, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, selPendantKtTypePop));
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
        this.e.setOnClickListener(null);
        this.e = null;
    }
}
