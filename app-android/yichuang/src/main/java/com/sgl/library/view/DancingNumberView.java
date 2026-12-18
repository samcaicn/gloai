package com.sgl.library.view;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.sgl.library.R;
import glide.v_.a.h.b;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DancingNumberView extends TextView {
    public String a;
    public int b;
    public String c;
    public float d;
    public ArrayList<Float> e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f305f;
    public String g;
    public String h;

    public DancingNumberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "CHB_DancingNumberView";
        this.b = 1000;
        this.c = "%.2f";
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DancingNumberView);
        this.b = obtainStyledAttributes.getInteger(R.styleable.DancingNumberView_dnv_duration, 1500);
        int i = R.styleable.DancingNumberView_dnv_format;
        if (obtainStyledAttributes.hasValue(i)) {
            this.c = obtainStyledAttributes.getString(i);
        }
    }

    public void a() {
        this.g = getText().toString();
        b.a(this.a, "text::" + this.g);
        this.e = new ArrayList<>();
        Matcher matcher = Pattern.compile("\\d+(\\.\\d+)?").matcher(this.g);
        while (matcher.find()) {
            this.e.add(Float.valueOf(Float.parseFloat(matcher.group())));
            b.a(this.a, "text::" + Float.parseFloat(matcher.group()));
        }
        this.h = this.g.replaceAll("\\d+(\\.\\d+)?", "@@@");
        b.a(this.a, "textPattern::" + this.h);
        this.f305f = new float[this.e.size()];
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "factor", 0.0f, 1.0f);
        ofFloat.setDuration((long) this.b);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.start();
    }

    public int getDuration() {
        return this.b;
    }

    public float getFactor() {
        return this.d;
    }

    public String getFormat() {
        return this.c;
    }

    public void setDuration(int i) {
        this.b = i;
    }

    public void setFactor(float f2) {
        String str = this.h;
        this.d = f2;
        int i = 0;
        while (true) {
            float[] fArr = this.f305f;
            if (i < fArr.length) {
                fArr[i] = this.e.get(i).floatValue() * f2;
                str = str.replaceFirst("@@@", String.format(this.c, Float.valueOf(this.f305f[i])));
                i++;
            } else {
                setText(str);
                return;
            }
        }
    }

    public void setFormat(String str) {
        this.c = str;
    }
}
