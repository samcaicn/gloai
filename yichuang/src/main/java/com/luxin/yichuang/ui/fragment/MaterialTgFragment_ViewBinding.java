package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialTgFragment_ViewBinding implements Unbinder {
    public MaterialTgFragment a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTgFragment a;

        public a(MaterialTgFragment_ViewBinding materialTgFragment_ViewBinding, MaterialTgFragment materialTgFragment) {
            this.a = materialTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTgFragment a;

        public b(MaterialTgFragment_ViewBinding materialTgFragment_ViewBinding, MaterialTgFragment materialTgFragment) {
            this.a = materialTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTgFragment a;

        public c(MaterialTgFragment_ViewBinding materialTgFragment_ViewBinding, MaterialTgFragment materialTgFragment) {
            this.a = materialTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTgFragment a;

        public d(MaterialTgFragment_ViewBinding materialTgFragment_ViewBinding, MaterialTgFragment materialTgFragment) {
            this.a = materialTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialTgFragment_ViewBinding(MaterialTgFragment materialTgFragment, View view) {
        this.a = materialTgFragment;
        materialTgFragment.topBanner = (MyImgVideoBannerView) Utils.findRequiredViewAsType(view, R.id.top_banner, "field 'topBanner'", MyImgVideoBannerView.class);
        materialTgFragment.tvJpTgCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jp_tg_cunt, "field 'tvJpTgCunt'", TextView.class);
        materialTgFragment.tvCurResidueCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cur_residue_cunt, "field 'tvCurResidueCunt'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_publish_gj, "field 'llPublishGj' and method 'onClick'");
        materialTgFragment.llPublishGj = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_publish_gj, "field 'llPublishGj'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialTgFragment));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_publish_cj, "field 'llPublishCj' and method 'onClick'");
        materialTgFragment.llPublishCj = (LinearLayout) Utils.castView(findRequiredView2, R.id.ll_publish_cj, "field 'llPublishCj'", LinearLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialTgFragment));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_publish_cjz, "field 'llPublishCjz' and method 'onClick'");
        materialTgFragment.llPublishCjz = (LinearLayout) Utils.castView(findRequiredView3, R.id.ll_publish_cjz, "field 'llPublishCjz'", LinearLayout.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, materialTgFragment));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_more_look, "field 'tvMoreLook' and method 'onClick'");
        materialTgFragment.tvMoreLook = (TextView) Utils.castView(findRequiredView4, R.id.tv_more_look, "field 'tvMoreLook'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, materialTgFragment));
        materialTgFragment.rvTgInfo = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tg_info, "field 'rvTgInfo'", RecyclerView.class);
        materialTgFragment.llNoTg = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_no_tg, "field 'llNoTg'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        MaterialTgFragment materialTgFragment = this.a;
        if (materialTgFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialTgFragment.topBanner = null;
        materialTgFragment.tvJpTgCunt = null;
        materialTgFragment.tvCurResidueCunt = null;
        materialTgFragment.llPublishGj = null;
        materialTgFragment.llPublishCj = null;
        materialTgFragment.llPublishCjz = null;
        materialTgFragment.tvMoreLook = null;
        materialTgFragment.rvTgInfo = null;
        materialTgFragment.llNoTg = null;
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
