package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeVideoShareInfoPop_ViewBinding implements Unbinder {
    public HomeVideoShareInfoPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ HomeVideoShareInfoPop a;

        public a(HomeVideoShareInfoPop_ViewBinding homeVideoShareInfoPop_ViewBinding, HomeVideoShareInfoPop homeVideoShareInfoPop) {
            this.a = homeVideoShareInfoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ HomeVideoShareInfoPop a;

        public b(HomeVideoShareInfoPop_ViewBinding homeVideoShareInfoPop_ViewBinding, HomeVideoShareInfoPop homeVideoShareInfoPop) {
            this.a = homeVideoShareInfoPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public HomeVideoShareInfoPop_ViewBinding(HomeVideoShareInfoPop homeVideoShareInfoPop, View view) {
        this.a = homeVideoShareInfoPop;
        homeVideoShareInfoPop.ivBg = (ImageView) Utils.findRequiredViewAsType(view, 2131362373, "field 'ivBg'", ImageView.class);
        homeVideoShareInfoPop.ivAnim = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_anim, "field 'ivAnim'", ImageView.class);
        homeVideoShareInfoPop.flSkipVideo = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_skip_video, "field 'flSkipVideo'", FrameLayout.class);
        homeVideoShareInfoPop.tvVideoTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_video_title, "field 'tvVideoTitle'", TextView.class);
        homeVideoShareInfoPop.ivVideoCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_video_cover, "field 'ivVideoCover'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_skip_video, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, homeVideoShareInfoPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362658, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, homeVideoShareInfoPop));
    }

    @CallSuper
    public void unbind() {
        HomeVideoShareInfoPop homeVideoShareInfoPop = this.a;
        if (homeVideoShareInfoPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        homeVideoShareInfoPop.ivBg = null;
        homeVideoShareInfoPop.ivAnim = null;
        homeVideoShareInfoPop.flSkipVideo = null;
        homeVideoShareInfoPop.tvVideoTitle = null;
        homeVideoShareInfoPop.ivVideoCover = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
