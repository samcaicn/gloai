package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateSelFragment2_ViewBinding implements Unbinder {
    public TemplateSelFragment2 a;

    @UiThread
    public TemplateSelFragment2_ViewBinding(TemplateSelFragment2 templateSelFragment2, View view) {
        this.a = templateSelFragment2;
        templateSelFragment2.rvZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zt, "field 'rvZt'", RecyclerView.class);
        templateSelFragment2.rvCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_cj, "field 'rvCj'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        TemplateSelFragment2 templateSelFragment2 = this.a;
        if (templateSelFragment2 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        templateSelFragment2.rvZt = null;
        templateSelFragment2.rvCj = null;
    }
}
