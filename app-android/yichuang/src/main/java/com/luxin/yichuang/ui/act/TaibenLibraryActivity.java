package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.fragment.TaibenFragment;
import com.six.common.base.BaseActivity;
import glide.r_.a.p.h0.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenLibraryActivity extends BaseActivity {

    @BindView(R.id.tv_help)
    public TextView tvHelp;

    public static void F(Context context) {
        context.startActivity(new Intent(context, (Class<?>) TaibenLibraryActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_taiben_library;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_help})
    public void onClick(View view) {
        if (view.getId() != 2131364870) {
            return;
        }
        l();
        a.b(this, "taiben_use_course");
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("提词库");
        this.e.setIvBg(2131099969);
        this.e.f(0);
        this.tvHelp.setVisibility(8);
        getSupportFragmentManager().beginTransaction().add(2131362137, TaibenFragment.L(1)).commit();
    }
}
