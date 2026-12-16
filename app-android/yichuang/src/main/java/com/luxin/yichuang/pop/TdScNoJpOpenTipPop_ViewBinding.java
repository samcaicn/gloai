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
public class TdScNoJpOpenTipPop_ViewBinding implements Unbinder {
    public TdScNoJpOpenTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdScNoJpOpenTipPop a;

        public a(TdScNoJpOpenTipPop_ViewBinding tdScNoJpOpenTipPop_ViewBinding, TdScNoJpOpenTipPop tdScNoJpOpenTipPop) {
            this.a = tdScNoJpOpenTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TdScNoJpOpenTipPop a;

        public b(TdScNoJpOpenTipPop_ViewBinding tdScNoJpOpenTipPop_ViewBinding, TdScNoJpOpenTipPop tdScNoJpOpenTipPop) {
            this.a = tdScNoJpOpenTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TdScNoJpOpenTipPop_ViewBinding(TdScNoJpOpenTipPop tdScNoJpOpenTipPop, View view) {
        this.a = tdScNoJpOpenTipPop;
        tdScNoJpOpenTipPop.tvSuccessText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_success_text, "field 'tvSuccessText'", TextView.class);
        tdScNoJpOpenTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        tdScNoJpOpenTipPop.tvSuccessTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_success_tip, "field 'tvSuccessTip'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        tdScNoJpOpenTipPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdScNoJpOpenTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362658, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tdScNoJpOpenTipPop));
    }

    @CallSuper
    public void unbind() {
        TdScNoJpOpenTipPop tdScNoJpOpenTipPop = this.a;
        if (tdScNoJpOpenTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tdScNoJpOpenTipPop.tvSuccessText = null;
        tdScNoJpOpenTipPop.tvTipContent = null;
        tdScNoJpOpenTipPop.tvSuccessTip = null;
        tdScNoJpOpenTipPop.tvAffirm = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
