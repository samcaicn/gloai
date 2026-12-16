package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgMaterialSearchActivity_ViewBinding implements Unbinder {
    public AddBgMaterialSearchActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgMaterialSearchActivity a;

        public a(AddBgMaterialSearchActivity_ViewBinding addBgMaterialSearchActivity_ViewBinding, AddBgMaterialSearchActivity addBgMaterialSearchActivity) {
            this.a = addBgMaterialSearchActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ AddBgMaterialSearchActivity a;

        public b(AddBgMaterialSearchActivity_ViewBinding addBgMaterialSearchActivity_ViewBinding, AddBgMaterialSearchActivity addBgMaterialSearchActivity) {
            this.a = addBgMaterialSearchActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public AddBgMaterialSearchActivity_ViewBinding(AddBgMaterialSearchActivity addBgMaterialSearchActivity, View view) {
        this.a = addBgMaterialSearchActivity;
        addBgMaterialSearchActivity.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        addBgMaterialSearchActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, addBgMaterialSearchActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_search, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, addBgMaterialSearchActivity));
    }

    @CallSuper
    public void unbind() {
        AddBgMaterialSearchActivity addBgMaterialSearchActivity = this.a;
        if (addBgMaterialSearchActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addBgMaterialSearchActivity.editSearch = null;
        addBgMaterialSearchActivity.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
