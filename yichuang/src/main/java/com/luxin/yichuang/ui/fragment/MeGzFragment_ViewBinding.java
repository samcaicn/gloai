package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MeGzFragment_ViewBinding implements Unbinder {
    public MeGzFragment a;

    @UiThread
    public MeGzFragment_ViewBinding(MeGzFragment meGzFragment, View view) {
        this.a = meGzFragment;
        meGzFragment.rvMeGz = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_me_gz, "field 'rvMeGz'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        MeGzFragment meGzFragment = this.a;
        if (meGzFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        meGzFragment.rvMeGz = null;
    }
}
