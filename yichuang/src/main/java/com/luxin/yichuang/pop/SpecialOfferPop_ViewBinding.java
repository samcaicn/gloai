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
public class SpecialOfferPop_ViewBinding implements Unbinder {
    public SpecialOfferPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SpecialOfferPop a;

        public a(SpecialOfferPop_ViewBinding specialOfferPop_ViewBinding, SpecialOfferPop specialOfferPop) {
            this.a = specialOfferPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SpecialOfferPop a;

        public b(SpecialOfferPop_ViewBinding specialOfferPop_ViewBinding, SpecialOfferPop specialOfferPop) {
            this.a = specialOfferPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public SpecialOfferPop_ViewBinding(SpecialOfferPop specialOfferPop, View view) {
        this.a = specialOfferPop;
        specialOfferPop.ivSpecialBg = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_special_bg, "field 'ivSpecialBg'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onViewClicked'");
        specialOfferPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, specialOfferPop));
        specialOfferPop.tvTensMinute = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tens_minute, "field 'tvTensMinute'", TextView.class);
        specialOfferPop.tvSingleMinute = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_singe_minute, "field 'tvSingleMinute'", TextView.class);
        specialOfferPop.tvTensSecond = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tens_second, "field 'tvTensSecond'", TextView.class);
        specialOfferPop.tvSingleSecond = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_singe_second, "field 'tvSingleSecond'", TextView.class);
        specialOfferPop.tvTensMilli = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tens_milli, "field 'tvTensMilli'", TextView.class);
        specialOfferPop.tvSingleMilli = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_singe_milli, "field 'tvSingleMilli'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onViewClicked'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, specialOfferPop));
    }

    @CallSuper
    public void unbind() {
        SpecialOfferPop specialOfferPop = this.a;
        if (specialOfferPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        specialOfferPop.ivSpecialBg = null;
        specialOfferPop.tvAffirm = null;
        specialOfferPop.tvTensMinute = null;
        specialOfferPop.tvSingleMinute = null;
        specialOfferPop.tvTensSecond = null;
        specialOfferPop.tvSingleSecond = null;
        specialOfferPop.tvTensMilli = null;
        specialOfferPop.tvSingleMilli = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
