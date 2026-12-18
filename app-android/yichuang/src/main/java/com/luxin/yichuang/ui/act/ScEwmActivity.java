package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.EwmBean;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.EwmPop;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.d_;
import java.io.File;
import o.c0;
import o.d0;
import o.h0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScEwmActivity extends BaseActivity {

    @BindView(R.id.edit_content)
    public EditText editContent;

    @BindView(R.id.edit_title)
    public EditText editTitle;
    public String g;
    public EwmBean h;
    public String i;

    @BindView(R.id.iv_del_ewm)
    public ImageView ivDelEwm;

    @BindView(R.id.iv_is_show)
    public ImageView ivIsShow;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.iv_user_head_qr_code)
    public ImageView ivUserHeadQrCode;
    public boolean j;

    @BindView(R.id.ll_ewm_is_show)
    public LinearLayout llEwmIsShow;

    @BindView(R.id.ll_sc_ewm)
    public LinearLayout llScEwm;

    @BindView(R.id.rl_al)
    public RelativeLayout rlAl;

    @BindView(R.id.tv_sc)
    public TextView tvSc;

    @BindView(R.id.tv_wx_name_qr_code)
    public TextView tvWxNameQrCode;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ScEwmActivity.this.O();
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
            ScEwmActivity.this.O();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<EwmBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<EwmBean> baseObjectResponse) {
            TextView textView = ScEwmActivity.this.tvSc;
            if (textView == null) {
                return;
            }
            textView.setText("修改");
            ScEwmActivity.this.llEwmIsShow.setVisibility(0);
            ScEwmActivity.this.h = baseObjectResponse.getData();
            if (!TextUtils.isEmpty(ScEwmActivity.this.h.getLuqunWenan())) {
                ScEwmActivity scEwmActivity = ScEwmActivity.this;
                scEwmActivity.editTitle.setText(scEwmActivity.h.getLuqunWenan());
            }
            if (!TextUtils.isEmpty(ScEwmActivity.this.h.getLuqunWenan1())) {
                ScEwmActivity scEwmActivity2 = ScEwmActivity.this;
                scEwmActivity2.editContent.setText(scEwmActivity2.h.getLuqunWenan1());
            }
            ScEwmActivity scEwmActivity3 = ScEwmActivity.this;
            scEwmActivity3.j = scEwmActivity3.h.getErweimaKaiguanFront() == 0;
            if (ScEwmActivity.this.j) {
                ScEwmActivity.this.ivIsShow.setImageResource(R.drawable.icon_ewm_xj_show);
            } else {
                ScEwmActivity.this.ivIsShow.setImageResource(R.drawable.icon_ewm_xj_hide);
            }
            ScEwmActivity scEwmActivity4 = ScEwmActivity.this;
            scEwmActivity4.i = scEwmActivity4.h.getLuqunErweima();
            ScEwmActivity.this.O();
            if (TextUtils.isEmpty(ScEwmActivity.this.h.getLuqunErweima())) {
                return;
            }
            ScEwmActivity scEwmActivity5 = ScEwmActivity.this;
            scEwmActivity5.l();
            glide.g_.a.b.w(scEwmActivity5).t(ScEwmActivity.this.h.getLuqunErweima()).Z(2131232369).i(2131232369).A0(ScEwmActivity.this.ivQrCode);
            ScEwmActivity.this.ivDelEwm.setVisibility(0);
            ScEwmActivity.this.llScEwm.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<Object>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            ScEwmActivity scEwmActivity = ScEwmActivity.this;
            if (scEwmActivity.tvSc == null) {
                return;
            }
            if (scEwmActivity.j) {
                ScEwmActivity.this.ivIsShow.setImageResource(R.drawable.icon_ewm_xj_show);
            } else {
                ScEwmActivity.this.ivIsShow.setImageResource(R.drawable.icon_ewm_xj_hide);
            }
            glide.w_.a.m.b.f("修改成功");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements d.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScEwmActivity.this.C("正在上传二维码，当前进度：" + this.a);
            }
        }

        public e() {
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            ScEwmActivity.this.m().post(new a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<String>> {
        public f(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            ScEwmActivity.this.R(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<Object>> {
        public final /* synthetic */ String d;

        public g(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (ScEwmActivity.this.tvSc == null || TextUtils.isEmpty(this.d)) {
                return;
            }
            ScEwmActivity scEwmActivity = ScEwmActivity.this;
            scEwmActivity.l();
            glide.g_.a.b.w(scEwmActivity).t(this.d).Z(2131232369).i(2131232369).A0(ScEwmActivity.this.ivQrCode);
            ScEwmActivity.this.N();
        }
    }

    public static void Q(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ScEwmActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        P();
    }

    public final void N() {
        this.tvSc.setText("上传");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).J2().f(k()), new c());
    }

    public final void O() {
        String obj = this.editTitle.getText().toString();
        String obj2 = this.editContent.getText().toString();
        String str = this.g;
        if (TextUtils.isEmpty(str)) {
            str = this.i;
        }
        if (TextUtils.isEmpty(obj) || TextUtils.isEmpty(obj2) || TextUtils.isEmpty(str)) {
            this.tvSc.setEnabled(false);
        } else {
            this.tvSc.setEnabled(true);
        }
    }

    public final void P() {
        if (this.rlAl.getVisibility() == 0) {
            this.rlAl.setVisibility(8);
        } else {
            finish();
        }
    }

    public final void R(String str) {
        String obj = this.editTitle.getText().toString();
        String obj2 = this.editContent.getText().toString();
        if (this.h != null && TextUtils.equals(str, this.i) && TextUtils.equals(obj, this.h.getLuqunWenan()) && TextUtils.equals(obj2, this.h.getLuqunWenan1())) {
            glide.w_.a.m.b.f("内容未改变，无需修改");
            return;
        }
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setLuqunErweima(str);
        tdzZtRequest.setLuqunWenan(obj);
        tdzZtRequest.setLuqunWenan1(obj2);
        tdzZtRequest.setErweimaKaiguanFront(0);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).e1(tdzZtRequest).f(k()), new g(str));
    }

    public final void S() {
        C("正在修改...");
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setErweimaKaiguanFront(!this.j ? 1 : 0);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).y0(tdzZtRequest).f(k()), new d());
    }

    public final void T(String str) {
        File file = new File(str);
        if (file.exists()) {
            glide.w_.a.f.d dVar = new glide.w_.a.f.d(h0.c(c0.d("multipart/form-data"), file));
            dVar.l(new e());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(d0.b.c("file", file.getName(), dVar), 4, glide.w_.a.b.b.i()), new f(false));
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_ewm;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 2 || intent == null || glide.r_.a.n.c.l.size() <= 0) {
            return;
        }
        this.g = glide.r_.a.n.c.l.get(0).getAddBgOrQgLocalPath();
        l();
        glide.g_.a.b.w(this).t(this.g).Z(2131232369).i(2131232369).A0(this.ivQrCode);
        this.ivDelEwm.setVisibility(0);
        this.llScEwm.setVisibility(8);
        this.i = "";
        O();
    }

    public void onBackPressed() {
        P();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_look_al, R.id.ll_sc_ewm, R.id.tv_sc, R.id.tv_look_xg, R.id.iv_del_ewm, R.id.iv_is_show})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_del_ewm /* 2131362426 */:
                this.ivDelEwm.setVisibility(8);
                this.llScEwm.setVisibility(0);
                this.g = "";
                this.i = "";
                O();
                return;
            case R.id.iv_is_show /* 2131362556 */:
                this.j = !this.j;
                S();
                return;
            case R.id.ll_sc_ewm /* 2131363398 */:
                glide.w_.a.h.c.c(false, false, true);
                glide.w_.a.h.c.b(1, 0);
                glide.w_.a.h.c.h = true;
                l();
                PhotosActivity.I(this, CloudDiskActivity.class.getName());
                return;
            case R.id.tv_look_al /* 2131365009 */:
                this.rlAl.setVisibility(0);
                return;
            case R.id.tv_look_xg /* 2131365018 */:
                if (this.h != null) {
                    l();
                    EwmPop ewmPop = new EwmPop(this);
                    ewmPop.f0(this.h, true);
                    ewmPop.a0();
                    return;
                }
                String obj = this.editTitle.getText().toString();
                String obj2 = this.editContent.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    glide.w_.a.m.b.f("请输入入群标题");
                    return;
                }
                if (TextUtils.isEmpty(obj2)) {
                    glide.w_.a.m.b.f("请输入入群文案");
                    return;
                }
                if (TextUtils.isEmpty(this.i) && TextUtils.isEmpty(this.g)) {
                    glide.w_.a.m.b.f("请先选择二维码图片");
                    return;
                }
                EwmBean ewmBean = new EwmBean();
                ewmBean.setLuqunWenan(obj);
                ewmBean.setLuqunWenan1(obj2);
                ewmBean.setLuqunErweima(this.g);
                l();
                EwmPop ewmPop2 = new EwmPop(this);
                ewmPop2.f0(ewmBean, true);
                ewmPop2.a0();
                return;
            case R.id.tv_sc /* 2131365293 */:
                String obj3 = this.editTitle.getText().toString();
                String obj4 = this.editContent.getText().toString();
                if (TextUtils.isEmpty(obj3)) {
                    glide.w_.a.m.b.f("请输入入群标题");
                    return;
                }
                if (TextUtils.isEmpty(obj4)) {
                    glide.w_.a.m.b.f("请输入入群文案");
                    return;
                }
                if (TextUtils.isEmpty(this.i) && TextUtils.isEmpty(this.g)) {
                    glide.w_.a.m.b.f("请先选择二维码图片");
                    return;
                } else if (TextUtils.isEmpty(this.i)) {
                    T(this.g);
                    return;
                } else {
                    R(this.i);
                    return;
                }
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        UserBean j = glide.w_.a.b.b.j();
        l();
        glide.g_.a.e Z = glide.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head);
        Z.G0(j.getHeadImage());
        Z.i(R.drawable.icon_default_user_head).A0(this.ivUserHeadQrCode);
        this.tvWxNameQrCode.setText(j.getName());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("管理粉丝群码");
        this.e.setIvBg(2131099969);
        this.rlAl.setVisibility(8);
        this.llEwmIsShow.setVisibility(8);
        this.ivDelEwm.setVisibility(8);
        this.editTitle.addTextChangedListener(new a());
        this.editContent.addTextChangedListener(new b());
        N();
    }
}
