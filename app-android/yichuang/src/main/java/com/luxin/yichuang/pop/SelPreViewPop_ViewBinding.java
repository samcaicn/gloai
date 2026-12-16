package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelPreViewPop_ViewBinding implements Unbinder {
    public SelPreViewPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SelPreViewPop a;

        public a(SelPreViewPop_ViewBinding selPreViewPop_ViewBinding, SelPreViewPop selPreViewPop) {
            this.a = selPreViewPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SelPreViewPop a;

        public b(SelPreViewPop_ViewBinding selPreViewPop_ViewBinding, SelPreViewPop selPreViewPop) {
            this.a = selPreViewPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SelPreViewPop a;

        public c(SelPreViewPop_ViewBinding selPreViewPop_ViewBinding, SelPreViewPop selPreViewPop) {
            this.a = selPreViewPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SelPreViewPop_ViewBinding(SelPreViewPop selPreViewPop, View view) {
        this.a = selPreViewPop;
        selPreViewPop.ivSelDy = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_dy, "field 'ivSelDy'", ImageView.class);
        selPreViewPop.tvSelDy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sel_dy, "field 'tvSelDy'", TextView.class);
        selPreViewPop.ivSelKs = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_ks, "field 'ivSelKs'", ImageView.class);
        selPreViewPop.tvKs = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ks, "field 'tvKs'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_sel_dy, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, selPreViewPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_sel_ks, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, selPreViewPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, selPreViewPop));
    }

    @CallSuper
    public void unbind() {
        SelPreViewPop selPreViewPop = this.a;
        if (selPreViewPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        selPreViewPop.ivSelDy = null;
        selPreViewPop.tvSelDy = null;
        selPreViewPop.ivSelKs = null;
        selPreViewPop.tvKs = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
