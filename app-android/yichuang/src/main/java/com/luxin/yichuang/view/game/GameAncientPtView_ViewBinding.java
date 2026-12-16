package com.luxin.yichuang.view.game;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameAncientPtView_ViewBinding implements Unbinder {
    public GameAncientPtView a;

    @UiThread
    public GameAncientPtView_ViewBinding(GameAncientPtView gameAncientPtView, View view) {
        this.a = gameAncientPtView;
        gameAncientPtView.tv_ancient_method = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_method, "field 'tv_ancient_method'", TextView.class);
        gameAncientPtView.iv_ancient_sex = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_ancient_sex, "field 'iv_ancient_sex'", ImageView.class);
        gameAncientPtView.tv_user_name2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_name2, "field 'tv_user_name2'", TextView.class);
        gameAncientPtView.tv_ancient_sex = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_sex, "field 'tv_ancient_sex'", TextView.class);
        gameAncientPtView.tv_ancient_years = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_years, "field 'tv_ancient_years'", TextView.class);
        gameAncientPtView.tv_ancient_id = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_id, "field 'tv_ancient_id'", TextView.class);
        gameAncientPtView.tv_ancient_origin = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_origin, "field 'tv_ancient_origin'", TextView.class);
        gameAncientPtView.tv_ancient_work_ing = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_work_ing, "field 'tv_ancient_work_ing'", TextView.class);
        gameAncientPtView.tv_ancient_family_heirloom = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_family_heirloom, "field 'tv_ancient_family_heirloom'", TextView.class);
        gameAncientPtView.tv_bottom_tip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bottom_tip, "field 'tv_bottom_tip'", TextView.class);
        gameAncientPtView.tv_ancient_title = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_title, "field 'tv_ancient_title'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        GameAncientPtView gameAncientPtView = this.a;
        if (gameAncientPtView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameAncientPtView.tv_ancient_method = null;
        gameAncientPtView.iv_ancient_sex = null;
        gameAncientPtView.tv_user_name2 = null;
        gameAncientPtView.tv_ancient_sex = null;
        gameAncientPtView.tv_ancient_years = null;
        gameAncientPtView.tv_ancient_id = null;
        gameAncientPtView.tv_ancient_origin = null;
        gameAncientPtView.tv_ancient_work_ing = null;
        gameAncientPtView.tv_ancient_family_heirloom = null;
        gameAncientPtView.tv_bottom_tip = null;
        gameAncientPtView.tv_ancient_title = null;
    }
}
