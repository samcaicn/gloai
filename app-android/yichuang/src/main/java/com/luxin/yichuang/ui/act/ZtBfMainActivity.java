package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfMainActivity extends BaseActivity {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public a() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            intent.setData(Uri.parse("package:" + ZtBfMainActivity.this.getPackageName()));
            ZtBfMainActivity.this.startActivityForResult(intent, 1024);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void F(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) ZtBfMainActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.zt_bf_main_activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_help, R.id.fl_zt_dao_chu, R.id.fl_zt_dao_ru})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_zt_dao_chu /* 2131362306 */:
                l();
                ZtBfDaoChuSelActivity.H(this);
                return;
            case R.id.fl_zt_dao_ru /* 2131362307 */:
                if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
                    l();
                    ZtBfDaoRuActivity.e0(this);
                    return;
                }
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.i0("去开启");
                tipPop.l0("您的系统版本 访问内存卡数据需要开启权限");
                tipPop.p0(new a());
                tipPop.a0();
                return;
            case R.id.tv_help /* 2131364870 */:
                l();
                ZtBfHelpActivity.F(this);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download/直播魔盒/备份导入";
        String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download/直播魔盒/主题备份";
        c.f(str);
        c.f(str2);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("主题场景备份");
        this.e.a();
    }
}
