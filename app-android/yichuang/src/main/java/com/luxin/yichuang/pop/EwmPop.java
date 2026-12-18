package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.EwmBean;
import com.luxin.yichuang.bean.UpUserBean;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.g_.a.e;
import glide.r_.a.p.m;
import glide.w_.a.f.f_;
import glide.w_.a.g.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class EwmPop extends BasePopupWindow {

    @BindView(R.id.iv_close_qr_code)
    public ImageView ivCloseQrCode;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.iv_user_head_qr_code)
    public ImageView ivUserHeadQrCode;
    public String k;
    public boolean l;

    @BindView(R.id.ll_help)
    public LinearLayout llHelp;

    @BindView(R.id.rl_content_qr_code)
    public RelativeLayout rlContentQrCode;

    @BindView(R.id.tv_qr_code_text)
    public TextView tvQrCodeText;

    @BindView(R.id.tv_qr_code_text_tip)
    public TextView tvQrCodeTextTip;

    @BindView(R.id.tv_wx_name_qr_code)
    public TextView tvWxNameQrCode;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<UpUserBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UpUserBean> baseObjectResponse) {
            UpUserBean.UpUserDTO upUser;
            if (EwmPop.this.ivUserHeadQrCode == null || (upUser = baseObjectResponse.getData().getUpUser()) == null) {
                return;
            }
            if (TextUtils.isEmpty(upUser.getHeadImage())) {
                EwmPop.this.ivUserHeadQrCode.setImageResource(R.drawable.icon_default_user_head);
            } else {
                e Z = glide.g_.a.b.t(EwmPop.this.i()).i().Z(R.drawable.icon_default_user_head);
                Z.G0(upUser.getHeadImage());
                Z.i(R.drawable.icon_default_user_head).A0(EwmPop.this.ivUserHeadQrCode);
            }
            EwmPop.this.tvWxNameQrCode.setText(upUser.getName());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends glide.w_.a.g.e {
        public final /* synthetic */ BaseActivity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {
            public a() {
            }

            @Override // glide.r_.a.p.m.b
            public void a(boolean z) {
                if (!z) {
                    glide.w_.a.m.b.f("二维码保存失败！");
                    return;
                }
                glide.w_.a.m.b.f("二维码保存成功！");
                EwmPop.this.ivUserHeadQrCode.setVisibility(8);
                EwmPop.this.rlContentQrCode.setVisibility(8);
                EwmPop.this.ivCloseQrCode.setVisibility(8);
                EwmPop.this.llHelp.setVisibility(0);
            }
        }

        public b(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            m.c(this.a, EwmPop.this.k, m.a() + ".jpg", new a());
        }
    }

    public EwmPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_ewm_pop);
        ButterKnife.bind(this, e);
        return e;
    }

    public void f() {
        super.f();
    }

    public void f0(EwmBean ewmBean, boolean z) {
        this.l = z;
        this.llHelp.setVisibility(8);
        if (z) {
            UserBean j = glide.w_.a.b.b.j();
            e Z = glide.g_.a.b.t(i()).i().Z(R.drawable.icon_default_user_head);
            Z.G0(j.getHeadImage());
            Z.i(R.drawable.icon_default_user_head).A0(this.ivUserHeadQrCode);
            this.tvWxNameQrCode.setText(j.getName());
        } else {
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X1(), new a());
        }
        this.tvQrCodeText.setText(ewmBean.getLuqunWenan());
        this.tvQrCodeTextTip.setText(ewmBean.getLuqunWenan1());
        this.k = ewmBean.getLuqunErweima();
        if (TextUtils.isEmpty(ewmBean.getLuqunErweima())) {
            return;
        }
        e Z2 = glide.g_.a.b.t(i()).i().Z(2131232369);
        Z2.G0(this.k);
        Z2.i(2131232369).A0(this.ivQrCode);
    }

    @OnClick({R.id.tv_bc_qr_code, R.id.tv_bz_tx, R.id.tv_wzd, R.id.iv_close_qr_code})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_close_qr_code /* 2131362408 */:
                f();
                return;
            case R.id.tv_bc_qr_code /* 2131364364 */:
            case R.id.tv_bc_qr_code2 /* 2131364365 */:
                if (this.l) {
                    glide.w_.a.m.b.f("当前是预览效果，不可以保存");
                    return;
                } else {
                    if (TextUtils.isEmpty(this.k)) {
                        return;
                    }
                    BaseActivity baseActivity = (BaseActivity) i();
                    new c(baseActivity).b(new b(baseActivity), "android.permission.WRITE_EXTERNAL_STORAGE");
                    return;
                }
            case R.id.tv_bz_tx /* 2131364575 */:
                if (this.l) {
                    f();
                    return;
                } else {
                    f();
                    return;
                }
            case R.id.tv_wzd /* 2131365653 */:
                f();
                return;
            default:
                return;
        }
    }
}
