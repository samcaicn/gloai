package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinGlActivity_ViewBinding implements Unbinder {
    public YunJinGlActivity a;

    @UiThread
    public YunJinGlActivity_ViewBinding(YunJinGlActivity yunJinGlActivity, View view) {
        this.a = yunJinGlActivity;
        yunJinGlActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        YunJinGlActivity yunJinGlActivity = this.a;
        if (yunJinGlActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        yunJinGlActivity.recyclerView = null;
    }
}
