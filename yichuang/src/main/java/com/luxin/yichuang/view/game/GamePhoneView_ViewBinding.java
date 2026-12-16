package com.luxin.yichuang.view.game;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GamePhoneView_ViewBinding implements Unbinder {
    public GamePhoneView a;

    @UiThread
    public GamePhoneView_ViewBinding(GamePhoneView gamePhoneView, View view) {
        this.a = gamePhoneView;
        gamePhoneView.tv_phone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_phone, "field 'tv_phone'", TextView.class);
        gamePhoneView.tv_game_phone_title = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_game_phone_title, "field 'tv_game_phone_title'", TextView.class);
        gamePhoneView.tv_bottom_tip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bottom_tip, "field 'tv_bottom_tip'", TextView.class);
        gamePhoneView.tv_phone_end = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_phone_end, "field 'tv_phone_end'", TextView.class);
        gamePhoneView.tv_price = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_price, "field 'tv_price'", TextView.class);
        gamePhoneView.tv_level = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_level, "field 'tv_level'", TextView.class);
        gamePhoneView.tv_proposal = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_proposal, "field 'tv_proposal'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        GamePhoneView gamePhoneView = this.a;
        if (gamePhoneView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gamePhoneView.tv_phone = null;
        gamePhoneView.tv_game_phone_title = null;
        gamePhoneView.tv_bottom_tip = null;
        gamePhoneView.tv_phone_end = null;
        gamePhoneView.tv_price = null;
        gamePhoneView.tv_level = null;
        gamePhoneView.tv_proposal = null;
    }
}
