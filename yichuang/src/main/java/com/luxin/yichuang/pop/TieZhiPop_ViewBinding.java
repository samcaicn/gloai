package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiPop_ViewBinding implements Unbinder {
    public TieZhiPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f77f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TieZhiPop a;

        public a(TieZhiPop_ViewBinding tieZhiPop_ViewBinding, TieZhiPop tieZhiPop) {
            this.a = tieZhiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TieZhiPop a;

        public b(TieZhiPop_ViewBinding tieZhiPop_ViewBinding, TieZhiPop tieZhiPop) {
            this.a = tieZhiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TieZhiPop a;

        public c(TieZhiPop_ViewBinding tieZhiPop_ViewBinding, TieZhiPop tieZhiPop) {
            this.a = tieZhiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TieZhiPop a;

        public d(TieZhiPop_ViewBinding tieZhiPop_ViewBinding, TieZhiPop tieZhiPop) {
            this.a = tieZhiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ TieZhiPop a;

        public e(TieZhiPop_ViewBinding tieZhiPop_ViewBinding, TieZhiPop tieZhiPop) {
            this.a = tieZhiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ TieZhiPop a;

        public f(TieZhiPop_ViewBinding tieZhiPop_ViewBinding, TieZhiPop tieZhiPop) {
            this.a = tieZhiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ TieZhiPop a;

        public g(TieZhiPop_ViewBinding tieZhiPop_ViewBinding, TieZhiPop tieZhiPop) {
            this.a = tieZhiPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TieZhiPop_ViewBinding(TieZhiPop tieZhiPop, View view) {
        this.a = tieZhiPop;
        tieZhiPop.llContent = (LinearLayout) Utils.findRequiredViewAsType(view, 2131363080, "field 'llContent'", LinearLayout.class);
        tieZhiPop.rvRelevancePendant = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_relevance_pendant, "field 'rvRelevancePendant'", RecyclerView.class);
        tieZhiPop.llHaveTz = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_have_tz, "field 'llHaveTz'", LinearLayout.class);
        tieZhiPop.llNoTz = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_no_tz, "field 'llNoTz'", LinearLayout.class);
        tieZhiPop.flNoSelTransitionsContainer = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_no_sel_transitions_container, "field 'flNoSelTransitionsContainer'", FrameLayout.class);
        tieZhiPop.llSelTransitionsContainer = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_sel_transitions_container, "field 'llSelTransitionsContainer'", LinearLayout.class);
        tieZhiPop.tvSetInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_set_info, "field 'tvSetInfo'", TextView.class);
        tieZhiPop.tvInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_info, "field 'tvInfo'", TextView.class);
        tieZhiPop.llClassify = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_classify, "field 'llClassify'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_add_tz, "field 'llAddTz' and method 'onClick'");
        tieZhiPop.llAddTz = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_add_tz, "field 'llAddTz'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tieZhiPop));
        tieZhiPop.rvTzClassify = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tz_classify, "field 'rvTzClassify'", RecyclerView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_tie_zhi_set, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tieZhiPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tieZhiPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_btn_transitions_settings, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, tieZhiPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.ll_add_tz2, "method 'onClick'");
        this.f77f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, tieZhiPop));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_pendant_fl_gl, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, tieZhiPop));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.iv_help, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, tieZhiPop));
    }

    @CallSuper
    public void unbind() {
        TieZhiPop tieZhiPop = this.a;
        if (tieZhiPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tieZhiPop.llContent = null;
        tieZhiPop.rvRelevancePendant = null;
        tieZhiPop.llHaveTz = null;
        tieZhiPop.llNoTz = null;
        tieZhiPop.flNoSelTransitionsContainer = null;
        tieZhiPop.llSelTransitionsContainer = null;
        tieZhiPop.tvSetInfo = null;
        tieZhiPop.tvInfo = null;
        tieZhiPop.llClassify = null;
        tieZhiPop.llAddTz = null;
        tieZhiPop.rvTzClassify = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f77f.setOnClickListener(null);
        this.f77f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}
