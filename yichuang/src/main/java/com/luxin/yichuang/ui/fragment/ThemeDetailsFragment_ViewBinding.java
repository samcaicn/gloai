package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView2;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeDetailsFragment_ViewBinding implements Unbinder {
    public ThemeDetailsFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ThemeDetailsFragment a;

        public a(ThemeDetailsFragment_ViewBinding themeDetailsFragment_ViewBinding, ThemeDetailsFragment themeDetailsFragment) {
            this.a = themeDetailsFragment;
        }

        public void doClick(View view) {
            this.a.onClick();
        }
    }

    @UiThread
    public ThemeDetailsFragment_ViewBinding(ThemeDetailsFragment themeDetailsFragment, View view) {
        this.a = themeDetailsFragment;
        themeDetailsFragment.videoPlayView = (VideoPlayView2) Utils.findRequiredViewAsType(view, R.id.videoPlayView, "field 'videoPlayView'", VideoPlayView2.class);
        themeDetailsFragment.ivMaterialDetails = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_material_details, "field 'ivMaterialDetails'", ImageView.class);
        themeDetailsFragment.ivMaterialForeground = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_material_foreground, "field 'ivMaterialForeground'", ImageView.class);
        themeDetailsFragment.myImgVideoBannerView = (MyImgVideoBannerView) Utils.findRequiredViewAsType(view, R.id.myImgVideoBannerView, "field 'myImgVideoBannerView'", MyImgVideoBannerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_root_view, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, themeDetailsFragment));
    }

    @CallSuper
    public void unbind() {
        ThemeDetailsFragment themeDetailsFragment = this.a;
        if (themeDetailsFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        themeDetailsFragment.videoPlayView = null;
        themeDetailsFragment.ivMaterialDetails = null;
        themeDetailsFragment.ivMaterialForeground = null;
        themeDetailsFragment.myImgVideoBannerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
