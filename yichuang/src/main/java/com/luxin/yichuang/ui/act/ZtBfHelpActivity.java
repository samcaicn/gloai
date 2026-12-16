package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfHelpActivity extends BaseActivity {
    public static void F(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) ZtBfHelpActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.zt_bf_help_activity;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("主题备份与主题导入说明");
        this.e.a();
    }
}
