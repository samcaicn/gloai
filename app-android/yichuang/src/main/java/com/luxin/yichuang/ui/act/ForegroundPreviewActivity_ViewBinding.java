package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ForegroundPreviewActivity_ViewBinding implements Unbinder {
    public ForegroundPreviewActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ForegroundPreviewActivity a;

        public a(ForegroundPreviewActivity_ViewBinding foregroundPreviewActivity_ViewBinding, ForegroundPreviewActivity foregroundPreviewActivity) {
            this.a = foregroundPreviewActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ForegroundPreviewActivity a;

        public b(ForegroundPreviewActivity_ViewBinding foregroundPreviewActivity_ViewBinding, ForegroundPreviewActivity foregroundPreviewActivity) {
            this.a = foregroundPreviewActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ForegroundPreviewActivity_ViewBinding(ForegroundPreviewActivity foregroundPreviewActivity, View view) {
        this.a = foregroundPreviewActivity;
        foregroundPreviewActivity.videoPlayView = (VideoPlayView2) Utils.findRequiredViewAsType(view, R.id.videoPlayView, "field 'videoPlayView'", VideoPlayView2.class);
        foregroundPreviewActivity.flBottom = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_bottom, "field 'flBottom'", FrameLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_root_view, "field 'rlRootView' and method 'onClick'");
        foregroundPreviewActivity.rlRootView = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_root_view, "field 'rlRootView'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, foregroundPreviewActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_use, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, foregroundPreviewActivity));
    }

    @CallSuper
    public void unbind() {
        ForegroundPreviewActivity foregroundPreviewActivity = this.a;
        if (foregroundPreviewActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        foregroundPreviewActivity.videoPlayView = null;
        foregroundPreviewActivity.flBottom = null;
        foregroundPreviewActivity.rlRootView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
