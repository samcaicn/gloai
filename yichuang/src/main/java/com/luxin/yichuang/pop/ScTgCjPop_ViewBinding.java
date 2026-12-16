package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgCjPop_ViewBinding implements Unbinder {
    public ScTgCjPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgCjPop a;

        public a(ScTgCjPop_ViewBinding scTgCjPop_ViewBinding, ScTgCjPop scTgCjPop) {
            this.a = scTgCjPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgCjPop a;

        public b(ScTgCjPop_ViewBinding scTgCjPop_ViewBinding, ScTgCjPop scTgCjPop) {
            this.a = scTgCjPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgCjPop a;

        public c(ScTgCjPop_ViewBinding scTgCjPop_ViewBinding, ScTgCjPop scTgCjPop) {
            this.a = scTgCjPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScTgCjPop_ViewBinding(ScTgCjPop scTgCjPop, View view) {
        this.a = scTgCjPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_sel_cj, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgCjPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_sel_photo, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scTgCjPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scTgCjPop));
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
