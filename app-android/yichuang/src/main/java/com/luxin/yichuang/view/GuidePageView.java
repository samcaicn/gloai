package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.view.TitleBar;
import glide.r_.a.r.b;
import glide.r_.a.r.c;
import glide.w_.a.m.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuidePageView extends RelativeLayout {
    public b a;
    public int b;

    @BindView(R.id.iv_img)
    public ImageView ivImg;

    @BindView(R.id.rl_guide1)
    public RelativeLayout rlGuide1;

    @BindView(R.id.rl_guide3)
    public RelativeLayout rlGuide3;

    @BindView(R.id.rl_guide4)
    public GuideGestureHelpView rlGuide4;

    @BindView(R.id.rl_guide5)
    public RelativeLayout rlGuide5;

    @BindView(R.id.title_bar_view)
    public TitleBar titleBar;

    @BindView(R.id.tv_enter)
    public TextView tvEnter;

    @BindView(R.id.tv_set_default_show_1)
    public TextView tvSetDefaultShow1;

    public GuidePageView(Context context) {
        this(context, null);
    }

    public GuidePageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GuidePageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_guide, (ViewGroup) this, true));
        this.titleBar.f(8);
        this.titleBar.b();
        this.titleBar.setIvBg(2131099961);
        this.rlGuide1.setVisibility(8);
        this.rlGuide3.setVisibility(8);
        this.rlGuide4.setVisibility(8);
        this.rlGuide5.setVisibility(8);
    }

    public void a() {
        this.tvEnter.setText("下载体验");
        this.ivImg.setImageResource(R.drawable.img_guide1);
        this.rlGuide1.setVisibility(0);
        this.b = 1;
    }

    public void b() {
        this.tvEnter.setText("使用");
        this.ivImg.setImageResource(R.drawable.img_guide2);
        this.rlGuide1.setVisibility(0);
        this.b = 2;
    }

    public void c() {
        this.rlGuide3.setVisibility(0);
        this.b = 3;
    }

    public void d() {
        this.rlGuide4.setVisibility(0);
        this.b = 4;
    }

    public int getShowGuideIndex() {
        return this.b;
    }

    @OnClick({R.id.rl_guide_root, R.id.tv_enter, R.id.tv_me_know1, R.id.ll_add_new_cjz, R.id.tv_me_know3, R.id.card_view, R.id.tv_me_know5})
    public void onClick(View view) {
        if (view.getId() == 2131363871) {
            a.b("aaat", "R.id.rl_guide_root");
            return;
        }
        b bVar = this.a;
        if (bVar != null) {
            bVar.a(view.getId());
        }
    }

    public void setOnClickBtnCallback(b bVar) {
        this.a = bVar;
    }

    public void setOnLeftOrRightCallback(c cVar) {
        this.rlGuide4.setOnLeftOrRightCallback(cVar);
    }

    public void setTierText(String str) {
        this.tvSetDefaultShow1.setText(str);
    }
}
