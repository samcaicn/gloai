package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class StartZbTipPop_ViewBinding implements Unbinder {
    public StartZbTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbTipPop a;

        public a(StartZbTipPop_ViewBinding startZbTipPop_ViewBinding, StartZbTipPop startZbTipPop) {
            this.a = startZbTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbTipPop a;

        public b(StartZbTipPop_ViewBinding startZbTipPop_ViewBinding, StartZbTipPop startZbTipPop) {
            this.a = startZbTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public StartZbTipPop_ViewBinding(StartZbTipPop startZbTipPop, View view) {
        this.a = startZbTipPop;
        startZbTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        startZbTipPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, startZbTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "field 'tvCancel' and method 'onClick'");
        startZbTipPop.tvCancel = (TextView) Utils.castView(findRequiredView2, 2131364579, "field 'tvCancel'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, startZbTipPop));
    }

    @CallSuper
    public void unbind() {
        StartZbTipPop startZbTipPop = this.a;
        if (startZbTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        startZbTipPop.tvTipContent = null;
        startZbTipPop.tvAffirm = null;
        startZbTipPop.tvCancel = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
