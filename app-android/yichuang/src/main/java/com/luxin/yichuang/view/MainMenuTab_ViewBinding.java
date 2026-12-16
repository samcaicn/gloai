package com.luxin.yichuang.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MainMenuTab_ViewBinding implements Unbinder {
    public MainMenuTab a;

    @UiThread
    public MainMenuTab_ViewBinding(MainMenuTab mainMenuTab, View view) {
        this.a = mainMenuTab;
        mainMenuTab.ivTabIcon = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tab_icon, "field 'ivTabIcon'", ImageView.class);
        mainMenuTab.tvTabTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tab_title, "field 'tvTabTitle'", TextView.class);
        mainMenuTab.llNew = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_new, "field 'llNew'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        MainMenuTab mainMenuTab = this.a;
        if (mainMenuTab == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        mainMenuTab.ivTabIcon = null;
        mainMenuTab.tvTabTitle = null;
        mainMenuTab.llNew = null;
    }
}
