package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.sgl.library.view.LollipopFixedWebView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseHelpFragment_ViewBinding implements Unbinder {
    public UseHelpFragment a;

    @UiThread
    public UseHelpFragment_ViewBinding(UseHelpFragment useHelpFragment, View view) {
        this.a = useHelpFragment;
        useHelpFragment.webView = (LollipopFixedWebView) Utils.findRequiredViewAsType(view, 2131365824, "field 'webView'", LollipopFixedWebView.class);
        useHelpFragment.mProgressBar = (ProgressBar) Utils.findRequiredViewAsType(view, 2131363684, "field 'mProgressBar'", ProgressBar.class);
        useHelpFragment.mLayout = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_video, "field 'mLayout'", FrameLayout.class);
        useHelpFragment.ivSearchTip = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_search_tip, "field 'ivSearchTip'", ImageView.class);
    }

    @CallSuper
    public void unbind() {
        UseHelpFragment useHelpFragment = this.a;
        if (useHelpFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        useHelpFragment.webView = null;
        useHelpFragment.mProgressBar = null;
        useHelpFragment.mLayout = null;
        useHelpFragment.ivSearchTip = null;
    }
}
