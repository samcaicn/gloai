package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NoScrollViewPager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuidePageActivity_ViewBinding implements Unbinder {
    public GuidePageActivity a;

    @UiThread
    public GuidePageActivity_ViewBinding(GuidePageActivity guidePageActivity, View view) {
        this.a = guidePageActivity;
        guidePageActivity.mGuideViewPager = (NoScrollViewPager) Utils.findRequiredViewAsType(view, R.id.guide_viewpager, "field 'mGuideViewPager'", NoScrollViewPager.class);
        guidePageActivity.tvNextPage = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_next_page, "field 'tvNextPage'", TextView.class);
        guidePageActivity.tvLeftMove = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_left_move, "field 'tvLeftMove'", TextView.class);
        guidePageActivity.llDot = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_dot, "field 'llDot'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        GuidePageActivity guidePageActivity = this.a;
        if (guidePageActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guidePageActivity.mGuideViewPager = null;
        guidePageActivity.tvNextPage = null;
        guidePageActivity.tvLeftMove = null;
        guidePageActivity.llDot = null;
    }
}
