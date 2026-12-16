package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromotionalMaterialsActivity_ViewBinding implements Unbinder {
    public PromotionalMaterialsActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PromotionalMaterialsActivity a;

        public a(PromotionalMaterialsActivity_ViewBinding promotionalMaterialsActivity_ViewBinding, PromotionalMaterialsActivity promotionalMaterialsActivity) {
            this.a = promotionalMaterialsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PromotionalMaterialsActivity a;

        public b(PromotionalMaterialsActivity_ViewBinding promotionalMaterialsActivity_ViewBinding, PromotionalMaterialsActivity promotionalMaterialsActivity) {
            this.a = promotionalMaterialsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PromotionalMaterialsActivity a;

        public c(PromotionalMaterialsActivity_ViewBinding promotionalMaterialsActivity_ViewBinding, PromotionalMaterialsActivity promotionalMaterialsActivity) {
            this.a = promotionalMaterialsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ PromotionalMaterialsActivity a;

        public d(PromotionalMaterialsActivity_ViewBinding promotionalMaterialsActivity_ViewBinding, PromotionalMaterialsActivity promotionalMaterialsActivity) {
            this.a = promotionalMaterialsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PromotionalMaterialsActivity_ViewBinding(PromotionalMaterialsActivity promotionalMaterialsActivity, View view) {
        this.a = promotionalMaterialsActivity;
        promotionalMaterialsActivity.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        promotionalMaterialsActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        promotionalMaterialsActivity.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
        promotionalMaterialsActivity.tvRhTg = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_rh_tg, "field 'tvRhTg'", TextView.class);
        promotionalMaterialsActivity.tvSqTg = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sq_tg, "field 'tvSqTg'", TextView.class);
        promotionalMaterialsActivity.tvTgSy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sy, "field 'tvTgSy'", TextView.class);
        promotionalMaterialsActivity.tvRhTx = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_rh_tx, "field 'tvRhTx'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_rh_tg, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, promotionalMaterialsActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_sq_tg, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, promotionalMaterialsActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_tg_sy, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, promotionalMaterialsActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.ll_rh_tx, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, promotionalMaterialsActivity));
    }

    @CallSuper
    public void unbind() {
        PromotionalMaterialsActivity promotionalMaterialsActivity = this.a;
        if (promotionalMaterialsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        promotionalMaterialsActivity.ivLoading = null;
        promotionalMaterialsActivity.recyclerView = null;
        promotionalMaterialsActivity.smartRefreshLayout = null;
        promotionalMaterialsActivity.tvRhTg = null;
        promotionalMaterialsActivity.tvSqTg = null;
        promotionalMaterialsActivity.tvTgSy = null;
        promotionalMaterialsActivity.tvRhTx = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}
