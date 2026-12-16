package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtDaoRuTypeSelPop extends BasePopupWindow {
    public a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public ZtDaoRuTypeSelPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        l().setFocusable(false);
    }

    public View b() {
        View e = e(R.layout.pop_zt_dao_ru_type_sel);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({R.id.ll_delete_old, R.id.ll_add_end, 2131362404})
    public void onViewClicked(View view) {
        a aVar;
        int id = view.getId();
        if (id == 2131362942) {
            a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.a(2);
            }
        } else if (id == 2131363093 && (aVar = this.k) != null) {
            aVar.a(1);
        }
        f();
    }
}
