package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DownloadThemeScenePop_ViewBinding implements Unbinder {
    public DownloadThemeScenePop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ DownloadThemeScenePop a;

        public a(DownloadThemeScenePop_ViewBinding downloadThemeScenePop_ViewBinding, DownloadThemeScenePop downloadThemeScenePop) {
            this.a = downloadThemeScenePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ DownloadThemeScenePop a;

        public b(DownloadThemeScenePop_ViewBinding downloadThemeScenePop_ViewBinding, DownloadThemeScenePop downloadThemeScenePop) {
            this.a = downloadThemeScenePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public DownloadThemeScenePop_ViewBinding(DownloadThemeScenePop downloadThemeScenePop, View view) {
        this.a = downloadThemeScenePop;
        downloadThemeScenePop.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        downloadThemeScenePop.tvSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_size, "field 'tvSize'", TextView.class);
        downloadThemeScenePop.tvTime = (TextView) Utils.findRequiredViewAsType(view, 2131365518, "field 'tvTime'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_left, "field 'tvLeft' and method 'onClick'");
        downloadThemeScenePop.tvLeft = (TextView) Utils.castView(findRequiredView, R.id.tv_left, "field 'tvLeft'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, downloadThemeScenePop));
        downloadThemeScenePop.viewProgress = Utils.findRequiredView(view, R.id.view_progress, "field 'viewProgress'");
        downloadThemeScenePop.tvDownloadTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_download_title, "field 'tvDownloadTitle'", TextView.class);
        downloadThemeScenePop.ivIsNeedVip = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_is_need_vip, "field 'ivIsNeedVip'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.rl_download_material, "field 'rlDownloadMaterial' and method 'onClick'");
        downloadThemeScenePop.rlDownloadMaterial = (RelativeLayout) Utils.castView(findRequiredView2, R.id.rl_download_material, "field 'rlDownloadMaterial'", RelativeLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, downloadThemeScenePop));
        downloadThemeScenePop.tvRemark = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_remark, "field 'tvRemark'", TextView.class);
        downloadThemeScenePop.tvThemeSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_theme_size, "field 'tvThemeSize'", TextView.class);
        downloadThemeScenePop.flCjzInfo = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_cjz_info, "field 'flCjzInfo'", FrameLayout.class);
        downloadThemeScenePop.llDownloadIng = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_download_ing, "field 'llDownloadIng'", LinearLayout.class);
        downloadThemeScenePop.tvSd = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sd, "field 'tvSd'", TextView.class);
        downloadThemeScenePop.tvJd = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jd, "field 'tvJd'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        DownloadThemeScenePop downloadThemeScenePop = this.a;
        if (downloadThemeScenePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        downloadThemeScenePop.tvName = null;
        downloadThemeScenePop.tvSize = null;
        downloadThemeScenePop.tvTime = null;
        downloadThemeScenePop.tvLeft = null;
        downloadThemeScenePop.viewProgress = null;
        downloadThemeScenePop.tvDownloadTitle = null;
        downloadThemeScenePop.ivIsNeedVip = null;
        downloadThemeScenePop.rlDownloadMaterial = null;
        downloadThemeScenePop.tvRemark = null;
        downloadThemeScenePop.tvThemeSize = null;
        downloadThemeScenePop.flCjzInfo = null;
        downloadThemeScenePop.llDownloadIng = null;
        downloadThemeScenePop.tvSd = null;
        downloadThemeScenePop.tvJd = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
