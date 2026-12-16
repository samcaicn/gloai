package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MaxWidthSupportRecyclerView extends RecyclerView {
    private float a;
    private boolean b;
    private a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(boolean z);
    }

    public MaxWidthSupportRecyclerView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.a = 3.0f;
    }

    public void setEnable(boolean z) {
        this.b = z;
    }

    public void setMaxItem(float f) {
        this.a = f;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.a(true);
            }
        } else if ((action == 1 || action == 3) && (aVar = this.c) != null) {
            aVar.a(false);
        }
        if (ZeusTransformUtils.instanceOf(getParent(), ViewGroup.class)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float f = this.a;
        int i3 = (int) f;
        float f2 = f % i3;
        if (!this.b || getAdapter() == null || getAdapter().getItemCount() < i3 || getChildCount() < i3) {
            return;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null) {
                i4 += childAt.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    i4 += marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
            }
        }
        if (getAdapter().getItemCount() > i3 && f2 > 0.0f) {
            View childAt2 = getChildAt(i3);
            i4 += childAt2.getMeasuredWidth() / 2;
            ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class)) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                i4 += (marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) / 2;
            }
        }
        setMeasuredDimension(i4, View.MeasureSpec.getSize(i2));
    }

    public void setDrawerSlideOperation(a aVar) {
        this.c = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }
}
