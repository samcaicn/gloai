package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpUpProgressPop_ViewBinding implements Unbinder {
    public YpUpProgressPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YpUpProgressPop a;

        public a(YpUpProgressPop_ViewBinding ypUpProgressPop_ViewBinding, YpUpProgressPop ypUpProgressPop) {
            this.a = ypUpProgressPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YpUpProgressPop_ViewBinding(YpUpProgressPop ypUpProgressPop, View view) {
        this.a = ypUpProgressPop;
        ypUpProgressPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        ypUpProgressPop.ivImg1 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img1, "field 'ivImg1'", NiceImageView.class);
        ypUpProgressPop.ivImg2 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img2, "field 'ivImg2'", NiceImageView.class);
        ypUpProgressPop.ivImg3 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img3, "field 'ivImg3'", NiceImageView.class);
        ypUpProgressPop.ivImg4 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img4, "field 'ivImg4'", NiceImageView.class);
        ypUpProgressPop.tvThemeName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_theme_name, "field 'tvThemeName'", TextView.class);
        ypUpProgressPop.tvBgCountsDesc = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_counts_desc, "field 'tvBgCountsDesc'", TextView.class);
        ypUpProgressPop.tvSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_size, "field 'tvSize'", TextView.class);
        ypUpProgressPop.tvUpProgressNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_up_progress_num, "field 'tvUpProgressNum'", TextView.class);
        ypUpProgressPop.tvUpYetNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_up_yet_num, "field 'tvUpYetNum'", TextView.class);
        ypUpProgressPop.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, 2131363684, "field 'progressBar'", ProgressBar.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ypUpProgressPop));
    }

    @CallSuper
    public void unbind() {
        YpUpProgressPop ypUpProgressPop = this.a;
        if (ypUpProgressPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ypUpProgressPop.tvTipTitle = null;
        ypUpProgressPop.ivImg1 = null;
        ypUpProgressPop.ivImg2 = null;
        ypUpProgressPop.ivImg3 = null;
        ypUpProgressPop.ivImg4 = null;
        ypUpProgressPop.tvThemeName = null;
        ypUpProgressPop.tvBgCountsDesc = null;
        ypUpProgressPop.tvSize = null;
        ypUpProgressPop.tvUpProgressNum = null;
        ypUpProgressPop.tvUpYetNum = null;
        ypUpProgressPop.progressBar = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
