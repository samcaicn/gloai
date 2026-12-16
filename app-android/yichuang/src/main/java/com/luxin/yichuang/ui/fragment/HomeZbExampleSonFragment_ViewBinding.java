package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeZbExampleSonFragment_ViewBinding implements Unbinder {
    public HomeZbExampleSonFragment a;

    @UiThread
    public HomeZbExampleSonFragment_ViewBinding(HomeZbExampleSonFragment homeZbExampleSonFragment, View view) {
        this.a = homeZbExampleSonFragment;
        homeZbExampleSonFragment.rvZbExample = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zb_example, "field 'rvZbExample'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        HomeZbExampleSonFragment homeZbExampleSonFragment = this.a;
        if (homeZbExampleSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        homeZbExampleSonFragment.rvZbExample = null;
    }
}
