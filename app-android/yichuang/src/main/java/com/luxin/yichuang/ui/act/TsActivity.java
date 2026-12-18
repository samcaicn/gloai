package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TsActivity extends BaseActivity {

    @BindView(R.id.tv_yj)
    public TextView tvYj;

    public static void F(Context context) {
        context.startActivity(new Intent(context, (Class<?>) TsActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_ts;
    }

    @OnClick({R.id.tv_yj})
    public void onClick(View view) {
        if (view.getId() != 2131365672) {
            return;
        }
        c.b(this.tvYj.getText().toString());
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
    }
}
