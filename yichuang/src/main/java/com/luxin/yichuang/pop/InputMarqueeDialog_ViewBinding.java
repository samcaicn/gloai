package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class InputMarqueeDialog_ViewBinding implements Unbinder {
    public InputMarqueeDialog a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f39f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public a(InputMarqueeDialog_ViewBinding inputMarqueeDialog_ViewBinding, InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public b(InputMarqueeDialog_ViewBinding inputMarqueeDialog_ViewBinding, InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public c(InputMarqueeDialog_ViewBinding inputMarqueeDialog_ViewBinding, InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public d(InputMarqueeDialog_ViewBinding inputMarqueeDialog_ViewBinding, InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public e(InputMarqueeDialog_ViewBinding inputMarqueeDialog_ViewBinding, InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public InputMarqueeDialog_ViewBinding(InputMarqueeDialog inputMarqueeDialog, View view) {
        this.a = inputMarqueeDialog;
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, inputMarqueeDialog));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, inputMarqueeDialog));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_cr_hh, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, inputMarqueeDialog));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_cr_yqm, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, inputMarqueeDialog));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_paste, "method 'onClick'");
        this.f39f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, inputMarqueeDialog));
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
        this.f39f.setOnClickListener(null);
        this.f39f = null;
    }
}
