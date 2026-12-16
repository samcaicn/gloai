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
public class StartZbPop_ViewBinding implements Unbinder {
    public StartZbPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f70f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbPop a;

        public a(StartZbPop_ViewBinding startZbPop_ViewBinding, StartZbPop startZbPop) {
            this.a = startZbPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbPop a;

        public b(StartZbPop_ViewBinding startZbPop_ViewBinding, StartZbPop startZbPop) {
            this.a = startZbPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbPop a;

        public c(StartZbPop_ViewBinding startZbPop_ViewBinding, StartZbPop startZbPop) {
            this.a = startZbPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbPop a;

        public d(StartZbPop_ViewBinding startZbPop_ViewBinding, StartZbPop startZbPop) {
            this.a = startZbPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbPop a;

        public e(StartZbPop_ViewBinding startZbPop_ViewBinding, StartZbPop startZbPop) {
            this.a = startZbPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbPop a;

        public f(StartZbPop_ViewBinding startZbPop_ViewBinding, StartZbPop startZbPop) {
            this.a = startZbPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ StartZbPop a;

        public g(StartZbPop_ViewBinding startZbPop_ViewBinding, StartZbPop startZbPop) {
            this.a = startZbPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public StartZbPop_ViewBinding(StartZbPop startZbPop, View view) {
        this.a = startZbPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_dy, "field 'tvBtnDy' and method 'onClick'");
        startZbPop.tvBtnDy = (TextView) Utils.castView(findRequiredView, R.id.tv_btn_dy, "field 'tvBtnDy'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, startZbPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_btn_ks, "field 'tvBtnKs' and method 'onClick'");
        startZbPop.tvBtnKs = (TextView) Utils.castView(findRequiredView2, R.id.tv_btn_ks, "field 'tvBtnKs'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, startZbPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_sph, "field 'tvBtnSph' and method 'onClick'");
        startZbPop.tvBtnSph = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_sph, "field 'tvBtnSph'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, startZbPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_btn_xcx, "field 'tvBtnXcx' and method 'onClick'");
        startZbPop.tvBtnXcx = (TextView) Utils.castView(findRequiredView4, R.id.tv_btn_xcx, "field 'tvBtnXcx'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, startZbPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_btn_more, "field 'tvBtnMore' and method 'onClick'");
        startZbPop.tvBtnMore = (TextView) Utils.castView(findRequiredView5, R.id.tv_btn_more, "field 'tvBtnMore'", TextView.class);
        this.f70f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, startZbPop));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, startZbPop));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_btn_pdd, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, startZbPop));
    }

    @CallSuper
    public void unbind() {
        StartZbPop startZbPop = this.a;
        if (startZbPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        startZbPop.tvBtnDy = null;
        startZbPop.tvBtnKs = null;
        startZbPop.tvBtnSph = null;
        startZbPop.tvBtnXcx = null;
        startZbPop.tvBtnMore = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f70f.setOnClickListener(null);
        this.f70f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}
