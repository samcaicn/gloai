package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.w_.a.b.c;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;
import glide.w_.a.m.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LogoffActivity extends BaseActivity {

    @BindView(2131361977)
    public CheckBox checkbox;

    @BindView(R.id.tv_logoff)
    public TextView tvLogoff;

    @BindView(R.id.tv_tip2)
    public TextView tvTip2;

    @BindView(R.id.tv_vip_info)
    public TextView tvVipInfo;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LogoffActivity.this.checkbox.isChecked()) {
                LogoffActivity.this.tvLogoff.setEnabled(true);
                LogoffActivity.this.tvLogoff.setBackgroundResource(2131232580);
            } else {
                LogoffActivity.this.tvLogoff.setEnabled(false);
                LogoffActivity.this.tvLogoff.setBackgroundResource(2131232581);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<Object>> {

            /* renamed from: com.luxin.yichuang.ui.act.LogoffActivity$b$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0050a implements Runnable {
                public RunnableC0050a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    LogoffActivity.this.o();
                    glide.w_.a.b.b.D();
                    c.i().f(MainActivity.class);
                }
            }

            public a() {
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
                glide.w_.a.m.b.f("注销成功");
                LogoffActivity.this.C("正在清理账号数据,请稍后...");
                d.a(new RunnableC0050a());
            }
        }

        public b() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            glide.a(((glide.w_.a.f.g_.a) e.a().b(glide.w_.a.f.g_.a.class)).e().f(LogoffActivity.this.k()), new a());
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void F(Context context) {
        context.startActivity(new Intent(context, (Class<?>) LogoffActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_logoff;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_logoff})
    public void onClick() {
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("您即将注销当前账号，注销后您的账号数据将会失效。剩余的会员时长，账户余额将会清零处理。请谨慎操作！");
        tipPop.m0(2131099694);
        tipPop.i0("清楚并注销");
        tipPop.p0(new b());
        tipPop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        String str;
        UserBean j = glide.w_.a.b.b.j();
        if (j.getVipStatus() == 1) {
            if (j.getVipType2() == 4) {
                str = "金牌会员";
            } else if (j.getVipId() == 138 || j.getVipId() == 141) {
                str = "SVIP终身会员";
            } else {
                str = (j.getVipId() == 139 || j.getVipId() == 142) ? "SVIP年卡会员" : "SVIP月卡会员";
            }
        } else {
            str = j.getVipType2() == 1 ? "特惠会员" : "非会员";
            if (j.getVipType2() == 3) {
                str = "特邀会员";
            }
            if (j.getVipType2() == 5) {
                str = "特供会员";
            }
            if (j.getVipType2() == 6) {
                str = "普通VIP";
            }
        }
        String str2 = "您的账号：" + j.getPhone() + "当前是" + str;
        if (!TextUtils.equals("非会员", str) && !TextUtils.equals("特邀会员", str)) {
            SpannableString spannableString = new SpannableString(str2);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099830));
            int indexOf = str2.indexOf(str);
            spannableString.setSpan(foregroundColorSpan, indexOf, str.length() + indexOf, 17);
            this.tvVipInfo.setText(spannableString);
        } else {
            this.tvVipInfo.setText(str2);
        }
        this.checkbox.setOnClickListener(new a());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("账户注销");
        SpannableString spannableString = new SpannableString("2.注销后再次登录是一个新的用户（非会员），将与原账号不在关联，再次使用会员功能需重新购买。");
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(R.color.color_349EFD)), 32, 45, 17);
        this.tvTip2.setText(spannableString);
    }
}
