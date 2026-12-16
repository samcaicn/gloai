package com.luxin.yichuang.view.game;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameDelayRetireView_ViewBinding implements Unbinder {
    public GameDelayRetireView a;

    @UiThread
    public GameDelayRetireView_ViewBinding(GameDelayRetireView gameDelayRetireView, View view) {
        this.a = gameDelayRetireView;
        gameDelayRetireView.tv_delay_retire_title = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_delay_retire_title, "field 'tv_delay_retire_title'", TextView.class);
        gameDelayRetireView.tv_birth_date = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_birth_date, "field 'tv_birth_date'", TextView.class);
        gameDelayRetireView.tv_sex = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sex, "field 'tv_sex'", TextView.class);
        gameDelayRetireView.tv_woman55 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_woman55, "field 'tv_woman55'", TextView.class);
        gameDelayRetireView.tv_retire_age = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_retire_age, "field 'tv_retire_age'", TextView.class);
        gameDelayRetireView.tv_retire_date = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_retire_date, "field 'tv_retire_date'", TextView.class);
        gameDelayRetireView.tv_delay_date = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_delay_date, "field 'tv_delay_date'", TextView.class);
        gameDelayRetireView.ll_woman50 = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_woman50, "field 'll_woman50'", LinearLayout.class);
        gameDelayRetireView.tv_retire_age2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_retire_age2, "field 'tv_retire_age2'", TextView.class);
        gameDelayRetireView.tv_retire_date2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_retire_date2, "field 'tv_retire_date2'", TextView.class);
        gameDelayRetireView.tv_delay_date2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_delay_date2, "field 'tv_delay_date2'", TextView.class);
        gameDelayRetireView.tv_bottom_tip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bottom_tip, "field 'tv_bottom_tip'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        GameDelayRetireView gameDelayRetireView = this.a;
        if (gameDelayRetireView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameDelayRetireView.tv_delay_retire_title = null;
        gameDelayRetireView.tv_birth_date = null;
        gameDelayRetireView.tv_sex = null;
        gameDelayRetireView.tv_woman55 = null;
        gameDelayRetireView.tv_retire_age = null;
        gameDelayRetireView.tv_retire_date = null;
        gameDelayRetireView.tv_delay_date = null;
        gameDelayRetireView.ll_woman50 = null;
        gameDelayRetireView.tv_retire_age2 = null;
        gameDelayRetireView.tv_retire_date2 = null;
        gameDelayRetireView.tv_delay_date2 = null;
        gameDelayRetireView.tv_bottom_tip = null;
    }
}
