package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialSearchActivity_ViewBinding implements Unbinder {
    public MaterialSearchActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialSearchActivity a;

        public a(MaterialSearchActivity_ViewBinding materialSearchActivity_ViewBinding, MaterialSearchActivity materialSearchActivity) {
            this.a = materialSearchActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialSearchActivity a;

        public b(MaterialSearchActivity_ViewBinding materialSearchActivity_ViewBinding, MaterialSearchActivity materialSearchActivity) {
            this.a = materialSearchActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialSearchActivity_ViewBinding(MaterialSearchActivity materialSearchActivity, View view) {
        this.a = materialSearchActivity;
        materialSearchActivity.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        materialSearchActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        materialSearchActivity.flAddFragment = (FrameLayout) Utils.findRequiredViewAsType(view, 2131362137, "field 'flAddFragment'", FrameLayout.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialSearchActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_search, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialSearchActivity));
    }

    @CallSuper
    public void unbind() {
        MaterialSearchActivity materialSearchActivity = this.a;
        if (materialSearchActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialSearchActivity.editSearch = null;
        materialSearchActivity.recyclerView = null;
        materialSearchActivity.flAddFragment = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
