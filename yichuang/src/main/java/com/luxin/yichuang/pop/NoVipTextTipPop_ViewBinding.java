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
public class NoVipTextTipPop_ViewBinding implements Unbinder {
    public NoVipTextTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ NoVipTextTipPop a;

        public a(NoVipTextTipPop_ViewBinding noVipTextTipPop_ViewBinding, NoVipTextTipPop noVipTextTipPop) {
            this.a = noVipTextTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ NoVipTextTipPop a;

        public b(NoVipTextTipPop_ViewBinding noVipTextTipPop_ViewBinding, NoVipTextTipPop noVipTextTipPop) {
            this.a = noVipTextTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public NoVipTextTipPop_ViewBinding(NoVipTextTipPop noVipTextTipPop, View view) {
        this.a = noVipTextTipPop;
        noVipTextTipPop.tvUserPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_phone, "field 'tvUserPhone'", TextView.class);
        noVipTextTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        noVipTextTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        noVipTextTipPop.tvUserType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_type, "field 'tvUserType'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_skip_vip, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, noVipTextTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, noVipTextTipPop));
    }

    @CallSuper
    public void unbind() {
        NoVipTextTipPop noVipTextTipPop = this.a;
        if (noVipTextTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        noVipTextTipPop.tvUserPhone = null;
        noVipTextTipPop.tvTipTitle = null;
        noVipTextTipPop.tvTipContent = null;
        noVipTextTipPop.tvUserType = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
