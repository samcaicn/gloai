package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.net.requestBean.SYLoginRequest;
import com.luxin.yichuang.pop.LoginSetMmTipPop;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import glide.w_.a.m.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginSetMmActivity extends BaseActivity {

    @BindView(R.id.et_confirm_new_mm)
    public EditText etConfirmNewMm;

    @BindView(R.id.et_new_mm)
    public EditText etNewMm;
    public String g;
    public String h;

    @BindView(R.id.tv_mm_no_yz)
    public TextView tvMmNoYz;

    @BindView(R.id.tv_phone)
    public TextView tvPhone;

    @BindView(R.id.tv_use_mm)
    public TextView tvUseMm;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginSetMmActivity.this.H();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginSetMmActivity.this.H();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<String>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError:" + str);
            glide.w_.a.m.b.f(str);
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.LoginSetMmActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            glide.w_.a.m.b.f(baseObjectResponse.getData());
            glide.w_.a.b.b.K(LoginSetMmActivity.this.h);
            var r1 = LoginSetMmActivity.this;
            r1.l();
            LoginSetMmOkActivity.F(r1);
            LoginSetMmActivity.this.finish();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public d() {
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.LoginSetMmActivity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            i.j("is_show_set_mm", true);
            if (!glide.w_.a.b.c.i().b(ShareZtDaoRuActivity.class)) {
                var r0 = LoginSetMmActivity.this;
                r0.l();
                MainActivity.C1(r0);
            }
            q.a.a.c.c().l(new glide.w_.a.d.e(2));
            LoginSetMmActivity.this.finish();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public e() {
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.LoginSetMmActivity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            i.j("is_show_set_mm", true);
            if (!glide.w_.a.b.c.i().b(ShareZtDaoRuActivity.class)) {
                var r0 = LoginSetMmActivity.this;
                r0.l();
                MainActivity.C1(r0);
            }
            q.a.a.c.c().l(new glide.w_.a.d.e(2));
            LoginSetMmActivity.this.finish();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void I(Context context) {
        context.startActivity(new Intent(context, (Class<?>) LoginSetMmActivity.class));
    }

    public final void H() {
        this.tvMmNoYz.setVisibility(8);
        this.g = this.etNewMm.getText().toString();
        this.h = this.etConfirmNewMm.getText().toString();
        if (!TextUtils.isEmpty(this.g) && !TextUtils.isEmpty(this.h)) {
            this.tvUseMm.setBackgroundResource(2131232580);
        } else {
            this.tvUseMm.setBackgroundResource(R.drawable.sel_login_btn_un);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_login_set_mm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        l();
        LoginSetMmTipPop loginSetMmTipPop = new LoginSetMmTipPop(this);
        loginSetMmTipPop.e0(new e());
        loginSetMmTipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_use_mm, R.id.tv_after_set})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364303) {
            l();
            LoginSetMmTipPop loginSetMmTipPop = new LoginSetMmTipPop(this);
            loginSetMmTipPop.e0(new d());
            loginSetMmTipPop.a0();
            return;
        }
        if (id != 2131365577) {
            return;
        }
        if (glide.w_.a.m.c.H(this.g) && !TextUtils.equals(this.g, this.h)) {
            this.tvMmNoYz.setVisibility(0);
            glide.w_.a.m.b.f("两次密码输入不一致");
        } else {
            SYLoginRequest sYLoginRequest = new SYLoginRequest();
            sYLoginRequest.setPwd(this.h);
            glide.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).M2(sYLoginRequest), new c());
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.tvMmNoYz.setVisibility(8);
        this.tvPhone.setText(glide.w_.a.b.b.g());
        this.etNewMm.addTextChangedListener(new a());
        this.etConfirmNewMm.addTextChangedListener(new b());
    }
}
