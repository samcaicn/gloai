package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelSoundEffectLyricPop extends BasePopupWindow {
    public a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public SelSoundEffectLyricPop(Context context) {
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
        View e = e(R.layout.pop_sel_sound_effect_lyric);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364579, R.id.fl_ss_gc, R.id.fl_zt_gc})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362260) {
            a aVar = this.k;
            if (aVar != null) {
                aVar.a(1);
            }
        } else if (id == 2131362308) {
            a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.a(2);
            }
        } else if (id == 2131364579) {
            f();
        }
        f();
    }
}
