package com.six.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.six.common.R;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoDataView extends FrameLayout {
    public ImageView a;
    public TextView b;
    public LinearLayout c;

    public NoDataView(Context context) {
        this(context, null);
    }

    public NoDataView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NoDataView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_no_data, this);
        this.a = (ImageView) inflate.findViewById(R.id.iv_no_data_img);
        this.b = (TextView) inflate.findViewById(R.id.tv_hint);
        this.c = (LinearLayout) inflate.findViewById(R.id.ll_content);
    }

    public void setHint(String str) {
        this.b.setText(str);
    }

    public void setHintColor(int i) {
        this.b.setTextColor(c.p(i));
    }

    public void setIvNoDataImg(int i) {
        this.a.setImageResource(i);
    }

    public void setIvNoDataImg(int i, int i2) {
        this.a.getLayoutParams().width = c.i(i2);
        this.a.setImageResource(i);
    }

    public void setMarginTop(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).topMargin = i;
    }
}
