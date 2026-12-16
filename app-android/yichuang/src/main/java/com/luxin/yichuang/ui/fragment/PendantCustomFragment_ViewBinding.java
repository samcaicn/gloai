package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantCustomFragment_ViewBinding implements Unbinder {
    public PendantCustomFragment a;

    @UiThread
    public PendantCustomFragment_ViewBinding(PendantCustomFragment pendantCustomFragment, View view) {
        this.a = pendantCustomFragment;
        pendantCustomFragment.rvRecentPendant = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_recent_pendant, "field 'rvRecentPendant'", RecyclerView.class);
        pendantCustomFragment.rvAllPendant = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_all_pendant, "field 'rvAllPendant'", RecyclerView.class);
        pendantCustomFragment.llRecentUse = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_recent_use, "field 'llRecentUse'", LinearLayout.class);
        pendantCustomFragment.llSlide = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_slide, "field 'llSlide'", LinearLayout.class);
        pendantCustomFragment.rvPendantClassify = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_pendant_classify, "field 'rvPendantClassify'", RecyclerView.class);
        pendantCustomFragment.llRvData = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_rv_data, "field 'llRvData'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        PendantCustomFragment pendantCustomFragment = this.a;
        if (pendantCustomFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantCustomFragment.rvRecentPendant = null;
        pendantCustomFragment.rvAllPendant = null;
        pendantCustomFragment.llRecentUse = null;
        pendantCustomFragment.llSlide = null;
        pendantCustomFragment.rvPendantClassify = null;
        pendantCustomFragment.llRvData = null;
    }
}
