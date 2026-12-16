package com.six.meishelibrary.ui.beautybox;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.example.faceunitytest.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MsBeautyBox extends MsBaseBeautyBox {
    public String n;
    public String o;
    public int p;
    public int q;
    public TextView r;

    public MsBeautyBox(Context context) {
        this(context, null);
    }

    @Override // com.six.meishelibrary.ui.beautybox.MsBaseBeautyBox
    public void a(Context context) {
        super.a(context);
        LayoutInflater.from(context).inflate(R.layout.layout_beauty_box, this);
        this.l = (ImageView) findViewById(R.id.beauty_box_img);
        this.r = (TextView) findViewById(R.id.beauty_box_text);
    }

    @Override // com.six.meishelibrary.ui.beautybox.MsBaseBeautyBox
    public void c(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BeautyBox, i, 0);
        this.n = obtainStyledAttributes.getString(R.styleable.BeautyBox_text_normal);
        String string = obtainStyledAttributes.getString(R.styleable.BeautyBox_text_double);
        this.o = string;
        if (TextUtils.isEmpty(string)) {
            this.o = this.n;
        }
        this.p = obtainStyledAttributes.getColor(R.styleable.BeautyBox_textColor_normal, getResources().getColor(R.color.white));
        this.q = obtainStyledAttributes.getColor(R.styleable.BeautyBox_textColor_checked, getResources().getColor(R.color.color_349EFD));
        this.r.setText(this.n);
        this.r.setTextColor(this.p);
        obtainStyledAttributes.recycle();
        super.c(context, attributeSet, i);
    }

    @Override // com.six.meishelibrary.ui.beautybox.MsBaseBeautyBox
    public void e() {
        super.e();
        this.r.setText(this.c ? this.o : this.n);
    }

    @Override // com.six.meishelibrary.ui.beautybox.MsBaseBeautyBox
    public void f(boolean z) {
        super.f(z);
        this.r.setTextColor(z ? this.q : this.p);
    }

    public MsBeautyBox(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsBeautyBox(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
