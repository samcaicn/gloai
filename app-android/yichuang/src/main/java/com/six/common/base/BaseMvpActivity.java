package com.six.common.base;

import f.w.a.c.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class BaseMvpActivity<P extends a> extends BaseActivity {
    public P g;

    public abstract P F();

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        P p = this.g;
        if (p != null) {
            p.onDestroy();
        }
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.g = F();
    }
}
