package com.luxin.yichuang.pop;

import android.view.View;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.GuidePageView;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideShowPop extends BasePopupWindow {

    @BindView(R.id.guidePageView)
    public GuidePageView guidePageView;

    public View b() {
        View e = e(R.layout.pop_guide_show);
        ButterKnife.bind(this, e);
        return e;
    }
}
