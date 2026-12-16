package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScEwmActivity_ViewBinding implements Unbinder {
    public ScEwmActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f125f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScEwmActivity a;

        public a(ScEwmActivity_ViewBinding scEwmActivity_ViewBinding, ScEwmActivity scEwmActivity) {
            this.a = scEwmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScEwmActivity a;

        public b(ScEwmActivity_ViewBinding scEwmActivity_ViewBinding, ScEwmActivity scEwmActivity) {
            this.a = scEwmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScEwmActivity a;

        public c(ScEwmActivity_ViewBinding scEwmActivity_ViewBinding, ScEwmActivity scEwmActivity) {
            this.a = scEwmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScEwmActivity a;

        public d(ScEwmActivity_ViewBinding scEwmActivity_ViewBinding, ScEwmActivity scEwmActivity) {
            this.a = scEwmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ScEwmActivity a;

        public e(ScEwmActivity_ViewBinding scEwmActivity_ViewBinding, ScEwmActivity scEwmActivity) {
            this.a = scEwmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ScEwmActivity a;

        public f(ScEwmActivity_ViewBinding scEwmActivity_ViewBinding, ScEwmActivity scEwmActivity) {
            this.a = scEwmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScEwmActivity_ViewBinding(ScEwmActivity scEwmActivity, View view) {
        this.a = scEwmActivity;
        scEwmActivity.rlAl = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_al, "field 'rlAl'", RelativeLayout.class);
        scEwmActivity.llEwmIsShow = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_ewm_is_show, "field 'llEwmIsShow'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_is_show, "field 'ivIsShow' and method 'onClick'");
        scEwmActivity.ivIsShow = (ImageView) Utils.castView(findRequiredView, R.id.iv_is_show, "field 'ivIsShow'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scEwmActivity));
        scEwmActivity.tvWxNameQrCode = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_wx_name_qr_code, "field 'tvWxNameQrCode'", TextView.class);
        scEwmActivity.editTitle = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_title, "field 'editTitle'", EditText.class);
        scEwmActivity.editContent = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_content, "field 'editContent'", EditText.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_sc_ewm, "field 'llScEwm' and method 'onClick'");
        scEwmActivity.llScEwm = (LinearLayout) Utils.castView(findRequiredView2, R.id.ll_sc_ewm, "field 'llScEwm'", LinearLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scEwmActivity));
        scEwmActivity.ivQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_qr_code, "field 'ivQrCode'", ImageView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_del_ewm, "field 'ivDelEwm' and method 'onClick'");
        scEwmActivity.ivDelEwm = (ImageView) Utils.castView(findRequiredView3, R.id.iv_del_ewm, "field 'ivDelEwm'", ImageView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scEwmActivity));
        scEwmActivity.ivUserHeadQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head_qr_code, "field 'ivUserHeadQrCode'", ImageView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_sc, "field 'tvSc' and method 'onClick'");
        scEwmActivity.tvSc = (TextView) Utils.castView(findRequiredView4, R.id.tv_sc, "field 'tvSc'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scEwmActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_look_al, "method 'onClick'");
        this.f125f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, scEwmActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_look_xg, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, scEwmActivity));
    }

    @CallSuper
    public void unbind() {
        ScEwmActivity scEwmActivity = this.a;
        if (scEwmActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scEwmActivity.rlAl = null;
        scEwmActivity.llEwmIsShow = null;
        scEwmActivity.ivIsShow = null;
        scEwmActivity.tvWxNameQrCode = null;
        scEwmActivity.editTitle = null;
        scEwmActivity.editContent = null;
        scEwmActivity.llScEwm = null;
        scEwmActivity.ivQrCode = null;
        scEwmActivity.ivDelEwm = null;
        scEwmActivity.ivUserHeadQrCode = null;
        scEwmActivity.tvSc = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f125f.setOnClickListener(null);
        this.f125f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}
