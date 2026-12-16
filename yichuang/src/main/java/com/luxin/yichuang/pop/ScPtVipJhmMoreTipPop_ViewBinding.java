package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipJhmMoreTipPop_ViewBinding implements Unbinder {
    public ScPtVipJhmMoreTipPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f62f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmMoreTipPop a;

        public a(ScPtVipJhmMoreTipPop_ViewBinding scPtVipJhmMoreTipPop_ViewBinding, ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop) {
            this.a = scPtVipJhmMoreTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmMoreTipPop a;

        public b(ScPtVipJhmMoreTipPop_ViewBinding scPtVipJhmMoreTipPop_ViewBinding, ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop) {
            this.a = scPtVipJhmMoreTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmMoreTipPop a;

        public c(ScPtVipJhmMoreTipPop_ViewBinding scPtVipJhmMoreTipPop_ViewBinding, ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop) {
            this.a = scPtVipJhmMoreTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmMoreTipPop a;

        public d(ScPtVipJhmMoreTipPop_ViewBinding scPtVipJhmMoreTipPop_ViewBinding, ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop) {
            this.a = scPtVipJhmMoreTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipJhmMoreTipPop a;

        public e(ScPtVipJhmMoreTipPop_ViewBinding scPtVipJhmMoreTipPop_ViewBinding, ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop) {
            this.a = scPtVipJhmMoreTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScPtVipJhmMoreTipPop_ViewBinding(ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop, View view) {
        this.a = scPtVipJhmMoreTipPop;
        scPtVipJhmMoreTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        scPtVipJhmMoreTipPop.edit_dz_jhm = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_dz_jhm, "field 'edit_dz_jhm'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_affirm_use, "field 'tv_affirm_use' and method 'onClick'");
        scPtVipJhmMoreTipPop.tv_affirm_use = (TextView) Utils.castView(findRequiredView, R.id.tv_affirm_use, "field 'tv_affirm_use'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scPtVipJhmMoreTipPop));
        scPtVipJhmMoreTipPop.iv_dz_ok = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_dz_ok, "field 'iv_dz_ok'", ImageView.class);
        scPtVipJhmMoreTipPop.tv_dz_yqm_tip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_dz_yqm_tip, "field 'tv_dz_yqm_tip'", TextView.class);
        scPtVipJhmMoreTipPop.tvJhm = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jhm, "field 'tvJhm'", TextView.class);
        scPtVipJhmMoreTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        scPtVipJhmMoreTipPop.editTag = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_tag, "field 'editTag'", EditText.class);
        View findRequiredView2 = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        scPtVipJhmMoreTipPop.tvAffirm = (TextView) Utils.castView(findRequiredView2, 2131364299, "field 'tvAffirm'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scPtVipJhmMoreTipPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131364579, "field 'tvCancel' and method 'onClick'");
        scPtVipJhmMoreTipPop.tvCancel = (TextView) Utils.castView(findRequiredView3, 2131364579, "field 'tvCancel'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scPtVipJhmMoreTipPop));
        View findRequiredView4 = Utils.findRequiredView(view, 2131362404, "field 'ivClose' and method 'onClick'");
        scPtVipJhmMoreTipPop.ivClose = (ImageView) Utils.castView(findRequiredView4, 2131362404, "field 'ivClose'", ImageView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scPtVipJhmMoreTipPop));
        scPtVipJhmMoreTipPop.flEdit = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_edit, "field 'flEdit'", FrameLayout.class);
        scPtVipJhmMoreTipPop.ll_dz_view = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_dz_view, "field 'll_dz_view'", LinearLayout.class);
        scPtVipJhmMoreTipPop.tvTip = (TextView) Utils.findRequiredViewAsType(view, 2131365523, "field 'tvTip'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_zt, "method 'onClick'");
        this.f62f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, scPtVipJhmMoreTipPop));
    }

    @CallSuper
    public void unbind() {
        ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop = this.a;
        if (scPtVipJhmMoreTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scPtVipJhmMoreTipPop.tvTipTitle = null;
        scPtVipJhmMoreTipPop.edit_dz_jhm = null;
        scPtVipJhmMoreTipPop.tv_affirm_use = null;
        scPtVipJhmMoreTipPop.iv_dz_ok = null;
        scPtVipJhmMoreTipPop.tv_dz_yqm_tip = null;
        scPtVipJhmMoreTipPop.tvJhm = null;
        scPtVipJhmMoreTipPop.tvTipContent = null;
        scPtVipJhmMoreTipPop.editTag = null;
        scPtVipJhmMoreTipPop.tvAffirm = null;
        scPtVipJhmMoreTipPop.tvCancel = null;
        scPtVipJhmMoreTipPop.ivClose = null;
        scPtVipJhmMoreTipPop.flEdit = null;
        scPtVipJhmMoreTipPop.ll_dz_view = null;
        scPtVipJhmMoreTipPop.tvTip = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f62f.setOnClickListener(null);
        this.f62f = null;
    }
}
