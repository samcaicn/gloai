package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyAppBarLayout extends AppBarLayout {
    public LinearLayout a;
    public float b;
    public a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(boolean z);
    }

    public MyAppBarLayout(@NonNull Context context) {
        super(context);
    }

    public MyAppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        this.b = 0.0f;
        AppBarLayout.Behavior behavior = getLayoutParams().getBehavior();
        if (behavior != null) {
            behavior.setTopAndBottomOffset(0);
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a != null && this.b == 0.0f) {
            return this.a.dispatchTouchEvent(MotionEvent.obtain(motionEvent));
        }
        return super/*android.widget.LinearLayout*/.dispatchTouchEvent(motionEvent);
    }

    public float getScrBl() {
        return this.b;
    }

    public void setAllVerticalOffset(int i) {
    }

    public void setLinearLayout(LinearLayout linearLayout) {
        this.a = linearLayout;
    }

    public void setOnOpenOrCloseCallback(a aVar) {
        this.c = aVar;
    }

    public void setScrBl(float f2) {
        this.b = f2;
    }

    public void setVerticalOffset(int i) {
    }
}
