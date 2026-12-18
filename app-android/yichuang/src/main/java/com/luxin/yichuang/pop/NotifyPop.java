package com.luxin.yichuang.pop;

import android.content.Context;
import android.os.CountDownTimer;
import android.widget.TextView;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.six.common.app.CommonApp;
import glide.g_.a.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NotifyPop extends CustomBasePop {
    public CountDownTimer m;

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
            NotifyPop.this.tvTensMilli.setText("0");
            NotifyPop.this.tvSingleMilli.setText("0");
            NotifyPop.this.f();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            TextView textView = NotifyPop.this.tvTensMinute;
            StringBuilder sb = new StringBuilder();
            long j2 = j / 1000;
            long j3 = j2 / 60;
            sb.append(j3 / 10);
            sb.append("");
            textView.setText(sb.toString());
            NotifyPop.this.tvSingleMinute.setText((j3 % 10) + "");
            TextView textView2 = NotifyPop.this.tvTensSecond;
            StringBuilder sb2 = new StringBuilder();
            long j4 = j2 % 60;
            sb2.append(j4 / 10);
            sb2.append("");
            textView2.setText(sb2.toString());
            NotifyPop.this.tvSingleSecond.setText((j4 % 10) + "");
            NotifyPop.this.tvTensMilli.setText(((j % 1000) / 100) + "");
            NotifyPop.this.tvSingleMilli.setText(((j % 100) % 10) + "");
        }
    }

    public NotifyPop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
    }

    public void I() {
        this.tvTitle.setText(this.l.getTitle());
        this.tvBtn.setText(this.l.getAnniu_text());
        b.u(CommonApp.e()).t(this.l.getPic_url()).Z(2131232369).A0(this.ivPic);
        h0();
    }

    @Override // com.luxin.yichuang.pop.CustomBasePop
    public int e0() {
        return R.layout.pop_notify;
    }

    public final void h0() {
        a aVar = new a(this.l.getCount_down() * 60 * 1000, 60L);
        this.m = aVar;
        aVar.start();
    }
}
