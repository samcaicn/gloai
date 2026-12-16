package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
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
public class LoginChangeMmActivity_ViewBinding implements Unbinder {
    public LoginChangeMmActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LoginChangeMmActivity a;

        public a(LoginChangeMmActivity_ViewBinding loginChangeMmActivity_ViewBinding, LoginChangeMmActivity loginChangeMmActivity) {
            this.a = loginChangeMmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LoginChangeMmActivity a;

        public b(LoginChangeMmActivity_ViewBinding loginChangeMmActivity_ViewBinding, LoginChangeMmActivity loginChangeMmActivity) {
            this.a = loginChangeMmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ LoginChangeMmActivity a;

        public c(LoginChangeMmActivity_ViewBinding loginChangeMmActivity_ViewBinding, LoginChangeMmActivity loginChangeMmActivity) {
            this.a = loginChangeMmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ LoginChangeMmActivity a;

        public d(LoginChangeMmActivity_ViewBinding loginChangeMmActivity_ViewBinding, LoginChangeMmActivity loginChangeMmActivity) {
            this.a = loginChangeMmActivity;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.a.onChecked(compoundButton, z);
        }
    }

    @UiThread
    public LoginChangeMmActivity_ViewBinding(LoginChangeMmActivity loginChangeMmActivity, View view) {
        this.a = loginChangeMmActivity;
        View findRequiredView = Utils.findRequiredView(view, 2131362404, "field 'ivClose' and method 'onClick'");
        loginChangeMmActivity.ivClose = (ImageView) Utils.castView(findRequiredView, 2131362404, "field 'ivClose'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, loginChangeMmActivity));
        loginChangeMmActivity.tvChangeType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_change_type, "field 'tvChangeType'", TextView.class);
        loginChangeMmActivity.etPhone = (EditText) Utils.findRequiredViewAsType(view, R.id.et_phone, "field 'etPhone'", EditText.class);
        loginChangeMmActivity.etCode = (EditText) Utils.findRequiredViewAsType(view, R.id.et_code, "field 'etCode'", EditText.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_send_phone, "field 'tvSendPhone' and method 'onClick'");
        loginChangeMmActivity.tvSendPhone = (TextView) Utils.castView(findRequiredView2, R.id.tv_send_phone, "field 'tvSendPhone'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, loginChangeMmActivity));
        loginChangeMmActivity.etNewMm = (EditText) Utils.findRequiredViewAsType(view, R.id.et_new_mm, "field 'etNewMm'", EditText.class);
        loginChangeMmActivity.etConfirmNewMm = (EditText) Utils.findRequiredViewAsType(view, R.id.et_confirm_new_mm, "field 'etConfirmNewMm'", EditText.class);
        loginChangeMmActivity.tvMmNoYz = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_mm_no_yz, "field 'tvMmNoYz'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_use_mm, "field 'tvUseMm' and method 'onClick'");
        loginChangeMmActivity.tvUseMm = (TextView) Utils.castView(findRequiredView3, R.id.tv_use_mm, "field 'tvUseMm'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, loginChangeMmActivity));
        loginChangeMmActivity.llPrivacy = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_privacy, "field 'llPrivacy'", LinearLayout.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.chb_privacy1, "field 'chbPrivacy1' and method 'onChecked'");
        loginChangeMmActivity.chbPrivacy1 = (CheckBox) Utils.castView(findRequiredView4, R.id.chb_privacy1, "field 'chbPrivacy1'", CheckBox.class);
        this.e = findRequiredView4;
        ((CompoundButton) findRequiredView4).setOnCheckedChangeListener(new d(this, loginChangeMmActivity));
        loginChangeMmActivity.tvDefaultAgree1 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_default_agree1, "field 'tvDefaultAgree1'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        LoginChangeMmActivity loginChangeMmActivity = this.a;
        if (loginChangeMmActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        loginChangeMmActivity.ivClose = null;
        loginChangeMmActivity.tvChangeType = null;
        loginChangeMmActivity.etPhone = null;
        loginChangeMmActivity.etCode = null;
        loginChangeMmActivity.tvSendPhone = null;
        loginChangeMmActivity.etNewMm = null;
        loginChangeMmActivity.etConfirmNewMm = null;
        loginChangeMmActivity.tvMmNoYz = null;
        loginChangeMmActivity.tvUseMm = null;
        loginChangeMmActivity.llPrivacy = null;
        loginChangeMmActivity.chbPrivacy1 = null;
        loginChangeMmActivity.tvDefaultAgree1 = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        ((CompoundButton) this.e).setOnCheckedChangeListener(null);
        this.e = null;
    }
}
