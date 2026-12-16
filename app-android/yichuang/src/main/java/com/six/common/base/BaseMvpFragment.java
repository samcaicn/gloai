package com.six.common.base;

import android.view.View;
import f.w.a.c.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class BaseMvpFragment<P extends a> extends BaseFragment {
    public P g;

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.g = o();
    }

    public abstract P o();

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        P p = this.g;
        if (p != null) {
            p.onDestroy();
        }
        super.onDestroy();
    }
}
