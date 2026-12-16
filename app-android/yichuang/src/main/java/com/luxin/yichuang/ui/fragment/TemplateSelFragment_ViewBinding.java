package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateSelFragment_ViewBinding implements Unbinder {
    public TemplateSelFragment a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateSelFragment a;

        public a(TemplateSelFragment_ViewBinding templateSelFragment_ViewBinding, TemplateSelFragment templateSelFragment) {
            this.a = templateSelFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TemplateSelFragment a;

        public b(TemplateSelFragment_ViewBinding templateSelFragment_ViewBinding, TemplateSelFragment templateSelFragment) {
            this.a = templateSelFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TemplateSelFragment_ViewBinding(TemplateSelFragment templateSelFragment, View view) {
        this.a = templateSelFragment;
        templateSelFragment.llSearch = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_search_me_zt, "field 'llSearch'", LinearLayout.class);
        templateSelFragment.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_me_zt, "field 'editSearch'", EditText.class);
        templateSelFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_add_new_cjz, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, templateSelFragment));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_dr_cjz, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, templateSelFragment));
    }

    @CallSuper
    public void unbind() {
        TemplateSelFragment templateSelFragment = this.a;
        if (templateSelFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        templateSelFragment.llSearch = null;
        templateSelFragment.editSearch = null;
        templateSelFragment.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
