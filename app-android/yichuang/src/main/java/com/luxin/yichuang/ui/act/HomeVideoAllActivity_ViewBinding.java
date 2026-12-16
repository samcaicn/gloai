package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeVideoAllActivity_ViewBinding implements Unbinder {
    public HomeVideoAllActivity a;

    @UiThread
    public HomeVideoAllActivity_ViewBinding(HomeVideoAllActivity homeVideoAllActivity, View view) {
        this.a = homeVideoAllActivity;
        homeVideoAllActivity.rvVideo = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_video, "field 'rvVideo'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        HomeVideoAllActivity homeVideoAllActivity = this.a;
        if (homeVideoAllActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        homeVideoAllActivity.rvVideo = null;
    }
}
