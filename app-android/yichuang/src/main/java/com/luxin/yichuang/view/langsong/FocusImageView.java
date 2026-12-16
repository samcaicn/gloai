package com.luxin.yichuang.view.langsong;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FocusImageView extends AppCompatImageView {
    /* JADX WARN: Multi-variable type inference failed */
    public FocusImageView(Context context) {
        super(context);
        AnimationUtils.loadAnimation(getContext(), 2130772028);
        setVisibility(8);
        new Handler();
        setImageResource(2131231018);
        setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FocusImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AnimationUtils.loadAnimation(getContext(), 2130772028);
        new Handler();
        setImageResource(2131231018);
        setVisibility(8);
    }
}
