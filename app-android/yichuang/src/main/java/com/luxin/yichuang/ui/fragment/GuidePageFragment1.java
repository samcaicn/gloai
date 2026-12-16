package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.six.common.base.BaseFragment;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuidePageFragment1 extends BaseFragment {
    public int g;

    @BindView(R.id.iv_page)
    public ImageView ivPage;

    public static GuidePageFragment1 o(int i) {
        GuidePageFragment1 guidePageFragment1 = new GuidePageFragment1();
        Bundle bundle = new Bundle();
        bundle.putInt("page", i);
        guidePageFragment1.k(bundle);
        return guidePageFragment1;
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_guide_page_1;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        int i = this.g;
        if (i == 3) {
            this.ivPage.setImageResource(R.drawable.img_welcome_page3);
        } else if (i == 2) {
            this.ivPage.setImageResource(R.drawable.img_welcome_page2);
        } else if (i == 1) {
            this.ivPage.setImageResource(R.drawable.img_welcome_page1);
        }
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("page");
    }
}
