package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusEditPop_ViewBinding implements Unbinder {
    public LocusEditPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f55f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LocusEditPop a;

        public a(LocusEditPop_ViewBinding locusEditPop_ViewBinding, LocusEditPop locusEditPop) {
            this.a = locusEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LocusEditPop a;

        public b(LocusEditPop_ViewBinding locusEditPop_ViewBinding, LocusEditPop locusEditPop) {
            this.a = locusEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ LocusEditPop a;

        public c(LocusEditPop_ViewBinding locusEditPop_ViewBinding, LocusEditPop locusEditPop) {
            this.a = locusEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ LocusEditPop a;

        public d(LocusEditPop_ViewBinding locusEditPop_ViewBinding, LocusEditPop locusEditPop) {
            this.a = locusEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ LocusEditPop a;

        public e(LocusEditPop_ViewBinding locusEditPop_ViewBinding, LocusEditPop locusEditPop) {
            this.a = locusEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ LocusEditPop a;

        public f(LocusEditPop_ViewBinding locusEditPop_ViewBinding, LocusEditPop locusEditPop) {
            this.a = locusEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ LocusEditPop a;

        public g(LocusEditPop_ViewBinding locusEditPop_ViewBinding, LocusEditPop locusEditPop) {
            this.a = locusEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LocusEditPop_ViewBinding(LocusEditPop locusEditPop, View view) {
        this.a = locusEditPop;
        locusEditPop.tvLocusName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_locus_name, "field 'tvLocusName'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_locus_edit, "field 'tvLocusEdit' and method 'onClick'");
        locusEditPop.tvLocusEdit = (TextView) Utils.castView(findRequiredView, R.id.tv_locus_edit, "field 'tvLocusEdit'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, locusEditPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_locus_change_index, "field 'tvLocusChangeIndex' and method 'onClick'");
        locusEditPop.tvLocusChangeIndex = (TextView) Utils.castView(findRequiredView2, R.id.tv_locus_change_index, "field 'tvLocusChangeIndex'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, locusEditPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_locus_locus_del, "field 'tvLocusDel' and method 'onClick'");
        locusEditPop.tvLocusDel = (TextView) Utils.castView(findRequiredView3, R.id.tv_locus_locus_del, "field 'tvLocusDel'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, locusEditPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_rename, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, locusEditPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.f55f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, locusEditPop));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_locus_locus_use_cj, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, locusEditPop));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_locus_locus_copy, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, locusEditPop));
    }

    @CallSuper
    public void unbind() {
        LocusEditPop locusEditPop = this.a;
        if (locusEditPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        locusEditPop.tvLocusName = null;
        locusEditPop.tvLocusEdit = null;
        locusEditPop.tvLocusChangeIndex = null;
        locusEditPop.tvLocusDel = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f55f.setOnClickListener(null);
        this.f55f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}
