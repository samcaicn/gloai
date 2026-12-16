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
public class MaterialVipTgUserFragment_ViewBinding implements Unbinder {
    public MaterialVipTgUserFragment a;

    @UiThread
    public MaterialVipTgUserFragment_ViewBinding(MaterialVipTgUserFragment materialVipTgUserFragment, View view) {
        this.a = materialVipTgUserFragment;
        materialVipTgUserFragment.editSearchSc = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_sc, "field 'editSearchSc'", EditText.class);
        materialVipTgUserFragment.rvSc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_sc, "field 'rvSc'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        MaterialVipTgUserFragment materialVipTgUserFragment = this.a;
        if (materialVipTgUserFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialVipTgUserFragment.editSearchSc = null;
        materialVipTgUserFragment.rvSc = null;
    }
}
