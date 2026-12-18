package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.net.requestBean.UseCdkRequest;
import com.luxin.yichuang.pop.JhTipPop;
import com.luxin.yichuang.pop.YqPtVipTipPop;
import com.six.common.act.WebViewActivity;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserOneBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NiceImageView;
import glide.r_.a.p.h;
import glide.w_.a.b.c;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivationActivity extends MyActivity {

    @BindView(R.id.et_invitation)
    public EditText etInvitation;

    @BindView(R.id.iv_jh_vip_ddh_tip)
    public ImageView ivJhVipDdhTip;

    @BindView(R.id.iv_user_head)
    public NiceImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;

    @BindView(R.id.tv_activition_tip)
    public TextView tvActivityonTip;

    @BindView(R.id.tv_help)
    public TextView tvHelp;

    @BindView(R.id.tv_jh_phone_tip)
    public TextView tvJhPhoneTip;

    @BindView(R.id.tv_jh_vip_jhm_tip)
    public TextView tvJhVipJhmTip;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_user_name)
    public TextView tvUserName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<Object>> {

        /* renamed from: com.luxin.yichuang.ui.act.ActivationActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0030a extends BaseObserver<BaseObjectResponse<UserOneBean>> {

            /* renamed from: com.luxin.yichuang.ui.act.ActivationActivity$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0031a implements glide.w_.a.i.b.a {
                public C0031a() {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                    ActivationActivity.this.finish();
                }
            }

            /* renamed from: com.luxin.yichuang.ui.act.ActivationActivity$a$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements JhTipPop.a {
                public b() {
                }

                @Override // com.luxin.yichuang.pop.JhTipPop.a
                public void a() {
                    ActivationActivity.this.finish();
                }
            }

            public C0030a(boolean z) {
                super(z);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f("激活成功");
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ActivationActivity] */
            /* JADX WARN: Type inference failed for: r5v13, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ActivationActivity] */
            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
                String str2;
                if (ActivationActivity.this.tvHelp == null) {
                    return;
                }
                UserBean data = baseObjectResponse.getData().getData();
                glide.w_.a.b.b.N(data);
                if (data.getVipStatus() == 1) {
                    str2 = data.getVipType2() == 4 ? "已激活为金牌会员" : (data.getVipId() == 138 || data.getVipId() == 141) ? "已激活为SVIP终身会员" : (data.getVipId() == 139 || data.getVipId() == 142) ? "已激活为SVIP年卡会员" : data.getVipId() == 1000 ? "已激活为SVIP体验会员" : "已激活为SVIP月卡会员";
                } else {
                    str2 = data.getVipType2() == 1 ? "已激活为特惠会员" : "已激活为会员";
                    if (data.getVipType2() == 5) {
                        str2 = "已激活为特供会员";
                    }
                    if (data.getVipType2() == 6) {
                        str2 = "已激活为普通VIP";
                    }
                }
                if (data.getVipType2() == 6) {
                    var r5 = ActivationActivity.this;
                    r5.l();
                    YqPtVipTipPop yqPtVipTipPop = new YqPtVipTipPop(r5);
                    yqPtVipTipPop.e0(new C0031a());
                    yqPtVipTipPop.a0();
                    return;
                }
                var r0 = ActivationActivity.this;
                r0.l();
                JhTipPop jhTipPop = new JhTipPop(r0);
                jhTipPop.e0("恭喜您，手机号:" + glide.w_.a.b.b.j().getPhone() + "\n" + str2);
                jhTipPop.f0(new b());
                jhTipPop.a0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                glide.w_.a.m.b.f("激活成功");
            }
        }

        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TipPop tipPop = new TipPop(c.i().j());
            tipPop.q0("激活提示");
            tipPop.h0("好的");
            tipPop.l0(str);
            tipPop.m0(R.color.bg_F94F4F);
            tipPop.g0();
            tipPop.r0();
            tipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).i2().f(ActivationActivity.this.j()), new C0030a(false));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ActivationActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "53客服_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            var r4 = ActivationActivity.this;
            r4.l();
            WebViewActivity.e0(r4, "智能客服", value123, false, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void b0(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) ActivationActivity.class);
        intent.putExtra("type", i);
        context.startActivity(intent);
    }

    public String a0(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_activation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_now_invitation, R.id.tv_paste, R.id.tv_help})
    public void onClick(View view) {
        if (h.a(view)) {
            return;
        }
        int id = view.getId();
        if (id == 2131364870) {
            PtVipBean ptVipBean = new PtVipBean();
            ptVipBean.setKey123("53kf_url");
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new b());
            return;
        }
        if (id == 2131365092) {
            String upperCase = this.etInvitation.getText().toString().trim().toUpperCase();
            if (TextUtils.isEmpty(upperCase)) {
                glide.w_.a.m.b.f("请输入激活码或者订单编号！");
                return;
            }
            B();
            UseCdkRequest useCdkRequest = new UseCdkRequest();
            useCdkRequest.setCdk(upperCase);
            useCdkRequest.setUserId(glide.w_.a.b.b.i());
            glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).r2(useCdkRequest).f(k()), new a());
            return;
        }
        if (id != 2131365125) {
            return;
        }
        l();
        String o = glide.w_.a.m.c.o(this);
        if (TextUtils.isEmpty(o)) {
            D("剪切板内容为空!");
            return;
        }
        this.etInvitation.setText(o);
        this.etInvitation.setSelection(o.length());
        D("粘贴成功!");
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("用激活码/订单编号开通会员");
        this.tvJhPhoneTip.setText("填写激活码/订单编号开通当前手机号为会员");
        this.etInvitation.setHint("请输入激活码/订单编号");
        UserBean j = glide.w_.a.b.b.j();
        if (TextUtils.isEmpty(j.getName())) {
            this.tvUserName.setText("尾号：" + a0(j.getPhone()));
        } else {
            this.tvUserName.setText(j.getName());
        }
        if (!TextUtils.isEmpty(j.getHeadImage())) {
            l();
            glide.g_.a.e i = glide.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
            i.G0(j.getHeadImage());
            i.A0(this.ivUserHead);
        }
        this.ivVipType.setImageResource(R.drawable.icon_vip_no);
        if (j.getVipStatus() != 1) {
            if (j.getVipType2() == 1) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_th);
            }
            if (j.getVipType2() == 3) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
            }
            if (j.getVipType2() == 5) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
            }
            if (j.getVipType2() == 6) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
            }
        } else if (j.getVipType2() == 4) {
            this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
        } else if (j.getVipId() == 138 || j.getVipId() == 141) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
        } else {
            if (TextUtils.isEmpty(j.getVipTimeout())) {
                return;
            }
            this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
            if (j.getVipId() == 1000) {
                this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
            }
            if (j.getVipId() == 139 || j.getVipId() == 142) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
            }
        }
        String phone = glide.w_.a.b.b.j().getPhone();
        if (!TextUtils.isEmpty(phone) && phone.length() == 11) {
            phone = phone.substring(0, 3) + "  " + phone.substring(3, 7) + "  " + phone.substring(7, 11);
        }
        this.tvActivityonTip.setText(phone);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        intent.getIntExtra("type", 1);
    }
}
