package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtDaoRuTypeSelPop_ViewBinding implements Unbinder {
    public ZtDaoRuTypeSelPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZtDaoRuTypeSelPop a;

        public a(ZtDaoRuTypeSelPop_ViewBinding ztDaoRuTypeSelPop_ViewBinding, ZtDaoRuTypeSelPop ztDaoRuTypeSelPop) {
            this.a = ztDaoRuTypeSelPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZtDaoRuTypeSelPop a;

        public b(ZtDaoRuTypeSelPop_ViewBinding ztDaoRuTypeSelPop_ViewBinding, ZtDaoRuTypeSelPop ztDaoRuTypeSelPop) {
            this.a = ztDaoRuTypeSelPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ZtDaoRuTypeSelPop a;

        public c(ZtDaoRuTypeSelPop_ViewBinding ztDaoRuTypeSelPop_ViewBinding, ZtDaoRuTypeSelPop ztDaoRuTypeSelPop) {
            this.a = ztDaoRuTypeSelPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ZtDaoRuTypeSelPop_ViewBinding(ZtDaoRuTypeSelPop ztDaoRuTypeSelPop, View view) {
        this.a = ztDaoRuTypeSelPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_delete_old, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ztDaoRuTypeSelPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_add_end, "method 'onViewClicked'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ztDaoRuTypeSelPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "method 'onViewClicked'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ztDaoRuTypeSelPop));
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
