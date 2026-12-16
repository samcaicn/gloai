package com.six.meishelibrary.ui;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MsCheckBoxCompat extends AppCompatCheckBox {
    public MsCheckBoxCompat(Context context) {
        super(context);
        init();
    }

    public final void init() {
        setButtonDrawable(new StateListDrawable());
    }

    public MsCheckBoxCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public MsCheckBoxCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
