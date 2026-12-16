package com.oplus.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.Checkable;
import android.widget.LinearLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCheckableLayout extends LinearLayout implements Checkable {
    private Checkable mCheckable;

    public OplusCheckableLayout(Context context) {
        super(context);
    }

    public OplusCheckableLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public OplusCheckableLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int count = getChildCount();
        if (count > 0) {
            for (int i = 0; i < count; i++) {
                KeyEvent.Callback childAt = getChildAt(i);
                if (childAt instanceof Checkable) {
                    this.mCheckable = (Checkable) childAt;
                    return;
                }
            }
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean isChecked) {
        if (this.mCheckable != null) {
            this.mCheckable.setChecked(isChecked);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.mCheckable != null && this.mCheckable.isChecked();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (this.mCheckable != null) {
            this.mCheckable.toggle();
        }
    }
}
