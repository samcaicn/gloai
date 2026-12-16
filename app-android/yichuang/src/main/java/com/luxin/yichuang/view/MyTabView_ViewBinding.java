package com.luxin.yichuang.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyTabView_ViewBinding implements Unbinder {
    public MyTabView a;

    @UiThread
    public MyTabView_ViewBinding(MyTabView myTabView, View view) {
        this.a = myTabView;
        myTabView.tvTabName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tab_name, "field 'tvTabName'", TextView.class);
        myTabView.ivTabLine = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tab_line, "field 'ivTabLine'", ImageView.class);
        myTabView.ivTabLine2 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tab_line2, "field 'ivTabLine2'", ImageView.class);
    }

    @CallSuper
    public void unbind() {
        MyTabView myTabView = this.a;
        if (myTabView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        myTabView.tvTabName = null;
        myTabView.ivTabLine = null;
        myTabView.ivTabLine2 = null;
    }
}
