package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PreviewSceneActivity_ViewBinding implements Unbinder {
    public PreviewSceneActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PreviewSceneActivity a;

        public a(PreviewSceneActivity_ViewBinding previewSceneActivity_ViewBinding, PreviewSceneActivity previewSceneActivity) {
            this.a = previewSceneActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PreviewSceneActivity a;

        public b(PreviewSceneActivity_ViewBinding previewSceneActivity_ViewBinding, PreviewSceneActivity previewSceneActivity) {
            this.a = previewSceneActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PreviewSceneActivity_ViewBinding(PreviewSceneActivity previewSceneActivity, View view) {
        this.a = previewSceneActivity;
        previewSceneActivity.videoPlayView = (VideoPlayView2) Utils.findRequiredViewAsType(view, R.id.videoPlayView, "field 'videoPlayView'", VideoPlayView2.class);
        previewSceneActivity.flMaterialImg = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_material_img, "field 'flMaterialImg'", FrameLayout.class);
        previewSceneActivity.RlTop = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_top, "field 'RlTop'", RelativeLayout.class);
        previewSceneActivity.ivMaterialDetails = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_material_details, "field 'ivMaterialDetails'", ImageView.class);
        previewSceneActivity.ivMaterialForeground = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_material_foreground, "field 'ivMaterialForeground'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_show_or_hide_foreground, "field 'tvShowOrHideForeground' and method 'onClick'");
        previewSceneActivity.tvShowOrHideForeground = (TextView) Utils.castView(findRequiredView, R.id.tv_show_or_hide_foreground, "field 'tvShowOrHideForeground'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, previewSceneActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.rl_root_view, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, previewSceneActivity));
    }

    @CallSuper
    public void unbind() {
        PreviewSceneActivity previewSceneActivity = this.a;
        if (previewSceneActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        previewSceneActivity.videoPlayView = null;
        previewSceneActivity.flMaterialImg = null;
        previewSceneActivity.RlTop = null;
        previewSceneActivity.ivMaterialDetails = null;
        previewSceneActivity.ivMaterialForeground = null;
        previewSceneActivity.tvShowOrHideForeground = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
