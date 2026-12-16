package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentTransaction;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.fragment.HomeZbExampleFragment;
import com.luxin.yichuang.ui.fragment.MaterialVipTgYetBuyFragment;
import com.luxin.yichuang.ui.fragment.MeGzFragment;
import com.luxin.yichuang.ui.fragment.NoticeFragment;
import com.luxin.yichuang.ui.fragment.ShouQuanFragment;
import com.luxin.yichuang.ui.fragment.ThemeFragment;
import com.six.common.base.BaseActivity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyFragmentActivity extends BaseActivity {
    public int g;
    public ShouQuanFragment h;

    public static void H(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) MyFragmentActivity.class);
        intent.putExtra("type", i);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        F();
    }

    public final void F() {
        boolean z;
        ShouQuanFragment shouQuanFragment = this.h;
        if (shouQuanFragment == null || !shouQuanFragment.v()) {
            z = true;
        } else {
            this.h.u();
            z = false;
        }
        if (z) {
            finish();
        }
    }

    public void G(String str) {
        this.e.setTitle(str);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_fragment;
    }

    public void onBackPressed() {
        F();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        switch (this.g) {
            case 2:
                this.e.setTitle("重要公告");
                this.e.a();
                beginTransaction.add(2131362137, NoticeFragment.B(2)).commit();
                return;
            case 3:
                this.e.setTitle("场景组下载");
                this.e.setIvBg(2131099969);
                this.e.f(0);
                this.e.a();
                beginTransaction.add(2131362137, ThemeFragment.D(2)).commit();
                return;
            case 4:
                this.e.setTitle("已购素材");
                this.e.setIvBg(2131099969);
                this.e.f(0);
                this.e.a();
                beginTransaction.add(2131362137, MaterialVipTgYetBuyFragment.q()).commit();
                return;
            case 5:
                this.e.setTitle("我的关注");
                this.e.setIvBg(2131099969);
                this.e.f(8);
                this.e.a();
                beginTransaction.add(2131362137, MeGzFragment.t()).commit();
                return;
            case 6:
                this.e.setTitle("授权团队素材下载权限");
                this.e.setIvBg(2131099969);
                this.e.f(8);
                ShouQuanFragment w = ShouQuanFragment.w();
                this.h = w;
                beginTransaction.add(2131362137, w).commit();
                return;
            case 7:
                this.e.setTitle("各行各业 场景搭建");
                this.e.setIvBg(2131099961);
                this.e.f(8);
                beginTransaction.add(2131362137, HomeZbExampleFragment.B(0)).commit();
                return;
            case 8:
                this.e.setTitle("如何推广赚钱");
                this.e.setIvBg(2131099961);
                this.e.f(8);
                beginTransaction.add(2131362137, HomeZbExampleFragment.B(1)).commit();
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("type", 0);
    }
}
