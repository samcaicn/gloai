package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpUpTipPop_ViewBinding implements Unbinder {
    public YpUpTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YpUpTipPop a;

        public a(YpUpTipPop_ViewBinding ypUpTipPop_ViewBinding, YpUpTipPop ypUpTipPop) {
            this.a = ypUpTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YpUpTipPop a;

        public b(YpUpTipPop_ViewBinding ypUpTipPop_ViewBinding, YpUpTipPop ypUpTipPop) {
            this.a = ypUpTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YpUpTipPop_ViewBinding(YpUpTipPop ypUpTipPop, View view) {
        this.a = ypUpTipPop;
        ypUpTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        ypUpTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        ypUpTipPop.ivImg1 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img1, "field 'ivImg1'", NiceImageView.class);
        ypUpTipPop.ivImg2 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img2, "field 'ivImg2'", NiceImageView.class);
        ypUpTipPop.ivImg3 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img3, "field 'ivImg3'", NiceImageView.class);
        ypUpTipPop.ivImg4 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_img4, "field 'ivImg4'", NiceImageView.class);
        ypUpTipPop.tvThemeName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_theme_name, "field 'tvThemeName'", TextView.class);
        ypUpTipPop.tvBgCountsDesc = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_counts_desc, "field 'tvBgCountsDesc'", TextView.class);
        ypUpTipPop.tvSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_size, "field 'tvSize'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        ypUpTipPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ypUpTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "field 'tvCancel' and method 'onClick'");
        ypUpTipPop.tvCancel = (TextView) Utils.castView(findRequiredView2, 2131364579, "field 'tvCancel'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ypUpTipPop));
    }

    @CallSuper
    public void unbind() {
        YpUpTipPop ypUpTipPop = this.a;
        if (ypUpTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ypUpTipPop.tvTipTitle = null;
        ypUpTipPop.tvTipContent = null;
        ypUpTipPop.ivImg1 = null;
        ypUpTipPop.ivImg2 = null;
        ypUpTipPop.ivImg3 = null;
        ypUpTipPop.ivImg4 = null;
        ypUpTipPop.tvThemeName = null;
        ypUpTipPop.tvBgCountsDesc = null;
        ypUpTipPop.tvSize = null;
        ypUpTipPop.tvAffirm = null;
        ypUpTipPop.tvCancel = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
