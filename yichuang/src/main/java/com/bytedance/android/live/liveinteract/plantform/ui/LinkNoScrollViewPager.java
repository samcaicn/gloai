package com.bytedance.android.live.liveinteract.plantform.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LinkNoScrollViewPager extends ViewPager {
    private static final String a = "LinkNoScrollViewPager";
    private a b;
    private int c;
    private int d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        boolean a();
    }

    public LinkNoScrollViewPager(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    public void setScrollEnable(a aVar) {
        this.b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar = this.b;
        boolean z = false;
        if (aVar != null && !aVar.a()) {
            return false;
        }
        super.onInterceptTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.c = (int) motionEvent.getX();
            this.d = (int) motionEvent.getY();
        } else if (action == 2 && a(motionEvent)) {
            z = true;
        }
        this.c = (int) motionEvent.getX();
        this.d = (int) motionEvent.getY();
        return z;
    }

    private boolean a(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getX() - ((float) this.c)) > Math.abs(motionEvent.getY() - ((float) this.d));
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar = this.b;
        if (aVar == null || aVar.a()) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }
}
