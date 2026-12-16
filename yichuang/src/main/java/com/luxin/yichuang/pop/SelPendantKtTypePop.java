package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelPendantKtTypePop extends BasePopupWindow {
    public a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public SelPendantKtTypePop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099699));
        N(false);
        l().setFocusable(false);
        U(false);
    }

    public View b() {
        View e = e(R.layout.pop_sel_pendant_kt_type);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({2131362404, R.id.ll_kl, R.id.ll_klan, R.id.ll_no_kl})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
                f();
                return;
            case R.id.ll_kl /* 2131363189 */:
                a aVar = this.k;
                if (aVar != null) {
                    aVar.a(1);
                    f();
                    return;
                }
                return;
            case R.id.ll_klan /* 2131363191 */:
                a aVar2 = this.k;
                if (aVar2 != null) {
                    aVar2.a(3);
                    f();
                    return;
                }
                return;
            case R.id.ll_no_kl /* 2131363257 */:
                a aVar3 = this.k;
                if (aVar3 != null) {
                    aVar3.a(2);
                    f();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
