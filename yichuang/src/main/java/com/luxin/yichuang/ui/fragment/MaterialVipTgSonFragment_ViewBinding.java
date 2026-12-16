package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgSonFragment_ViewBinding implements Unbinder {
    public MaterialVipTgSonFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialVipTgSonFragment a;

        public a(MaterialVipTgSonFragment_ViewBinding materialVipTgSonFragment_ViewBinding, MaterialVipTgSonFragment materialVipTgSonFragment) {
            this.a = materialVipTgSonFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialVipTgSonFragment_ViewBinding(MaterialVipTgSonFragment materialVipTgSonFragment, View view) {
        this.a = materialVipTgSonFragment;
        materialVipTgSonFragment.editSearchSc = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_sc, "field 'editSearchSc'", EditText.class);
        materialVipTgSonFragment.rvSc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_sc, "field 'rvSc'", RecyclerView.class);
        materialVipTgSonFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_search, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialVipTgSonFragment));
    }

    @CallSuper
    public void unbind() {
        MaterialVipTgSonFragment materialVipTgSonFragment = this.a;
        if (materialVipTgSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialVipTgSonFragment.editSearchSc = null;
        materialVipTgSonFragment.rvSc = null;
        materialVipTgSonFragment.smartRefreshLayout = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
