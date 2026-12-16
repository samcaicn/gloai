package com.sgl.library.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sgl.library.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PayLibTitleBar extends LinearLayout implements View.OnClickListener {
    public ImageView a;
    public ImageView b;
    public TextView c;
    public a d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();
    }

    public PayLibTitleBar(Context context) {
        this(context, null);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if ((view.getId() == R.id.iv_back || view.getId() == R.id.tv_title) && (aVar = this.d) != null) {
            aVar.a();
        }
    }

    public void setIvBg(int i) {
        this.a.setImageResource(i);
        int i2 = R.color.white;
        if (i != i2) {
            this.b.setColorFilter(getResources().getColor(i2));
            this.c.setTextColor(getResources().getColor(i2));
        }
    }

    public void setOnBackListener(a aVar) {
        this.d = aVar;
    }

    public void setTitle(String str) {
        this.c.setText(str);
    }

    public PayLibTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setTitle(String str, int i) {
        this.c.setText(str);
        this.c.setTextColor(i);
    }

    public PayLibTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int dimensionPixelSize;
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_pay_lab_title_bar, this);
        this.c = (TextView) inflate.findViewById(R.id.tv_title);
        inflate.findViewById(R.id.view_line);
        this.b = (ImageView) inflate.findViewById(R.id.iv_back);
        this.a = (ImageView) inflate.findViewById(R.id.iv_bg);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        if (Build.VERSION.SDK_INT >= 19) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.title_bar_content_h) + getStatusBarHeight();
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.title_bar_content_h);
        }
        inflate.findViewById(R.id.rl_title_bar_root).getLayoutParams().height = dimensionPixelSize;
    }
}
