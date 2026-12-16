package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MainMenuTab extends RelativeLayout {

    @BindView(R.id.iv_tab_icon)
    public ImageView ivTabIcon;

    @BindView(R.id.ll_new)
    public LinearLayout llNew;

    @BindView(R.id.tv_tab_title)
    public TextView tvTabTitle;

    public MainMenuTab(Context context) {
        this(context, null);
    }

    public MainMenuTab(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MainMenuTab(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_main_tab_layout, this));
    }

    public String getTabTitle() {
        return this.tvTabTitle.getText().toString();
    }

    public void setIcon(int i) {
        this.ivTabIcon.setBackgroundResource(i);
    }

    public void setTitle(String str) {
        this.tvTabTitle.setText(str);
    }
}
