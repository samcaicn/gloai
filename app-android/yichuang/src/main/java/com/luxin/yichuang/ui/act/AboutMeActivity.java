package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import glide.w_.a.m.b;
import glide.w_.a.m.c;
import glide.w_.a.m.k;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AboutMeActivity extends BaseActivity {
    public k g;

    @BindView(R.id.tv_channel)
    public TextView tvChannel;

    @BindView(R.id.tv_logoff)
    public TextView tvLogoff;

    @BindView(R.id.tv_user_id_num)
    public TextView tvUserIdNum;

    @BindView(R.id.tv_version)
    public TextView tvVersion;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AboutMeActivity.this.g.l();
        }
    }

    public static void G(Context context) {
        context.startActivity(new Intent(context, (Class<?>) AboutMeActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_about_me;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.fl_version, R.id.tv_copy_user_id, R.id.tv_logoff, R.id.fl_ba})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362145) {
            l();
            WebViewActivity.d0(this, "IPC备案号", "https://beian.miit.gov.cn/#/Integrated/index", false);
        } else if (id == 2131364641) {
            c.b(this.tvUserIdNum.getText().toString());
        } else {
            if (id != 2131365007) {
                return;
            }
            l();
            LogoffActivity.F(this);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        if (this.g.n() && this.g.h() == 1) {
            b.f("该升级为强制升级，请安装最新包");
            m().postDelayed(new a(), 500L);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.g = new k(this);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("关于我们");
        this.tvVersion.setText("V" + c.B());
        this.tvUserIdNum.setText(glide.w_.a.b.b.j().getId());
        this.tvLogoff.getPaint().setFlags(8);
        this.tvChannel.setText(c.n());
    }
}
