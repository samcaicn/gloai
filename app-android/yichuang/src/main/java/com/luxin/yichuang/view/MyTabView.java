package com.luxin.yichuang.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyTabView extends LinearLayout {
    public boolean a;
    public int b;

    @BindView(R.id.iv_tab_line)
    public ImageView ivTabLine;

    @BindView(R.id.iv_tab_line2)
    public ImageView ivTabLine2;

    @BindView(R.id.tv_tab_name)
    public TextView tvTabName;

    public MyTabView(Context context) {
        this(context, null);
    }

    public MyTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_my_tab, (ViewGroup) this, true));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MyTabView);
        this.tvTabName.setText(obtainStyledAttributes.getString(2));
        this.ivTabLine.setVisibility(8);
        this.b = obtainStyledAttributes.getInt(1, 0);
        obtainStyledAttributes.recycle();
        int i2 = this.b;
        if (i2 == 0) {
            a();
            return;
        }
        if (i2 == 1) {
            b();
            return;
        }
        if (i2 == 2) {
            ((LinearLayout.LayoutParams) this.ivTabLine2.getLayoutParams()).topMargin = c.i(2.0f);
            c();
        } else if (i2 == 3) {
            ((LinearLayout.LayoutParams) this.ivTabLine2.getLayoutParams()).topMargin = c.i(4.0f);
            d();
        } else if (i2 == 4) {
            ((LinearLayout.LayoutParams) this.ivTabLine2.getLayoutParams()).topMargin = c.i(2.0f);
            e();
        }
    }

    public final void a() {
        this.ivTabLine.setVisibility(0);
        this.ivTabLine2.setVisibility(8);
        if (this.a) {
            this.ivTabLine.setVisibility(0);
            this.tvTabName.setTextSize(20.0f);
            this.tvTabName.setTextColor(Color.parseColor("#29325A"));
        } else {
            this.ivTabLine.setVisibility(4);
            this.tvTabName.setTextSize(16.0f);
            this.tvTabName.setTextColor(Color.parseColor("#9096AE"));
        }
    }

    public final void b() {
        this.ivTabLine.setVisibility(8);
        this.ivTabLine2.setVisibility(0);
        if (this.a) {
            this.ivTabLine2.setVisibility(0);
            this.tvTabName.setTextSize(18.0f);
            this.tvTabName.setTextColor(Color.parseColor("#349EFD"));
        } else {
            this.ivTabLine2.setVisibility(4);
            this.tvTabName.setTextSize(18.0f);
            this.tvTabName.setTextColor(Color.parseColor("#29325A"));
        }
    }

    public final void c() {
        this.ivTabLine.setVisibility(8);
        this.ivTabLine2.setVisibility(0);
        if (this.a) {
            this.ivTabLine2.setVisibility(0);
            this.tvTabName.setTextSize(14.0f);
            this.tvTabName.setTextColor(Color.parseColor("#349EFD"));
        } else {
            this.ivTabLine2.setVisibility(4);
            this.tvTabName.setTextSize(14.0f);
            this.tvTabName.setTextColor(Color.parseColor("#A2A9C8"));
        }
    }

    public final void d() {
        this.ivTabLine.setVisibility(8);
        this.ivTabLine2.setVisibility(0);
        if (this.a) {
            this.ivTabLine2.setVisibility(0);
            this.tvTabName.setTextSize(15.0f);
            this.tvTabName.setTextColor(Color.parseColor("#29325A"));
        } else {
            this.ivTabLine2.setVisibility(4);
            this.tvTabName.setTextSize(15.0f);
            this.tvTabName.setTextColor(Color.parseColor("#9096AE"));
        }
    }

    public final void e() {
        this.ivTabLine.setVisibility(8);
        this.ivTabLine2.setVisibility(0);
        if (this.a) {
            this.ivTabLine2.setVisibility(0);
            this.tvTabName.setTextSize(14.0f);
            this.tvTabName.setTextColor(Color.parseColor("#FFFFFF"));
        } else {
            this.ivTabLine2.setVisibility(4);
            this.tvTabName.setTextSize(14.0f);
            this.tvTabName.setTextColor(Color.parseColor("#999999"));
        }
    }

    public void setSel(boolean z) {
        this.a = z;
        a();
    }

    public void setSel2(boolean z) {
        this.a = z;
        b();
    }

    public void setSel3(boolean z) {
        this.a = z;
        c();
    }

    public void setSel4(boolean z) {
        this.a = z;
        d();
    }

    public void setSel5(boolean z) {
        this.a = z;
        e();
    }
}
