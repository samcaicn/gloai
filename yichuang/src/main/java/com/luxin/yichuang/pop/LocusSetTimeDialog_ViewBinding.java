package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusSetTimeDialog_ViewBinding implements Unbinder {
    public LocusSetTimeDialog a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LocusSetTimeDialog a;

        public a(LocusSetTimeDialog_ViewBinding locusSetTimeDialog_ViewBinding, LocusSetTimeDialog locusSetTimeDialog) {
            this.a = locusSetTimeDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LocusSetTimeDialog a;

        public b(LocusSetTimeDialog_ViewBinding locusSetTimeDialog_ViewBinding, LocusSetTimeDialog locusSetTimeDialog) {
            this.a = locusSetTimeDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LocusSetTimeDialog_ViewBinding(LocusSetTimeDialog locusSetTimeDialog, View view) {
        this.a = locusSetTimeDialog;
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, locusSetTimeDialog));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, locusSetTimeDialog));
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
