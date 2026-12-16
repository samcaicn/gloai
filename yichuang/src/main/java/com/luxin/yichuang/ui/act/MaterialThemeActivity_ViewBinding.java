package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialThemeActivity_ViewBinding implements Unbinder {
    public MaterialThemeActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f118f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialThemeActivity a;

        public a(MaterialThemeActivity_ViewBinding materialThemeActivity_ViewBinding, MaterialThemeActivity materialThemeActivity) {
            this.a = materialThemeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialThemeActivity a;

        public b(MaterialThemeActivity_ViewBinding materialThemeActivity_ViewBinding, MaterialThemeActivity materialThemeActivity) {
            this.a = materialThemeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialThemeActivity a;

        public c(MaterialThemeActivity_ViewBinding materialThemeActivity_ViewBinding, MaterialThemeActivity materialThemeActivity) {
            this.a = materialThemeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialThemeActivity a;

        public d(MaterialThemeActivity_ViewBinding materialThemeActivity_ViewBinding, MaterialThemeActivity materialThemeActivity) {
            this.a = materialThemeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialThemeActivity a;

        public e(MaterialThemeActivity_ViewBinding materialThemeActivity_ViewBinding, MaterialThemeActivity materialThemeActivity) {
            this.a = materialThemeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialThemeActivity_ViewBinding(MaterialThemeActivity materialThemeActivity, View view) {
        this.a = materialThemeActivity;
        materialThemeActivity.viewPager2 = (ViewPager2) Utils.findRequiredViewAsType(view, R.id.view_pager2, "field 'viewPager2'", ViewPager2.class);
        materialThemeActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        materialThemeActivity.rlTop = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_top, "field 'rlTop'", RelativeLayout.class);
        materialThemeActivity.llDownloadMaterial = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_downlaod_material, "field 'llDownloadMaterial'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_download_material, "field 'rlDownloadMaterial' and method 'onClick'");
        materialThemeActivity.rlDownloadMaterial = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_download_material, "field 'rlDownloadMaterial'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialThemeActivity));
        materialThemeActivity.tvDownlaodTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_downlaod_title, "field 'tvDownlaodTitle'", TextView.class);
        materialThemeActivity.tvDownlaodInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_downlaod_info, "field 'tvDownlaodInfo'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_use_func, "field 'tvUseFunc' and method 'onClick'");
        materialThemeActivity.tvUseFunc = (TextView) Utils.castView(findRequiredView2, R.id.tv_use_func, "field 'tvUseFunc'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialThemeActivity));
        materialThemeActivity.viewProgress = Utils.findRequiredView(view, R.id.view_progress, "field 'viewProgress'");
        materialThemeActivity.llBottom = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_bottom, "field 'llBottom'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_show_or_hide_foreground, "field 'tvShowOrHideForeground' and method 'onClick'");
        materialThemeActivity.tvShowOrHideForeground = (TextView) Utils.castView(findRequiredView3, R.id.tv_show_or_hide_foreground, "field 'tvShowOrHideForeground'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, materialThemeActivity));
        materialThemeActivity.ivIsNeedVip = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_is_need_vip, "field 'ivIsNeedVip'", ImageView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_theme_help, "field 'tvThemeHelp' and method 'onClick'");
        materialThemeActivity.tvThemeHelp = (TextView) Utils.castView(findRequiredView4, R.id.tv_theme_help, "field 'tvThemeHelp'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, materialThemeActivity));
        materialThemeActivity.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_supporting_table, "method 'onClick'");
        this.f118f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, materialThemeActivity));
    }

    @CallSuper
    public void unbind() {
        MaterialThemeActivity materialThemeActivity = this.a;
        if (materialThemeActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialThemeActivity.viewPager2 = null;
        materialThemeActivity.recyclerView = null;
        materialThemeActivity.rlTop = null;
        materialThemeActivity.llDownloadMaterial = null;
        materialThemeActivity.rlDownloadMaterial = null;
        materialThemeActivity.tvDownlaodTitle = null;
        materialThemeActivity.tvDownlaodInfo = null;
        materialThemeActivity.tvUseFunc = null;
        materialThemeActivity.viewProgress = null;
        materialThemeActivity.llBottom = null;
        materialThemeActivity.tvShowOrHideForeground = null;
        materialThemeActivity.ivIsNeedVip = null;
        materialThemeActivity.tvThemeHelp = null;
        materialThemeActivity.tvName = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f118f.setOnClickListener(null);
        this.f118f = null;
    }
}
