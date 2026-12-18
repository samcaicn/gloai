package com.luxin.yichuang.pop;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.bean.VipRetainBean;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SpecialOfferPop extends BasePopupWindow {

    @BindView(R.id.iv_special_bg)
    public ImageView ivSpecialBg;
    public CountDownTimer k;
    public VipRetainBean l;
    public Context m;
    public b n;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(R.id.tv_singe_milli)
    public TextView tvSingleMilli;

    @BindView(R.id.tv_singe_minute)
    public TextView tvSingleMinute;

    @BindView(R.id.tv_singe_second)
    public TextView tvSingleSecond;

    @BindView(R.id.tv_tens_milli)
    public TextView tvTensMilli;

    @BindView(R.id.tv_tens_minute)
    public TextView tvTensMinute;

    @BindView(R.id.tv_tens_second)
    public TextView tvTensSecond;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends CountDownTimer {
        public a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SpecialOfferPop.this.tvTensMilli.setText("0");
            SpecialOfferPop.this.tvSingleMilli.setText("0");
            SpecialOfferPop.this.f();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            TextView textView = SpecialOfferPop.this.tvTensMinute;
            StringBuilder sb = new StringBuilder();
            long j2 = j / 1000;
            long j3 = j2 / 60;
            sb.append(j3 / 10);
            sb.append("");
            textView.setText(sb.toString());
            SpecialOfferPop.this.tvSingleMinute.setText((j3 % 10) + "");
            TextView textView2 = SpecialOfferPop.this.tvTensSecond;
            StringBuilder sb2 = new StringBuilder();
            long j4 = j2 % 60;
            sb2.append(j4 / 10);
            sb2.append("");
            textView2.setText(sb2.toString());
            SpecialOfferPop.this.tvSingleSecond.setText((j4 % 10) + "");
            SpecialOfferPop.this.tvTensMilli.setText(((j % 1000) / 100) + "");
            SpecialOfferPop.this.tvSingleMilli.setText(((j % 100) % 10) + "");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void affirm();

        void cancel();
    }

    public SpecialOfferPop(Context context) {
        super(context);
        this.m = context;
        W(80);
        P(true);
        T(true);
    }

    public void I() {
        super.I();
        glide.g_.a.b.u(this.m).t(this.l.getPic_url()).Z(R.drawable.bg_special_offer).A0(this.ivSpecialBg);
        this.tvAffirm.setText(this.l.getButton_text());
        g0();
    }

    public View b() {
        View e = e(R.layout.pop_special_offer);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(b bVar) {
        this.n = bVar;
    }

    public void f0(VipRetainBean vipRetainBean) {
        this.l = vipRetainBean;
    }

    public final void g0() {
        a aVar = new a(this.l.getCount_down() * 60 * 1000, 80L);
        this.k = aVar;
        aVar.start();
    }

    @OnClick({2131364579, 2131364299})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == 2131364299) {
            this.n.affirm();
        } else if (id == 2131364579) {
            this.n.cancel();
        }
        this.k.cancel();
        f();
    }

    public boolean q() {
        return false;
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
