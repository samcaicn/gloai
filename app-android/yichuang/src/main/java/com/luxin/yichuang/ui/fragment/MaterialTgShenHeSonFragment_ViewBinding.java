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
public class MaterialTgShenHeSonFragment_ViewBinding implements Unbinder {
    public MaterialTgShenHeSonFragment a;

    @UiThread
    public MaterialTgShenHeSonFragment_ViewBinding(MaterialTgShenHeSonFragment materialTgShenHeSonFragment, View view) {
        this.a = materialTgShenHeSonFragment;
        materialTgShenHeSonFragment.editSearchSc = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_sc, "field 'editSearchSc'", EditText.class);
        materialTgShenHeSonFragment.rvSc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_sc, "field 'rvSc'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        MaterialTgShenHeSonFragment materialTgShenHeSonFragment = this.a;
        if (materialTgShenHeSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialTgShenHeSonFragment.editSearchSc = null;
        materialTgShenHeSonFragment.rvSc = null;
    }
}
