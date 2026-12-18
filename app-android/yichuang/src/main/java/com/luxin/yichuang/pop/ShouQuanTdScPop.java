package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ShouQuanInfoBean;
import com.luxin.yichuang.net.requestBean.TdScAuthRequestBean;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.g_.a.e;
import glide.r_.a.p.l;
import glide.w_.a.f.f_;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShouQuanTdScPop extends BasePopupWindow {

    @BindView(R.id.edit_phone)
    public EditText editPhone;

    @BindView(R.id.fl_edit)
    public FrameLayout flEdit;

    @BindView(R.id.iv_user_head)
    public ImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;
    public int k;
    public c l;

    @BindView(R.id.ll_shou_quan_info)
    public LinearLayout llShouQuanInfo;
    public long m;
    public String n;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(2131364579)
    public TextView tvCancel;

    @BindView(R.id.tv_phone_num)
    public TextView tvPhoneNum;

    @BindView(2131365523)
    public TextView tvTip;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_user_lao_shi)
    public TextView tvUserLaoShi;

    @BindView(R.id.tv_user_name)
    public TextView tvUserName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<Integer>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            ShouQuanTdScPop.this.f();
            if (ShouQuanTdScPop.this.l != null) {
                ShouQuanTdScPop.this.l.a();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<ShouQuanInfoBean>> {
        public final /* synthetic */ String d;
        public final /* synthetic */ boolean e;

        public b(String str, boolean z) {
            this.d = str;
            this.e = z;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ShouQuanInfoBean> baseObjectResponse) {
            String str2;
            FrameLayout frameLayout = ShouQuanTdScPop.this.flEdit;
            if (frameLayout == null) {
                return;
            }
            frameLayout.setVisibility(8);
            ShouQuanTdScPop.this.llShouQuanInfo.setVisibility(0);
            ShouQuanTdScPop.this.tvAffirm.setText("授权使用");
            ShouQuanTdScPop.this.k = 1;
            ShouQuanTdScPop.this.tvTipTitle.setText("授权他使用我的团队素材");
            ShouQuanInfoBean data = baseObjectResponse.getData();
            e i = glide.g_.a.b.t(ShouQuanTdScPop.this.i()).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
            i.G0(data.getHeadImage());
            i.A0(ShouQuanTdScPop.this.ivUserHead);
            if (TextUtils.isEmpty(data.getUpUserName())) {
                ShouQuanTdScPop.this.tvUserLaoShi.setVisibility(8);
            } else {
                ShouQuanTdScPop.this.tvUserLaoShi.setText("他的老师：" + data.getUpUserName());
                ShouQuanTdScPop.this.tvUserLaoShi.setVisibility(0);
            }
            if (TextUtils.isEmpty(data.getName())) {
                ShouQuanTdScPop.this.tvUserName.setText("尾号：" + ShouQuanTdScPop.this.l0(data.getPhone()));
            } else {
                ShouQuanTdScPop.this.tvUserName.setText(data.getName());
            }
            ShouQuanTdScPop.this.tvPhoneNum.setText("他的手机号：" + this.d);
            ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_no);
            if (data.getVipStatus() != 1) {
                TextUtils.isEmpty(data.getVipTimeout());
                if (data.getVipType2() == 1) {
                    ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_th);
                    str2 = "此人当前是特邀会员，可下载使用：体验场景组";
                } else {
                    str2 = "此人当前是非会员，可下载使用：体验场景组";
                }
                if (data.getVipType2() == 3) {
                    ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
                    str2 = "此人当前是特邀会员，可下载使用：体验场景组";
                }
                if (data.getVipType2() == 5) {
                    ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
                    str2 = "此人当前是特邀会员，可下载使用：体验场景组";
                }
                if (data.getVipType2() == 6) {
                    ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
                    str2 = "此人当前是普通会员，可下载使用：普通会员专属、体验场景组";
                }
            } else if (data.getVipType2() == 4) {
                ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
                str2 = "此人当前是金牌会员，可以下载您的全部团队素材";
            } else if (data.getVipId() == 138 || data.getVipId() == 141) {
                ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
                str2 = "此人当前是SVIP会员，只能下载使用，高级会员专属、普通VIP专属、体验场景组";
            } else {
                String vipTimeout = data.getVipTimeout();
                if (TextUtils.isEmpty(vipTimeout)) {
                    return;
                }
                ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
                if (data.getVipId() == 1000) {
                    ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
                }
                String str3 = vipTimeout.substring(0, vipTimeout.indexOf(" ")) + " 到期";
                if (data.getVipId() == 139 || data.getVipId() == 142) {
                    ShouQuanTdScPop.this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
                }
                str2 = "此人当前是SVIP会员，可下载使用：高级会员专属、普通会员专属、体验场景组";
            }
            ShouQuanTdScPop.this.tvTip.setText(str2);
            ShouQuanTdScPop.this.m = data.getId();
            ShouQuanTdScPop.this.n = data.getUpUserId();
            if (this.e) {
                if (TextUtils.equals(ShouQuanTdScPop.this.n, glide.w_.a.b.b.i())) {
                    glide.w_.a.m.b.f("授权用户是自己的下级，不需要授权");
                } else {
                    ShouQuanTdScPop.this.k0();
                }
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();
    }

    public ShouQuanTdScPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
        this.flEdit.setVisibility(0);
        this.llShouQuanInfo.setVisibility(8);
        this.tvAffirm.setText("确认");
        this.tvTipTitle.setText("填写被授权的 易创会员手机号");
    }

    public View b() {
        View e = e(R.layout.pop_shou_quan_td_sc);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void k0() {
        BaseActivity baseActivity = (BaseActivity) i();
        TdScAuthRequestBean tdScAuthRequestBean = new TdScAuthRequestBean();
        tdScAuthRequestBean.setUserId(this.m);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).o2(tdScAuthRequestBean).f(baseActivity.k()), new a());
    }

    public String l0(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    public final void m0(String str, boolean z) {
        if (TextUtils.equals(str, glide.w_.a.b.b.g())) {
            glide.w_.a.m.b.f("填写的手机号是自己的当前账号，请填写其他手机号");
            return;
        }
        BaseActivity baseActivity = (BaseActivity) i();
        TdScAuthRequestBean tdScAuthRequestBean = new TdScAuthRequestBean();
        tdScAuthRequestBean.setPhone(str);
        glide.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).J0(tdScAuthRequestBean).f(baseActivity.j()), new b(str, z));
    }

    public void n0(c cVar) {
        this.l = cVar;
    }

    @OnClick({2131364299, 2131364579, R.id.tv_zt})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131364299) {
            if (id == 2131364579) {
                f();
                return;
            }
            if (id != 2131365718) {
                return;
            }
            String o = glide.w_.a.m.c.o(i());
            if (TextUtils.isEmpty(o)) {
                glide.w_.a.m.b.f("剪切板内容为空!");
                return;
            } else {
                this.editPhone.setText(o);
                glide.w_.a.m.b.f("粘贴成功!");
                return;
            }
        }
        int i = this.k;
        if (i == 0) {
            if (l.d(this.editPhone)) {
                m0(this.editPhone.getText().toString(), false);
            }
        } else if (i == 1) {
            if (this.m == 0) {
                m0(this.editPhone.getText().toString(), true);
            } else if (TextUtils.equals(this.n, glide.w_.a.b.b.i())) {
                glide.w_.a.m.b.f("授权用户是自己的下级，不需要授权");
            } else {
                k0();
            }
        }
    }
}
