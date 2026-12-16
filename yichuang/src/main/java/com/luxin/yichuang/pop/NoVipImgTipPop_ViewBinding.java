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
public class NoVipImgTipPop_ViewBinding implements Unbinder {
    public NoVipImgTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ NoVipImgTipPop a;

        public a(NoVipImgTipPop_ViewBinding noVipImgTipPop_ViewBinding, NoVipImgTipPop noVipImgTipPop) {
            this.a = noVipImgTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ NoVipImgTipPop a;

        public b(NoVipImgTipPop_ViewBinding noVipImgTipPop_ViewBinding, NoVipImgTipPop noVipImgTipPop) {
            this.a = noVipImgTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public NoVipImgTipPop_ViewBinding(NoVipImgTipPop noVipImgTipPop, View view) {
        this.a = noVipImgTipPop;
        noVipImgTipPop.tvUserPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_phone, "field 'tvUserPhone'", TextView.class);
        noVipImgTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        noVipImgTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_skip_vip, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, noVipImgTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, noVipImgTipPop));
    }

    @CallSuper
    public void unbind() {
        NoVipImgTipPop noVipImgTipPop = this.a;
        if (noVipImgTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        noVipImgTipPop.tvUserPhone = null;
        noVipImgTipPop.tvTipTitle = null;
        noVipImgTipPop.tvTipContent = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
