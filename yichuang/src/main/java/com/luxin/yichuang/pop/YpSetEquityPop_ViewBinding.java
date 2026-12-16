package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpSetEquityPop_ViewBinding implements Unbinder {
    public YpSetEquityPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f87f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetEquityPop a;

        public a(YpSetEquityPop_ViewBinding ypSetEquityPop_ViewBinding, YpSetEquityPop ypSetEquityPop) {
            this.a = ypSetEquityPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetEquityPop a;

        public b(YpSetEquityPop_ViewBinding ypSetEquityPop_ViewBinding, YpSetEquityPop ypSetEquityPop) {
            this.a = ypSetEquityPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetEquityPop a;

        public c(YpSetEquityPop_ViewBinding ypSetEquityPop_ViewBinding, YpSetEquityPop ypSetEquityPop) {
            this.a = ypSetEquityPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetEquityPop a;

        public d(YpSetEquityPop_ViewBinding ypSetEquityPop_ViewBinding, YpSetEquityPop ypSetEquityPop) {
            this.a = ypSetEquityPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetEquityPop a;

        public e(YpSetEquityPop_ViewBinding ypSetEquityPop_ViewBinding, YpSetEquityPop ypSetEquityPop) {
            this.a = ypSetEquityPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ YpSetEquityPop a;

        public f(YpSetEquityPop_ViewBinding ypSetEquityPop_ViewBinding, YpSetEquityPop ypSetEquityPop) {
            this.a = ypSetEquityPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YpSetEquityPop_ViewBinding(YpSetEquityPop ypSetEquityPop, View view) {
        this.a = ypSetEquityPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.fl_equity1, "field 'flEquity1' and method 'onClick'");
        ypSetEquityPop.flEquity1 = (FrameLayout) Utils.castView(findRequiredView, R.id.fl_equity1, "field 'flEquity1'", FrameLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ypSetEquityPop));
        ypSetEquityPop.ivEquitySel1 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_equity_sel1, "field 'ivEquitySel1'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_equity2, "field 'flEquity2' and method 'onClick'");
        ypSetEquityPop.flEquity2 = (FrameLayout) Utils.castView(findRequiredView2, R.id.fl_equity2, "field 'flEquity2'", FrameLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ypSetEquityPop));
        ypSetEquityPop.ivEquitySel2 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_equity_sel2, "field 'ivEquitySel2'", ImageView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_equity_pt, "field 'flEquityPt' and method 'onClick'");
        ypSetEquityPop.flEquityPt = (FrameLayout) Utils.castView(findRequiredView3, R.id.fl_equity_pt, "field 'flEquityPt'", FrameLayout.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ypSetEquityPop));
        ypSetEquityPop.ivEquitySelPt = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_equity_sel_pt, "field 'ivEquitySelPt'", ImageView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.fl_equity3, "field 'flEquity3' and method 'onClick'");
        ypSetEquityPop.flEquity3 = (FrameLayout) Utils.castView(findRequiredView4, R.id.fl_equity3, "field 'flEquity3'", FrameLayout.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, ypSetEquityPop));
        ypSetEquityPop.ivEquitySel3 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_equity_sel3, "field 'ivEquitySel3'", ImageView.class);
        ypSetEquityPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.f87f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, ypSetEquityPop));
        View findRequiredView6 = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, ypSetEquityPop));
    }

    @CallSuper
    public void unbind() {
        YpSetEquityPop ypSetEquityPop = this.a;
        if (ypSetEquityPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ypSetEquityPop.flEquity1 = null;
        ypSetEquityPop.ivEquitySel1 = null;
        ypSetEquityPop.flEquity2 = null;
        ypSetEquityPop.ivEquitySel2 = null;
        ypSetEquityPop.flEquityPt = null;
        ypSetEquityPop.ivEquitySelPt = null;
        ypSetEquityPop.flEquity3 = null;
        ypSetEquityPop.ivEquitySel3 = null;
        ypSetEquityPop.tvTipTitle = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f87f.setOnClickListener(null);
        this.f87f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}
