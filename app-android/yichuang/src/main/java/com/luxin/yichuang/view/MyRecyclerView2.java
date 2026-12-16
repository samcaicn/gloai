package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.meicam.sdk.NvsMakeupEffectInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyRecyclerView2 extends RecyclerView {
    public a a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(boolean z);
    }

    public MyRecyclerView2(Context context) {
        super(context);
    }

    public MyRecyclerView2(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MyRecyclerView2(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        int action = motionEvent.getAction() & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (action == 0) {
            a aVar2 = this.a;
            if (aVar2 != null) {
                aVar2.a(true);
            }
        } else if ((action == 1 || action == 3) && (aVar = this.a) != null) {
            aVar.a(false);
        }
        return super/*android.view.ViewGroup*/.dispatchTouchEvent(motionEvent);
    }

    public void setOnTouchEventCallback(a aVar) {
        this.a = aVar;
    }
}
