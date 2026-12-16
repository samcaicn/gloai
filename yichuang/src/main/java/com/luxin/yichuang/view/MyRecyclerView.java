package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.meicam.sdk.NvsMakeupEffectInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyRecyclerView extends RecyclerView {
    public float a;
    public MyLL b;

    public MyRecyclerView(Context context) {
        super(context);
    }

    public MyRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MyRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MyLL myLL;
        int action = motionEvent.getAction() & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (action == 0) {
            this.a = motionEvent.getX();
            motionEvent.getY();
            MyLL myLL2 = this.b;
            if (myLL2 != null) {
                myLL2.setSonIsHorizontalScroll(true);
            }
        } else if (action != 2) {
            if (action == 3 && (myLL = this.b) != null) {
                myLL.setSonIsHorizontalScroll(false);
            }
        } else if (Math.abs(this.a - motionEvent.getX()) > 10.0f) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super/*android.view.ViewGroup*/.dispatchTouchEvent(motionEvent);
    }

    public void setMyLL(MyLL myLL) {
        this.b = myLL;
    }
}
