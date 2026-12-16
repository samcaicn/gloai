package com.luxin.yichuang.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UnderlineTextView extends LinearLayout {
    public final int a;
    public final int b;
    public boolean c;

    @BindView(R.id.card_line)
    public CardView cardLine;

    @BindView(R.id.tv_text)
    public TextView tvText;

    public UnderlineTextView(Context context) {
        this(context, null);
    }

    public void setSel(boolean z) {
        this.c = z;
        this.tvText.setTextColor(z ? this.a : this.b);
        if (this.c) {
            this.tvText.setTypeface(Typeface.defaultFromStyle(1));
            this.cardLine.setVisibility(0);
        } else {
            this.tvText.setTypeface(Typeface.defaultFromStyle(0));
            this.cardLine.setVisibility(4);
        }
    }

    public UnderlineTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UnderlineTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_underline_text_view, (ViewGroup) this, true));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.UnderlineTextView);
        String string = obtainStyledAttributes.getString(1);
        this.a = obtainStyledAttributes.getColor(0, -16776961);
        this.b = obtainStyledAttributes.getColor(2, -16776961);
        obtainStyledAttributes.recycle();
        this.tvText.setText(string);
    }
}
