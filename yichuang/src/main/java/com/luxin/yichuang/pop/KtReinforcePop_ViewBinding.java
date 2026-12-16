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
public class KtReinforcePop_ViewBinding implements Unbinder {
    public KtReinforcePop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ KtReinforcePop a;

        public a(KtReinforcePop_ViewBinding ktReinforcePop_ViewBinding, KtReinforcePop ktReinforcePop) {
            this.a = ktReinforcePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public KtReinforcePop_ViewBinding(KtReinforcePop ktReinforcePop, View view) {
        this.a = ktReinforcePop;
        ktReinforcePop.tvWlmTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_wlm_tip, "field 'tvWlmTip'", TextView.class);
        ktReinforcePop.ivKqsTip = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_kqs_tip, "field 'ivKqsTip'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ktReinforcePop));
    }

    @CallSuper
    public void unbind() {
        KtReinforcePop ktReinforcePop = this.a;
        if (ktReinforcePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ktReinforcePop.tvWlmTip = null;
        ktReinforcePop.ivKqsTip = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
