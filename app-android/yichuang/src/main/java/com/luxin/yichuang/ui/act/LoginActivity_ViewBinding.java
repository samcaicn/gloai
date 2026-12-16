package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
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
import com.luxin.yichuang.view.MyTabView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginActivity_ViewBinding implements Unbinder {
    public LoginActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f109f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LoginActivity a;

        public a(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LoginActivity a;

        public b(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ LoginActivity a;

        public c(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.a.onChecked(compoundButton, z);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ LoginActivity a;

        public d(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ LoginActivity a;

        public e(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ LoginActivity a;

        public f(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ LoginActivity a;

        public g(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ LoginActivity a;

        public h(LoginActivity_ViewBinding loginActivity_ViewBinding, LoginActivity loginActivity) {
            this.a = loginActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LoginActivity_ViewBinding(LoginActivity loginActivity, View view) {
        this.a = loginActivity;
        loginActivity.llQuickLogin = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_quick_login, "field 'llQuickLogin'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, 2131362404, "field 'ivClose' and method 'onClick'");
        loginActivity.ivClose = (ImageView) Utils.castView(findRequiredView, 2131362404, "field 'ivClose'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, loginActivity));
        loginActivity.llInvitation = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_invitation, "field 'llInvitation'", LinearLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_send_phone, "field 'tvSendPhone' and method 'onClick'");
        loginActivity.tvSendPhone = (TextView) Utils.castView(findRequiredView2, R.id.tv_send_phone, "field 'tvSendPhone'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, loginActivity));
        loginActivity.etPhone = (EditText) Utils.findRequiredViewAsType(view, R.id.et_phone, "field 'etPhone'", EditText.class);
        loginActivity.etCode = (EditText) Utils.findRequiredViewAsType(view, R.id.et_code, "field 'etCode'", EditText.class);
        loginActivity.etPhoneMm = (EditText) Utils.findRequiredViewAsType(view, R.id.et_phone_mm, "field 'etPhoneMm'", EditText.class);
        loginActivity.etCodeMm = (EditText) Utils.findRequiredViewAsType(view, R.id.et_code_mm, "field 'etCodeMm'", EditText.class);
        loginActivity.etInviteCode = (EditText) Utils.findRequiredViewAsType(view, R.id.et_invite_code, "field 'etInviteCode'", EditText.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.chb_privacy1, "field 'chbPrivacy1' and method 'onChecked'");
        loginActivity.chbPrivacy1 = (CheckBox) Utils.castView(findRequiredView3, R.id.chb_privacy1, "field 'chbPrivacy1'", CheckBox.class);
        this.d = findRequiredView3;
        ((CompoundButton) findRequiredView3).setOnCheckedChangeListener(new c(this, loginActivity));
        loginActivity.tvDefaultAgree1 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_default_agree1, "field 'tvDefaultAgree1'", TextView.class);
        loginActivity.tvLoginType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_login_type, "field 'tvLoginType'", TextView.class);
        loginActivity.tvLoginTypeTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_login_type_tip, "field 'tvLoginTypeTip'", TextView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tab_yzm_login, "field 'tabYzmLogin' and method 'onClick'");
        loginActivity.tabYzmLogin = (MyTabView) Utils.castView(findRequiredView4, R.id.tab_yzm_login, "field 'tabYzmLogin'", MyTabView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, loginActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tab_mm_login, "field 'tabMmLogin' and method 'onClick'");
        loginActivity.tabMmLogin = (MyTabView) Utils.castView(findRequiredView5, R.id.tab_mm_login, "field 'tabMmLogin'", MyTabView.class);
        this.f109f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, loginActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_phone_login, "field 'tvPhoneLogin' and method 'onClick'");
        loginActivity.tvPhoneLogin = (TextView) Utils.castView(findRequiredView6, R.id.tv_phone_login, "field 'tvPhoneLogin'", TextView.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, loginActivity));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.rl_go_set_mm, "field 'rlGoSetMm' and method 'onClick'");
        loginActivity.rlGoSetMm = (RelativeLayout) Utils.castView(findRequiredView7, R.id.rl_go_set_mm, "field 'rlGoSetMm'", RelativeLayout.class);
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, loginActivity));
        loginActivity.llYzmLogin = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_yzm_login, "field 'llYzmLogin'", LinearLayout.class);
        loginActivity.llMmLogin = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_mm_login, "field 'llMmLogin'", LinearLayout.class);
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_change_mm, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, loginActivity));
    }

    @CallSuper
    public void unbind() {
        LoginActivity loginActivity = this.a;
        if (loginActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        loginActivity.llQuickLogin = null;
        loginActivity.ivClose = null;
        loginActivity.llInvitation = null;
        loginActivity.tvSendPhone = null;
        loginActivity.etPhone = null;
        loginActivity.etCode = null;
        loginActivity.etPhoneMm = null;
        loginActivity.etCodeMm = null;
        loginActivity.etInviteCode = null;
        loginActivity.chbPrivacy1 = null;
        loginActivity.tvDefaultAgree1 = null;
        loginActivity.tvLoginType = null;
        loginActivity.tvLoginTypeTip = null;
        loginActivity.tabYzmLogin = null;
        loginActivity.tabMmLogin = null;
        loginActivity.tvPhoneLogin = null;
        loginActivity.rlGoSetMm = null;
        loginActivity.llYzmLogin = null;
        loginActivity.llMmLogin = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        ((CompoundButton) this.d).setOnCheckedChangeListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f109f.setOnClickListener(null);
        this.f109f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}
