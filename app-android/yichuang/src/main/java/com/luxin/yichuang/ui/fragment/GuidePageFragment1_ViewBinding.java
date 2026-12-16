package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuidePageFragment1_ViewBinding implements Unbinder {
    public GuidePageFragment1 a;

    @UiThread
    public GuidePageFragment1_ViewBinding(GuidePageFragment1 guidePageFragment1, View view) {
        this.a = guidePageFragment1;
        guidePageFragment1.ivPage = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_page, "field 'ivPage'", ImageView.class);
    }

    @CallSuper
    public void unbind() {
        GuidePageFragment1 guidePageFragment1 = this.a;
        if (guidePageFragment1 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guidePageFragment1.ivPage = null;
    }
}
