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
public class TierAddEndPop_ViewBinding implements Unbinder {
    public TierAddEndPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TierAddEndPop a;

        public a(TierAddEndPop_ViewBinding tierAddEndPop_ViewBinding, TierAddEndPop tierAddEndPop) {
            this.a = tierAddEndPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TierAddEndPop a;

        public b(TierAddEndPop_ViewBinding tierAddEndPop_ViewBinding, TierAddEndPop tierAddEndPop) {
            this.a = tierAddEndPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TierAddEndPop a;

        public c(TierAddEndPop_ViewBinding tierAddEndPop_ViewBinding, TierAddEndPop tierAddEndPop) {
            this.a = tierAddEndPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TierAddEndPop_ViewBinding(TierAddEndPop tierAddEndPop, View view) {
        this.a = tierAddEndPop;
        tierAddEndPop.tvTierName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tier_name, "field 'tvTierName'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tierAddEndPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_tier_delete, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tierAddEndPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tierAddEndPop));
    }

    @CallSuper
    public void unbind() {
        TierAddEndPop tierAddEndPop = this.a;
        if (tierAddEndPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tierAddEndPop.tvTierName = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
