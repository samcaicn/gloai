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
public class GameAncientWhView_ViewBinding implements Unbinder {
    public GameAncientWhView a;

    @UiThread
    public GameAncientWhView_ViewBinding(GameAncientWhView gameAncientWhView, View view) {
        this.a = gameAncientWhView;
        gameAncientWhView.tv_user_name2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_name2, "field 'tv_user_name2'", TextView.class);
        gameAncientWhView.tv_ancient_method = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_method, "field 'tv_ancient_method'", TextView.class);
        gameAncientWhView.iv_ancient_sex = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_ancient_sex, "field 'iv_ancient_sex'", ImageView.class);
        gameAncientWhView.tv_ancient_name = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_name, "field 'tv_ancient_name'", TextView.class);
        gameAncientWhView.tv_ancient_sex = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_sex, "field 'tv_ancient_sex'", TextView.class);
        gameAncientWhView.tv_ancient_years = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_years, "field 'tv_ancient_years'", TextView.class);
        gameAncientWhView.tv_ancient_id = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_id, "field 'tv_ancient_id'", TextView.class);
        gameAncientWhView.tv_ancient_origin = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_origin, "field 'tv_ancient_origin'", TextView.class);
        gameAncientWhView.tv_ancient_work_ing = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_work_ing, "field 'tv_ancient_work_ing'", TextView.class);
        gameAncientWhView.tv_ancient_family_heirloom = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_family_heirloom, "field 'tv_ancient_family_heirloom'", TextView.class);
        gameAncientWhView.tv_ancient_property = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_property, "field 'tv_ancient_property'", TextView.class);
        gameAncientWhView.tv_bottom_tip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bottom_tip, "field 'tv_bottom_tip'", TextView.class);
        gameAncientWhView.tv_ancient_title = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ancient_title, "field 'tv_ancient_title'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        GameAncientWhView gameAncientWhView = this.a;
        if (gameAncientWhView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameAncientWhView.tv_user_name2 = null;
        gameAncientWhView.tv_ancient_method = null;
        gameAncientWhView.iv_ancient_sex = null;
        gameAncientWhView.tv_ancient_name = null;
        gameAncientWhView.tv_ancient_sex = null;
        gameAncientWhView.tv_ancient_years = null;
        gameAncientWhView.tv_ancient_id = null;
        gameAncientWhView.tv_ancient_origin = null;
        gameAncientWhView.tv_ancient_work_ing = null;
        gameAncientWhView.tv_ancient_family_heirloom = null;
        gameAncientWhView.tv_ancient_property = null;
        gameAncientWhView.tv_bottom_tip = null;
        gameAncientWhView.tv_ancient_title = null;
    }
}
