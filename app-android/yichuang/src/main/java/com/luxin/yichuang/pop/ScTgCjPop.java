package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.PhotosActivity;
import com.luxin.yichuang.ui.act.ScTgActivity;
import com.luxin.yichuang.ui.act.ScTgSelActivity;
import f.w.a.h.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgCjPop extends BasePopupWindow {
    public ScTgCjPop(Context context) {
        super(context);
        W(17);
        Q(context.getResources().getColor(2131099698));
        P(true);
        T(true);
    }

    public View b() {
        View e = e(R.layout.pop_sc_tg_cj);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({R.id.tv_sel_cj, R.id.tv_sel_photo, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364579) {
            f();
            return;
        }
        if (id == 2131365315) {
            ScTgSelActivity.Q(i(), "场景");
            f();
        } else {
            if (id != 2131365326) {
                return;
            }
            c.c(true, false, true);
            c.b(1, 0);
            c.h = true;
            c.i = false;
            PhotosActivity.I(i(), ScTgActivity.class.getName());
            f();
        }
    }
}
