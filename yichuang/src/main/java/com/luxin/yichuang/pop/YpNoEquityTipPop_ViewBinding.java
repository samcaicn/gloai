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
public class YpNoEquityTipPop_ViewBinding implements Unbinder {
    public YpNoEquityTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YpNoEquityTipPop a;

        public a(YpNoEquityTipPop_ViewBinding ypNoEquityTipPop_ViewBinding, YpNoEquityTipPop ypNoEquityTipPop) {
            this.a = ypNoEquityTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YpNoEquityTipPop a;

        public b(YpNoEquityTipPop_ViewBinding ypNoEquityTipPop_ViewBinding, YpNoEquityTipPop ypNoEquityTipPop) {
            this.a = ypNoEquityTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YpNoEquityTipPop_ViewBinding(YpNoEquityTipPop ypNoEquityTipPop, View view) {
        this.a = ypNoEquityTipPop;
        ypNoEquityTipPop.tvUserPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_phone, "field 'tvUserPhone'", TextView.class);
        ypNoEquityTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        ypNoEquityTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        ypNoEquityTipPop.tvUserType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_type, "field 'tvUserType'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_skip_vip, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ypNoEquityTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ypNoEquityTipPop));
    }

    @CallSuper
    public void unbind() {
        YpNoEquityTipPop ypNoEquityTipPop = this.a;
        if (ypNoEquityTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ypNoEquityTipPop.tvUserPhone = null;
        ypNoEquityTipPop.tvTipTitle = null;
        ypNoEquityTipPop.tvTipContent = null;
        ypNoEquityTipPop.tvUserType = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
