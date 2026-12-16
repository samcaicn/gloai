package com.luxin.yichuang.view.game;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameOneGoldView_ViewBinding implements Unbinder {
    public GameOneGoldView a;

    @UiThread
    public GameOneGoldView_ViewBinding(GameOneGoldView gameOneGoldView, View view) {
        this.a = gameOneGoldView;
        gameOneGoldView.tv_gold_title = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gold_title, "field 'tv_gold_title'", TextView.class);
        gameOneGoldView.tv_gold_end_num = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gold_end_num, "field 'tv_gold_end_num'", TextView.class);
        gameOneGoldView.tv_gold_num = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gold_num, "field 'tv_gold_num'", TextView.class);
        gameOneGoldView.tv_gold_state = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gold_state, "field 'tv_gold_state'", TextView.class);
        gameOneGoldView.iv_gold_icon = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_gold_icon, "field 'iv_gold_icon'", ImageView.class);
        gameOneGoldView.rv_old_data = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_old_data, "field 'rv_old_data'", RecyclerView.class);
        gameOneGoldView.tv_bottom_tip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bottom_tip, "field 'tv_bottom_tip'", TextView.class);
        gameOneGoldView.tv_gold_end_num2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gold_end_num2, "field 'tv_gold_end_num2'", TextView.class);
        gameOneGoldView.tv_w_num = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_w_num, "field 'tv_w_num'", TextView.class);
        gameOneGoldView.tv_w = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_w, "field 'tv_w'", TextView.class);
        gameOneGoldView.tv_gold_num2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gold_num2, "field 'tv_gold_num2'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        GameOneGoldView gameOneGoldView = this.a;
        if (gameOneGoldView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameOneGoldView.tv_gold_title = null;
        gameOneGoldView.tv_gold_end_num = null;
        gameOneGoldView.tv_gold_num = null;
        gameOneGoldView.tv_gold_state = null;
        gameOneGoldView.iv_gold_icon = null;
        gameOneGoldView.rv_old_data = null;
        gameOneGoldView.tv_bottom_tip = null;
        gameOneGoldView.tv_gold_end_num2 = null;
        gameOneGoldView.tv_w_num = null;
        gameOneGoldView.tv_w = null;
        gameOneGoldView.tv_gold_num2 = null;
    }
}
