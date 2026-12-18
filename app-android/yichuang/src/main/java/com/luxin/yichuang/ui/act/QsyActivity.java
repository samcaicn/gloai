package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.QsyBean;
import com.luxin.yichuang.net.requestBean.QsyRequest;
import com.luxin.yichuang.pop.QsyTipPop;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import glide.g_.a.e;
import glide.w_.a.m.b;
import glide.w_.a.m.c;
import glide.w_.a.m.f;
import glide.w_.a.m.g;
import glide.w_.a.m.i;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import k.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class QsyActivity extends BaseActivity {

    @BindView(R.id.edit_link)
    public EditText editLink;
    public String g;
    public int h;

    @BindView(R.id.iv_explanation)
    public ImageView ivExplanation;

    @BindView(R.id.iv_user_head)
    public ImageView ivUserHead;

    @BindView(R.id.tv_count)
    public TextView tvCount;

    @BindView(2131365057)
    public TextView tvName;

    @BindView(R.id.tv_skip_vip)
    public TextView tvSkipVip;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements l<QsyBean> {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r5v6, types: [com.luxin.yichuang.ui.act.QsyActivity, android.content.Context, com.six.common.base.BaseActivity] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(QsyBean qsyBean) {
            QsyActivity.this.o();
            QsyActivity.this.g = qsyBean.getObj();
            if (!qsyBean.getCode().equals("1000") || TextUtils.isEmpty(QsyActivity.this.g)) {
                b.f(qsyBean.getMessage());
                return;
            }
            int d = i.d("cur_qsy_cunt", 0) + 1;
            i.l("qsy_time", System.currentTimeMillis());
            i.k("cur_qsy_cunt", d);
            QsyActivity.this.J();
            var r5 = QsyActivity.this;
            r5.l();
            QsySaveVideoActivity.d0(r5, QsyActivity.this.g);
        }

        public void onComplete() {
        }

        public void onError(Throwable th) {
            QsyActivity.this.o();
        }

        public void onSubscribe(k.a.q.b bVar) {
        }
    }

    public static void K(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) QsyActivity.class));
    }

    public String I(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    public final void J() {
        String str;
        UserBean j = glide.w_.a.b.b.j();
        l();
        e i = glide.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i.G0(j.getHeadImage());
        i.A0(this.ivUserHead);
        if (TextUtils.isEmpty(j.getName())) {
            this.tvName.setText("尾号：" + I(j.getPhone()));
        } else {
            this.tvName.setText(j.getName());
        }
        this.tvSkipVip.setVisibility(0);
        String str2 = "非会员";
        int i2 = 5;
        int i3 = 1;
        if (j.getVipStatus() != 1) {
            int i4 = 2;
            if (j.getVipType2() == 1) {
                str2 = "特惠会员";
                i3 = 2;
            }
            if (j.getVipType2() == 3) {
                str2 = "特邀会员";
            } else {
                i4 = i3;
            }
            if (j.getVipType2() == 5) {
                str2 = "特供会员";
                i2 = 3;
            } else {
                i2 = i4;
            }
            if (j.getVipType2() == 6) {
                str = "普通VIP";
                i2 = 3;
            } else {
                str = str2;
            }
        } else if (j.getVipType2() == 4) {
            this.tvSkipVip.setVisibility(8);
            str = "金牌会员";
            i2 = 100;
        } else if (j.getVipId() == 138 || j.getVipId() == 141) {
            str = "SVIP终身会员";
        } else {
            if (!TextUtils.isEmpty(j.getVipTimeout())) {
                str2 = j.getVipId() == 1000 ? "SVIP体验会员" : "SVIP月卡会员";
                i3 = 3;
            }
            if (j.getVipId() == 139 || j.getVipId() == 142) {
                str = "SVIP年卡会员";
                i2 = 4;
            } else {
                str = str2;
                i2 = i3;
            }
        }
        try {
            long e = i.e("qsy_time");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String format = simpleDateFormat.format(Long.valueOf(e));
            glide.w_.a.m.a.b("aaat", "now:" + e);
            glide.w_.a.m.a.b("aaat", "simpleDateFormat.format(now):" + format);
            long time = simpleDateFormat.parse(format).getTime();
            long j2 = 86400000 + time;
            glide.w_.a.m.a.b("aaat", "date.getTime():" + time);
            if (System.currentTimeMillis() - j2 > 0) {
                i.l("qsy_time", System.currentTimeMillis());
                i.k("cur_qsy_cunt", 0);
                glide.w_.a.m.a.b("aaat", "比上次去水印那天凌晨的毫秒数还大_到第二天了");
            } else {
                glide.w_.a.m.a.b("aaat", "还是当天");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        int d = i.d("cur_qsy_cunt", 0);
        this.h = i2 - d;
        glide.w_.a.m.a.b("aaat", "curUseCunt:" + d);
        if (this.h < 0) {
            this.h = 0;
        }
        if (i2 == 100) {
            this.tvCount.setText("您当前是金牌会员，可无限次使用去水印功能");
            this.h = 100;
            return;
        }
        String str3 = "您当前是" + str + "  每日可用 " + i2 + " 次/今日剩余 " + this.h + " 次";
        SpannableString spannableString = new SpannableString(str3);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(c.p(2131099838));
        int indexOf = str3.indexOf("剩余");
        spannableString.setSpan(foregroundColorSpan, indexOf + 3, indexOf + 4, 17);
        this.tvCount.setText(spannableString);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_qsy;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        glide.w_.a.m.a.b("aaat", "跳转了会员界面");
        J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_skip_vip, R.id.tv_paste, R.id.tv_clean, R.id.tv_qsy})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_clean /* 2131364608 */:
                this.editLink.setText("");
                return;
            case R.id.tv_paste /* 2131365125 */:
                l();
                String b = g.b(this);
                if (TextUtils.isEmpty(b)) {
                    b.f("剪切板内容为空");
                    return;
                } else {
                    this.editLink.setText(b);
                    return;
                }
            case R.id.tv_qsy /* 2131365231 */:
                if (this.h <= 0) {
                    J();
                }
                if (this.h <= 0) {
                    l();
                    new QsyTipPop(this).a0();
                    return;
                }
                String obj = this.editLink.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    b.f("请输入视频连接");
                    return;
                }
                QsyRequest qsyRequest = new QsyRequest();
                qsyRequest.setUserId(glide.w_.a.b.b.i());
                qsyRequest.setUrl(obj);
                String a2 = glide.a(qsyRequest);
                String a3 = glide.w_.a.f.k_.a.a("sglparassglparas", a2);
                HashMap hashMap = new HashMap();
                hashMap.put("para", a3);
                glide.w_.a.m.a.a("request:" + a2);
                glide.w_.a.m.a.a("encryptStr:" + a3);
                C("正在去水印，请稍后...");
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.b) glide.r_.a.h.e.a.a().b(glide.r_.a.h.d.b.class)).a(hashMap).f(j()), new a());
                return;
            case R.id.tv_skip_vip /* 2131365399 */:
                l();
                QsyTipPop qsyTipPop = new QsyTipPop(this);
                qsyTipPop.e0("取消");
                qsyTipPop.a0();
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("找素材 去水印");
        this.e.a();
        J();
    }
}
