package com.luxin.yichuang.view;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantView_ViewBinding implements Unbinder {
    public PendantView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PendantView a;

        public a(PendantView_ViewBinding pendantView_ViewBinding, PendantView pendantView) {
            this.a = pendantView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PendantView a;

        public b(PendantView_ViewBinding pendantView_ViewBinding, PendantView pendantView) {
            this.a = pendantView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PendantView a;

        public c(PendantView_ViewBinding pendantView_ViewBinding, PendantView pendantView) {
            this.a = pendantView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ PendantView a;

        public d(PendantView_ViewBinding pendantView_ViewBinding, PendantView pendantView) {
            this.a = pendantView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PendantView_ViewBinding(PendantView pendantView, View view) {
        this.a = pendantView;
        pendantView.viewPager = (CanScrollViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_stickers, "field 'viewPager'", CanScrollViewPager.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, pendantView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_pendant_view_root, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, pendantView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, pendantView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_pendant_fl_gl, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, pendantView));
    }

    @CallSuper
    public void unbind() {
        PendantView pendantView = this.a;
        if (pendantView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantView.viewPager = null;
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
