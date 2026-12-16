package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipJhmTipPop_ViewBinding implements Unbinder {
    public ScPtVipJhmTipPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmTipPop a;

        public a(ScPtVipJhmTipPop_ViewBinding scPtVipJhmTipPop_ViewBinding, ScPtVipJhmTipPop scPtVipJhmTipPop) {
            this.a = scPtVipJhmTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmTipPop a;

        public b(ScPtVipJhmTipPop_ViewBinding scPtVipJhmTipPop_ViewBinding, ScPtVipJhmTipPop scPtVipJhmTipPop) {
            this.a = scPtVipJhmTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmTipPop a;

        public c(ScPtVipJhmTipPop_ViewBinding scPtVipJhmTipPop_ViewBinding, ScPtVipJhmTipPop scPtVipJhmTipPop) {
            this.a = scPtVipJhmTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmTipPop a;

        public d(ScPtVipJhmTipPop_ViewBinding scPtVipJhmTipPop_ViewBinding, ScPtVipJhmTipPop scPtVipJhmTipPop) {
            this.a = scPtVipJhmTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScPtVipJhmTipPop_ViewBinding(ScPtVipJhmTipPop scPtVipJhmTipPop, View view) {
        this.a = scPtVipJhmTipPop;
        scPtVipJhmTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        scPtVipJhmTipPop.tvJhm = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jhm, "field 'tvJhm'", TextView.class);
        scPtVipJhmTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        scPtVipJhmTipPop.editJhm = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_jhm, "field 'editJhm'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        scPtVipJhmTipPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scPtVipJhmTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "field 'tvCancel' and method 'onClick'");
        scPtVipJhmTipPop.tvCancel = (TextView) Utils.castView(findRequiredView2, 2131364579, "field 'tvCancel'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scPtVipJhmTipPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "field 'ivClose' and method 'onClick'");
        scPtVipJhmTipPop.ivClose = (ImageView) Utils.castView(findRequiredView3, 2131362404, "field 'ivClose'", ImageView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scPtVipJhmTipPop));
        scPtVipJhmTipPop.flEdit = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_edit, "field 'flEdit'", FrameLayout.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_zt, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scPtVipJhmTipPop));
    }

    @CallSuper
    public void unbind() {
        ScPtVipJhmTipPop scPtVipJhmTipPop = this.a;
        if (scPtVipJhmTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scPtVipJhmTipPop.tvTipTitle = null;
        scPtVipJhmTipPop.tvJhm = null;
        scPtVipJhmTipPop.tvTipContent = null;
        scPtVipJhmTipPop.editJhm = null;
        scPtVipJhmTipPop.tvAffirm = null;
        scPtVipJhmTipPop.tvCancel = null;
        scPtVipJhmTipPop.ivClose = null;
        scPtVipJhmTipPop.flEdit = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}
