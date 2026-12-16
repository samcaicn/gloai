package com.luxin.yichuang.view;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatCustomizeKeyBoardView_ViewBinding implements Unbinder {
    public FloatCustomizeKeyBoardView a;

    @UiThread
    public FloatCustomizeKeyBoardView_ViewBinding(FloatCustomizeKeyBoardView floatCustomizeKeyBoardView, View view) {
        this.a = floatCustomizeKeyBoardView;
        floatCustomizeKeyBoardView.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        floatCustomizeKeyBoardView.tvTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_djw_connect_tip, "field 'tvTip'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        FloatCustomizeKeyBoardView floatCustomizeKeyBoardView = this.a;
        if (floatCustomizeKeyBoardView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        floatCustomizeKeyBoardView.recyclerView = null;
        floatCustomizeKeyBoardView.tvTip = null;
    }
}
