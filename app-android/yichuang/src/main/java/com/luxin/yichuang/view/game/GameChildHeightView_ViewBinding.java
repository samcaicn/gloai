package com.luxin.yichuang.view.game;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameChildHeightView_ViewBinding implements Unbinder {
    public GameChildHeightView a;

    @UiThread
    public GameChildHeightView_ViewBinding(GameChildHeightView gameChildHeightView, View view) {
        this.a = gameChildHeightView;
        gameChildHeightView.tv_game_child_height_info = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_game_child_height_info, "field 'tv_game_child_height_info'", TextView.class);
        gameChildHeightView.tv_game_child_height_title = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_game_child_height_title, "field 'tv_game_child_height_title'", TextView.class);
        gameChildHeightView.tv_bottom_tip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bottom_tip, "field 'tv_bottom_tip'", TextView.class);
        gameChildHeightView.tv_bb_height = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bb_height, "field 'tv_bb_height'", TextView.class);
        gameChildHeightView.tv_mm_height = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_mm_height, "field 'tv_mm_height'", TextView.class);
        gameChildHeightView.tv_test_height_nan = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_test_height_nan, "field 'tv_test_height_nan'", TextView.class);
        gameChildHeightView.tv_test_height_nv = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_test_height_nv, "field 'tv_test_height_nv'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        GameChildHeightView gameChildHeightView = this.a;
        if (gameChildHeightView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameChildHeightView.tv_game_child_height_info = null;
        gameChildHeightView.tv_game_child_height_title = null;
        gameChildHeightView.tv_bottom_tip = null;
        gameChildHeightView.tv_bb_height = null;
        gameChildHeightView.tv_mm_height = null;
        gameChildHeightView.tv_test_height_nan = null;
        gameChildHeightView.tv_test_height_nv = null;
    }
}
