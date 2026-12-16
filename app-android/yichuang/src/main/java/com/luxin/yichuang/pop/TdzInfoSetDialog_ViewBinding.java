package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdzInfoSetDialog_ViewBinding implements Unbinder {
    public TdzInfoSetDialog a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdzInfoSetDialog a;

        public a(TdzInfoSetDialog_ViewBinding tdzInfoSetDialog_ViewBinding, TdzInfoSetDialog tdzInfoSetDialog) {
            this.a = tdzInfoSetDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TdzInfoSetDialog a;

        public b(TdzInfoSetDialog_ViewBinding tdzInfoSetDialog_ViewBinding, TdzInfoSetDialog tdzInfoSetDialog) {
            this.a = tdzInfoSetDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TdzInfoSetDialog_ViewBinding(TdzInfoSetDialog tdzInfoSetDialog, View view) {
        this.a = tdzInfoSetDialog;
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdzInfoSetDialog));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tdzInfoSetDialog));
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
    }
}
