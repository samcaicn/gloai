package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.FansCarInfoBean;
import com.six.common.view.NiceImageView;
import f.g.a.b;
import f.w.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FansCarAvatars extends LinearLayout {
    public Context a;

    public FansCarAvatars(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.widget.ImageView, android.view.View, com.six.common.view.NiceImageView] */
    public void setUserList(List<FansCarInfoBean.User> list) {
        if (list == null) {
            return;
        }
        removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            if (i < 6) {
                ?? niceImageView = new NiceImageView(this.a);
                niceImageView.j(true);
                b.u(this.a).t(list.get(i).getAvatar()).A0((ImageView) niceImageView);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(c.i(26.0f), c.i(26.0f));
                if (i != 0) {
                    layoutParams.leftMargin = -c.i(8.0f);
                }
                addView((View) niceImageView, layoutParams);
            }
            if (i > 5 && i < 7) {
                ImageView imageView = new ImageView(getContext());
                imageView.setBackgroundResource(R.drawable.icon_fans_car_omit);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.leftMargin = c.i(4.0f);
                layoutParams2.gravity = 16;
                addView(imageView, layoutParams2);
            }
        }
    }

    public FansCarAvatars(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FansCarAvatars(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = context;
    }
}
