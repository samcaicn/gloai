package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.InvitationInfoBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;
import glide.w_.a.m.g;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class InvitationCodeFillPop extends BasePopupWindow {

    @BindView(R.id.edit_invitation)
    public EditText editInvitation;

    @BindView(2131362373)
    public ImageView ivBg;
    public c k;

    @BindView(2131365523)
    public TextView tvTip;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            TextView textView;
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "填写邀请码弹窗提示_文案：" + value123);
            if (TextUtils.isEmpty(value123) || (textView = InvitationCodeFillPop.this.tvTip) == null) {
                return;
            }
            textView.setText(value123);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<InvitationInfoBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<InvitationInfoBean> baseObjectResponse) {
            if (InvitationCodeFillPop.this.k != null) {
                InvitationInfoBean data = baseObjectResponse.getData();
                if (glide.w_.a.b.b.s()) {
                    data.setStr("邀请码填写成功");
                }
                InvitationCodeFillPop.this.k.a(data);
            }
            InvitationCodeFillPop.this.f();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(InvitationInfoBean invitationInfoBean);
    }

    public InvitationCodeFillPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        if (glide.w_.a.b.b.y()) {
            this.ivBg.setImageResource(R.drawable.bg_invitation_code_fill2);
        } else {
            this.ivBg.setImageResource(R.drawable.bg_invitation_code_fill);
        }
        this.tvTip.setVisibility(4);
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("yaoqingma_limit");
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new a());
    }

    public View b() {
        View e = e(R.layout.pop_invitation_code_fill);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void f0(String str) {
        BaseActivity baseActivity = (BaseActivity) i();
        if (baseActivity != null) {
            CommonRequest commonRequest = new CommonRequest();
            commonRequest.setDiscountCode(str);
            glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).m1(commonRequest).f(baseActivity.k()), new b());
        }
    }

    public void g0(c cVar) {
        this.k = cVar;
    }

    @OnClick({R.id.tv_ctrl, R.id.iv_invitation, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            f();
            return;
        }
        if (id == 2131362551) {
            String obj = this.editInvitation.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                glide.w_.a.m.b.f("请输入邀请码");
                return;
            } else {
                f0(obj);
                return;
            }
        }
        if (id != 2131364650) {
            return;
        }
        String b2 = g.b(i());
        if (TextUtils.isEmpty(b2)) {
            glide.w_.a.m.b.f("剪切板内容为空");
            return;
        }
        if (b2 != null) {
            b2 = b2.replace("邀请码:", "").replace("邀请码：", "");
        }
        this.editInvitation.setText(b2);
        glide.w_.a.m.b.f("粘贴成功");
    }
}
