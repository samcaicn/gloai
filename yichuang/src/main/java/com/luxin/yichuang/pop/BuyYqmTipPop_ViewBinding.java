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
public class BuyYqmTipPop_ViewBinding implements Unbinder {
    public BuyYqmTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ BuyYqmTipPop a;

        public a(BuyYqmTipPop_ViewBinding buyYqmTipPop_ViewBinding, BuyYqmTipPop buyYqmTipPop) {
            this.a = buyYqmTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ BuyYqmTipPop a;

        public b(BuyYqmTipPop_ViewBinding buyYqmTipPop_ViewBinding, BuyYqmTipPop buyYqmTipPop) {
            this.a = buyYqmTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public BuyYqmTipPop_ViewBinding(BuyYqmTipPop buyYqmTipPop, View view) {
        this.a = buyYqmTipPop;
        buyYqmTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, buyYqmTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_cancel2, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, buyYqmTipPop));
    }

    @CallSuper
    public void unbind() {
        BuyYqmTipPop buyYqmTipPop = this.a;
        if (buyYqmTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        buyYqmTipPop.tvTipContent = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
