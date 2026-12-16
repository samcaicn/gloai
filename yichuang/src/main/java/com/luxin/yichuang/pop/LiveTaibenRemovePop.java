package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveTaibenRemovePop extends BasePopupWindow {
    public a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();

        void b();
    }

    public LiveTaibenRemovePop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099930));
    }

    public View b() {
        View e = e(R.layout.pop_live_taiben_remove);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364579, R.id.ll_remove, R.id.ll_edit})
    public void onClick(View view) {
        a aVar;
        int id = view.getId();
        if (id == 2131363116) {
            a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.b();
            }
        } else if (id == 2131363371 && (aVar = this.k) != null) {
            aVar.a();
        }
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
