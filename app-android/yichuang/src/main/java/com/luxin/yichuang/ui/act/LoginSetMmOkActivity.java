package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;
import glide.w_.a.b.b;
import glide.w_.a.b.c;
import glide.w_.a.d.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginSetMmOkActivity extends BaseActivity {

    @BindView(R.id.tv_mm)
    public TextView tvMm;

    @BindView(R.id.tv_phone)
    public TextView tvPhone;

    public static void F(Context context) {
        context.startActivity(new Intent(context, (Class<?>) LoginSetMmOkActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_login_set_ok_mm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_use_mm})
    public void onClick(View view) {
        if (view.getId() != 2131365577) {
            return;
        }
        if (!c.i().b(SettingActivity.class)) {
            if (!c.i().b(ShareZtDaoRuActivity.class)) {
                l();
                MainActivity.C1(this);
            }
            q.a.a.c.c().l(new e(2));
        }
        finish();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.tvPhone.setText(b.g());
        this.tvMm.setText(b.j().getPwd());
    }
}
