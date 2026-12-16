package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialDetailsActivity_ViewBinding implements Unbinder {
    public MaterialDetailsActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f116f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialDetailsActivity a;

        public a(MaterialDetailsActivity_ViewBinding materialDetailsActivity_ViewBinding, MaterialDetailsActivity materialDetailsActivity) {
            this.a = materialDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialDetailsActivity a;

        public b(MaterialDetailsActivity_ViewBinding materialDetailsActivity_ViewBinding, MaterialDetailsActivity materialDetailsActivity) {
            this.a = materialDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialDetailsActivity a;

        public c(MaterialDetailsActivity_ViewBinding materialDetailsActivity_ViewBinding, MaterialDetailsActivity materialDetailsActivity) {
            this.a = materialDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialDetailsActivity a;

        public d(MaterialDetailsActivity_ViewBinding materialDetailsActivity_ViewBinding, MaterialDetailsActivity materialDetailsActivity) {
            this.a = materialDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialDetailsActivity a;

        public e(MaterialDetailsActivity_ViewBinding materialDetailsActivity_ViewBinding, MaterialDetailsActivity materialDetailsActivity) {
            this.a = materialDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialDetailsActivity_ViewBinding(MaterialDetailsActivity materialDetailsActivity, View view) {
        this.a = materialDetailsActivity;
        materialDetailsActivity.RlTop = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_top, "field 'RlTop'", RelativeLayout.class);
        materialDetailsActivity.flBottom = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.fl_bottom, "field 'flBottom'", LinearLayout.class);
        materialDetailsActivity.videoPlayView = (VideoPlayView2) Utils.findRequiredViewAsType(view, R.id.videoPlayView, "field 'videoPlayView'", VideoPlayView2.class);
        materialDetailsActivity.flMaterialImg = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_material_img, "field 'flMaterialImg'", FrameLayout.class);
        materialDetailsActivity.ivMaterialDetails = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_material_details, "field 'ivMaterialDetails'", ImageView.class);
        materialDetailsActivity.ivMaterialForeground = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_material_foreground, "field 'ivMaterialForeground'", ImageView.class);
        materialDetailsActivity.llDownloadMaterial = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_download_material, "field 'llDownloadMaterial'", LinearLayout.class);
        materialDetailsActivity.tvDownloadTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_download_title, "field 'tvDownloadTitle'", TextView.class);
        materialDetailsActivity.tvDownloadInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_download_info, "field 'tvDownloadInfo'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_left, "field 'tvLeft' and method 'onClick'");
        materialDetailsActivity.tvLeft = (TextView) Utils.castView(findRequiredView, R.id.tv_left, "field 'tvLeft'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialDetailsActivity));
        materialDetailsActivity.viewProgress = Utils.findRequiredView(view, R.id.view_progress, "field 'viewProgress'");
        materialDetailsActivity.cardView = (CardView) Utils.findRequiredViewAsType(view, R.id.cardView, "field 'cardView'", CardView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.rl_download_material, "field 'rlDownloadMaterial' and method 'onClick'");
        materialDetailsActivity.rlDownloadMaterial = (RelativeLayout) Utils.castView(findRequiredView2, R.id.rl_download_material, "field 'rlDownloadMaterial'", RelativeLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialDetailsActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_show_or_hide_foreground, "field 'tvShowOrHideForeground' and method 'onClick'");
        materialDetailsActivity.tvShowOrHideForeground = (TextView) Utils.castView(findRequiredView3, R.id.tv_show_or_hide_foreground, "field 'tvShowOrHideForeground'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, materialDetailsActivity));
        materialDetailsActivity.ivIsNeedVip = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_is_need_vip, "field 'ivIsNeedVip'", ImageView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_theme_help, "field 'tvThemeHelp' and method 'onClick'");
        materialDetailsActivity.tvThemeHelp = (TextView) Utils.castView(findRequiredView4, R.id.tv_theme_help, "field 'tvThemeHelp'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, materialDetailsActivity));
        materialDetailsActivity.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.rl_root_view, "method 'onClick'");
        this.f116f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, materialDetailsActivity));
    }

    @CallSuper
    public void unbind() {
        MaterialDetailsActivity materialDetailsActivity = this.a;
        if (materialDetailsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialDetailsActivity.RlTop = null;
        materialDetailsActivity.flBottom = null;
        materialDetailsActivity.videoPlayView = null;
        materialDetailsActivity.flMaterialImg = null;
        materialDetailsActivity.ivMaterialDetails = null;
        materialDetailsActivity.ivMaterialForeground = null;
        materialDetailsActivity.llDownloadMaterial = null;
        materialDetailsActivity.tvDownloadTitle = null;
        materialDetailsActivity.tvDownloadInfo = null;
        materialDetailsActivity.tvLeft = null;
        materialDetailsActivity.viewProgress = null;
        materialDetailsActivity.cardView = null;
        materialDetailsActivity.rlDownloadMaterial = null;
        materialDetailsActivity.tvShowOrHideForeground = null;
        materialDetailsActivity.ivIsNeedVip = null;
        materialDetailsActivity.tvThemeHelp = null;
        materialDetailsActivity.tvName = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f116f.setOnClickListener(null);
        this.f116f = null;
    }
}
