package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class QsyTipPop_ViewBinding implements Unbinder {
    public QsyTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ QsyTipPop a;

        public a(QsyTipPop_ViewBinding qsyTipPop_ViewBinding, QsyTipPop qsyTipPop) {
            this.a = qsyTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ QsyTipPop a;

        public b(QsyTipPop_ViewBinding qsyTipPop_ViewBinding, QsyTipPop qsyTipPop) {
            this.a = qsyTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public QsyTipPop_ViewBinding(QsyTipPop qsyTipPop, View view) {
        this.a = qsyTipPop;
        qsyTipPop.tvVipInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_info, "field 'tvVipInfo'", TextView.class);
        qsyTipPop.tvVipNo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_no, "field 'tvVipNo'", TextView.class);
        qsyTipPop.tvVipNoCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_no_cunt, "field 'tvVipNoCunt'", TextView.class);
        qsyTipPop.tvVipTy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_ty, "field 'tvVipTy'", TextView.class);
        qsyTipPop.tvVipTyCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_ty_cunt, "field 'tvVipTyCunt'", TextView.class);
        qsyTipPop.flTg = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_tg, "field 'flTg'", FrameLayout.class);
        qsyTipPop.tvVipTg = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_tg, "field 'tvVipTg'", TextView.class);
        qsyTipPop.tvVipTgCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_tg_cunt, "field 'tvVipTgCunt'", TextView.class);
        qsyTipPop.tvVipYk = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_yk, "field 'tvVipYk'", TextView.class);
        qsyTipPop.tvVipYkCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_yk_cunt, "field 'tvVipYkCunt'", TextView.class);
        qsyTipPop.tvVipNk = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_nk, "field 'tvVipNk'", TextView.class);
        qsyTipPop.tvVipNkCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_nk_cunt, "field 'tvVipNkCunt'", TextView.class);
        qsyTipPop.tvVipYj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_yj, "field 'tvVipYj'", TextView.class);
        qsyTipPop.tvVipYjCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_yj_cunt, "field 'tvVipYjCunt'", TextView.class);
        qsyTipPop.tvVipJp = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_jp, "field 'tvVipJp'", TextView.class);
        qsyTipPop.tvVipJpCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_jp_cunt, "field 'tvVipJpCunt'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "field 'tvCancel' and method 'onClick'");
        qsyTipPop.tvCancel = (TextView) Utils.castView(findRequiredView, 2131364579, "field 'tvCancel'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, qsyTipPop));
        qsyTipPop.tvVipPt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_pt, "field 'tvVipPt'", TextView.class);
        qsyTipPop.tvVipPtCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_pt_cunt, "field 'tvVipPtCunt'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_skip_vip, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, qsyTipPop));
    }

    @CallSuper
    public void unbind() {
        QsyTipPop qsyTipPop = this.a;
        if (qsyTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        qsyTipPop.tvVipInfo = null;
        qsyTipPop.tvVipNo = null;
        qsyTipPop.tvVipNoCunt = null;
        qsyTipPop.tvVipTy = null;
        qsyTipPop.tvVipTyCunt = null;
        qsyTipPop.flTg = null;
        qsyTipPop.tvVipTg = null;
        qsyTipPop.tvVipTgCunt = null;
        qsyTipPop.tvVipYk = null;
        qsyTipPop.tvVipYkCunt = null;
        qsyTipPop.tvVipNk = null;
        qsyTipPop.tvVipNkCunt = null;
        qsyTipPop.tvVipYj = null;
        qsyTipPop.tvVipYjCunt = null;
        qsyTipPop.tvVipJp = null;
        qsyTipPop.tvVipJpCunt = null;
        qsyTipPop.tvCancel = null;
        qsyTipPop.tvVipPt = null;
        qsyTipPop.tvVipPtCunt = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
