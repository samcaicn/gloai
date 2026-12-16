package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameTipActivity_ViewBinding implements Unbinder {
    public GameTipActivity a;

    @UiThread
    public GameTipActivity_ViewBinding(GameTipActivity gameTipActivity, View view) {
        this.a = gameTipActivity;
        gameTipActivity.tv_tip = (TextView) Utils.findRequiredViewAsType(view, 2131365523, "field 'tv_tip'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        GameTipActivity gameTipActivity = this.a;
        if (gameTipActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameTipActivity.tv_tip = null;
    }
}
