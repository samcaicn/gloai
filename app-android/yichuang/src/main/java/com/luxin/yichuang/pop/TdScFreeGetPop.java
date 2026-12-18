package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.CloudDiskActivity;
import com.six.common.app.CommonApp;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import glide.w_.a.m.b;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScFreeGetPop extends BasePopupWindow {

    @BindView(2131361977)
    public CheckBox checkbox;

    @BindView(R.id.tv_state1)
    public TextView tvState1;

    @BindView(R.id.tv_state2)
    public TextView tvState2;

    @BindView(R.id.tv_state3)
    public TextView tvState3;

    @BindView(R.id.tv_xy)
    public TextView tvXy;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<String>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            if (TdScFreeGetPop.this.tvState1 == null) {
                return;
            }
            b.f("领取成功");
            CloudDiskActivity.e0(TdScFreeGetPop.this.i());
            TdScFreeGetPop.this.i().finish();
            TdScFreeGetPop.this.f();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public TdScFreeGetPop(Context context) {
        super(context);
        Q(context.getResources().getColor(2131099698));
        W(80);
        P(true);
        T(true);
        SpannableString spannableString = new SpannableString("使用前请先阅读并了解《团队素材服务协议》");
        spannableString.setSpan(new ForegroundColorSpan(c.p(R.color.color_467AF1)), 10, 20, 17);
        spannableString.setSpan(new glide.w_.a.k.a(i(), "团队素材服务协议", "http://api.ycxj.top/upload/qingquanxieyi.html"), 10, 20, 17);
        this.tvXy.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
        this.tvXy.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvXy.setText(spannableString);
        f0();
        g0();
        h0();
    }

    public View b() {
        View e = e(R.layout.pop_td_sc_free_get);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void e0() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).e(), new a());
    }

    public final void f0() {
        String str;
        UserBean j = glide.w_.a.b.b.j();
        if (j.getVipStatus() == 1) {
            str = j.getVipType2() == 4 ? "金牌会员" : (j.getVipId() == 138 || j.getVipId() == 141) ? "SVIP终身会员" : (j.getVipId() == 139 || j.getVipId() == 142) ? "SVIP年卡会员" : "SVIP月卡会员";
        } else {
            String str2 = j.getVipType2() == 1 ? "特惠会员" : "非会员";
            if (j.getVipType2() == 3) {
                str2 = "特邀会员";
            }
            if (j.getVipType2() == 5) {
                str2 = "特供会员";
            }
            str = j.getVipType2() == 6 ? "普通VIP" : str2;
        }
        String str3 = "您是" + str + "，可免费领取A基础套餐";
        SpannableString spannableString = new SpannableString(str3);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(c.p(R.color.color_FFAC4A));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(c.p(R.color.color_5C95FF));
        int indexOf = str3.indexOf(str);
        int indexOf2 = str3.indexOf("A基础套餐");
        spannableString.setSpan(foregroundColorSpan, indexOf, str.length() + indexOf, 17);
        spannableString.setSpan(foregroundColorSpan2, indexOf2, indexOf2 + 5, 17);
        this.tvState1.setText(spannableString);
    }

    public final void g0() {
        SpannableString spannableString = new SpannableString("领取后您将拥有1个可以分享给学员使用的场景组， 上传空间1024MB");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(c.p(R.color.color_5C95FF));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(c.p(R.color.color_5C95FF));
        spannableString.setSpan(foregroundColorSpan, 7, 8, 17);
        spannableString.setSpan(foregroundColorSpan2, 28, 34, 17);
        this.tvState2.setText(spannableString);
    }

    public final void h0() {
        SpannableString spannableString = new SpannableString("此团队素材功能有效期为1年（领取成功后开始计算）");
        spannableString.setSpan(new ForegroundColorSpan(c.p(R.color.color_5C95FF)), 11, 12, 17);
        this.tvState3.setText(spannableString);
    }

    @OnClick({R.id.tv_get})
    public void onViewClicked(View view) {
        if (view.getId() != 2131364828) {
            return;
        }
        if (this.checkbox.isChecked()) {
            e0();
        } else {
            b.f("请先阅读并且同意团队素材服务协议");
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
