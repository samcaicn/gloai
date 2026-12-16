package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgYetBuySonFragment_ViewBinding implements Unbinder {
    public MaterialVipTgYetBuySonFragment a;

    @UiThread
    public MaterialVipTgYetBuySonFragment_ViewBinding(MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment, View view) {
        this.a = materialVipTgYetBuySonFragment;
        materialVipTgYetBuySonFragment.editSearchSc = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_sc, "field 'editSearchSc'", EditText.class);
        materialVipTgYetBuySonFragment.rvSc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_sc, "field 'rvSc'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = this.a;
        if (materialVipTgYetBuySonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialVipTgYetBuySonFragment.editSearchSc = null;
        materialVipTgYetBuySonFragment.rvSc = null;
    }
}
