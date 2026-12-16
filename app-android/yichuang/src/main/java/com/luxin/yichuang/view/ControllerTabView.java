package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerTabView extends LinearLayout {

    @BindView(2131362537)
    public ImageView ivIcon;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;

    @BindView(2131365531)
    public TextView tvTitle;

    public ControllerTabView(Context context) {
        this(context, null);
    }

    public void setIsSelAndIcon(boolean z, int i) {
        if (z) {
            this.tvTitle.setTextColor(getResources().getColor(2131099969));
            this.llRootView.setBackgroundResource(R.drawable.shape_controller_tab_sel_1);
        } else {
            this.tvTitle.setTextColor(getResources().getColor(R.color.font_BAB9BD));
            this.llRootView.setBackgroundResource(R.drawable.shape_controller_tab_sel_0);
        }
        this.ivIcon.setImageResource(i);
    }

    public void setTitle(String str) {
        this.tvTitle.setText(str);
    }

    public ControllerTabView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerTabView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_tab, (ViewGroup) this, true));
    }
}
