package com.faceunity.fulivedemo.ui.beautybox;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.example.faceunitytest.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class BeautyBox extends BaseBeautyBox {
    private TextView boxText;
    private int textCheckedColor;
    private String textDoubleStr;
    private int textNormalColor;
    private String textNormalStr;
    private View viewSel;

    public BeautyBox(Context context) {
        this(context, null);
    }

    @Override // com.faceunity.fulivedemo.ui.beautybox.BaseBeautyBox
    public void findViews(Context context) {
        super.findViews(context);
        LayoutInflater.from(context).inflate(R.layout.layout_beauty_box, this);
        this.boxImg = (ImageView) findViewById(R.id.beauty_box_img);
        this.boxText = (TextView) findViewById(R.id.beauty_box_text);
        View findViewById = findViewById(R.id.view_sel);
        this.viewSel = findViewById;
        findViewById.setVisibility(8);
    }

    public void hideCir() {
        this.viewSel.setVisibility(8);
    }

    @Override // com.faceunity.fulivedemo.ui.beautybox.BaseBeautyBox
    public void obtainStyle(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BeautyBox, i, 0);
        this.textNormalStr = obtainStyledAttributes.getString(R.styleable.BeautyBox_text_normal);
        String string = obtainStyledAttributes.getString(R.styleable.BeautyBox_text_double);
        this.textDoubleStr = string;
        if (TextUtils.isEmpty(string)) {
            this.textDoubleStr = this.textNormalStr;
        }
        this.textNormalColor = obtainStyledAttributes.getColor(R.styleable.BeautyBox_textColor_normal, getResources().getColor(R.color.white));
        this.textCheckedColor = obtainStyledAttributes.getColor(R.styleable.BeautyBox_textColor_checked, getResources().getColor(R.color.color_349EFD));
        this.boxText.setText(this.textNormalStr);
        this.boxText.setTextColor(this.textNormalColor);
        obtainStyledAttributes.recycle();
        super.obtainStyle(context, attributeSet, i);
    }

    public void showCir() {
        this.viewSel.setVisibility(0);
    }

    @Override // com.faceunity.fulivedemo.ui.beautybox.BaseBeautyBox
    public void updateOtherView() {
        super.updateOtherView();
        this.boxText.setText(this.mIsDouble ? this.textDoubleStr : this.textNormalStr);
    }

    @Override // com.faceunity.fulivedemo.ui.beautybox.BaseBeautyBox
    public void updateView(boolean z) {
        super.updateView(z);
        this.boxText.setTextColor(z ? this.textCheckedColor : this.textNormalColor);
    }

    public BeautyBox(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BeautyBox(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
