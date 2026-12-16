package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassifyManagerDetailActivity_ViewBinding implements Unbinder {
    public PendantClassifyManagerDetailActivity a;

    @UiThread
    public PendantClassifyManagerDetailActivity_ViewBinding(PendantClassifyManagerDetailActivity pendantClassifyManagerDetailActivity, View view) {
        this.a = pendantClassifyManagerDetailActivity;
        pendantClassifyManagerDetailActivity.rvClassifyManager = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_classify_manager, "field 'rvClassifyManager'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        PendantClassifyManagerDetailActivity pendantClassifyManagerDetailActivity = this.a;
        if (pendantClassifyManagerDetailActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantClassifyManagerDetailActivity.rvClassifyManager = null;
    }
}
