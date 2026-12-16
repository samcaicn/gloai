package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoVipVideoTipPop_ViewBinding implements Unbinder {
    public NoVipVideoTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ NoVipVideoTipPop a;

        public a(NoVipVideoTipPop_ViewBinding noVipVideoTipPop_ViewBinding, NoVipVideoTipPop noVipVideoTipPop) {
            this.a = noVipVideoTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ NoVipVideoTipPop a;

        public b(NoVipVideoTipPop_ViewBinding noVipVideoTipPop_ViewBinding, NoVipVideoTipPop noVipVideoTipPop) {
            this.a = noVipVideoTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public NoVipVideoTipPop_ViewBinding(NoVipVideoTipPop noVipVideoTipPop, View view) {
        this.a = noVipVideoTipPop;
        noVipVideoTipPop.rlContent = (CardView) Utils.findRequiredViewAsType(view, 2131363853, "field 'rlContent'", CardView.class);
        noVipVideoTipPop.rlSurface = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        noVipVideoTipPop.tvUserPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_phone, "field 'tvUserPhone'", TextView.class);
        noVipVideoTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        noVipVideoTipPop.tvUserType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_type, "field 'tvUserType'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_skip_vip, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, noVipVideoTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, noVipVideoTipPop));
    }

    @CallSuper
    public void unbind() {
        NoVipVideoTipPop noVipVideoTipPop = this.a;
        if (noVipVideoTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        noVipVideoTipPop.rlContent = null;
        noVipVideoTipPop.rlSurface = null;
        noVipVideoTipPop.tvUserPhone = null;
        noVipVideoTipPop.tvTipTitle = null;
        noVipVideoTipPop.tvUserType = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
