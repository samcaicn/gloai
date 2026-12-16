package com.luxin.yichuang.view.game;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameBankCardView_ViewBinding implements Unbinder {
    public GameBankCardView a;

    @UiThread
    public GameBankCardView_ViewBinding(GameBankCardView gameBankCardView, View view) {
        this.a = gameBankCardView;
        gameBankCardView.rv_cur = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_cur, "field 'rv_cur'", RecyclerView.class);
        gameBankCardView.rv_old = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_old, "field 'rv_old'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        GameBankCardView gameBankCardView = this.a;
        if (gameBankCardView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameBankCardView.rv_cur = null;
        gameBankCardView.rv_old = null;
    }
}
