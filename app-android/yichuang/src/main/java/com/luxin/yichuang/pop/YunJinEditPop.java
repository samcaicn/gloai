package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinEditPop extends BasePopupWindow {
    public a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public YunJinEditPop(Context context) {
        super(context);
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
    }

    public View b() {
        View e = e(R.layout.pop_yun_jin_edit);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({R.id.tv_fold, R.id.tv_change_name, R.id.tv_change_index, R.id.tv_delete})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_change_index /* 2131364591 */:
                a aVar = this.k;
                if (aVar != null) {
                    aVar.a(2);
                    return;
                }
                return;
            case R.id.tv_change_name /* 2131364594 */:
                a aVar2 = this.k;
                if (aVar2 != null) {
                    aVar2.a(1);
                    return;
                }
                return;
            case R.id.tv_delete /* 2131364693 */:
                a aVar3 = this.k;
                if (aVar3 != null) {
                    aVar3.a(3);
                    return;
                }
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            default:
                return;
        }
    }
}
