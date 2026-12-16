package com.bytedance.android.livesdk.drawer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.drawerlayout.widget.DrawerLayout;
import com.bytedance.android.livehostapi.business.depend.feed.ILiveDrawerLayoutInterceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveDrawerLayout extends DrawerLayout {
    private int a;
    private int b;
    private float c;
    private float d;
    private boolean e;
    private boolean f;
    private ILiveDrawerLayoutInterceptor g;

    public LiveDrawerLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveDrawerLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.drawer.LiveDrawerLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ViewConfiguration viewConfiguration = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        float f = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics().density;
        this.b = viewConfiguration.getScaledTouchSlop();
        this.a = (int) ((f * 20.0f) + 0.5f);
        addDrawerListener(new DrawerLayout.DrawerListener() { // from class: com.bytedance.android.livesdk.drawer.LiveDrawerLayout.1
            public void onDrawerSlide(View view, float f2) {
                LiveDrawerLayout.this.f = true;
            }

            public void onDrawerOpened(View view) {
                LiveDrawerLayout.this.e = true;
            }

            public void onDrawerClosed(View view) {
                LiveDrawerLayout.this.e = false;
                LiveDrawerLayout.this.f = false;
            }

            public void onDrawerStateChanged(int i) {
                if (i == 0) {
                    LiveDrawerLayout.this.f = false;
                }
            }
        });
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.c = x;
                this.d = y;
            } else if (action == 2) {
                float f = this.c;
                if (x > f && !this.e) {
                    return false;
                }
                int abs = (int) Math.abs(x - f);
                int abs2 = (int) Math.abs(y - this.d);
                int i = (abs * abs) + (abs2 * abs2);
                int i2 = this.b;
                boolean z = i > i2 * i2;
                if (z && !this.e && abs < abs2 * 4) {
                    return false;
                }
                if (z && this.e) {
                    if (abs <= abs2 * 4) {
                        return false;
                    }
                    ILiveDrawerLayoutInterceptor iLiveDrawerLayoutInterceptor = this.g;
                    return iLiveDrawerLayoutInterceptor == null || !iLiveDrawerLayoutInterceptor.onInterceptTouchEvent(motionEvent);
                }
            }
            ILiveDrawerLayoutInterceptor iLiveDrawerLayoutInterceptor2 = this.g;
            if (iLiveDrawerLayoutInterceptor2 == null || iLiveDrawerLayoutInterceptor2.onInterceptTouchEvent(motionEvent)) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            return false;
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void setDrawerLayoutInterceptor(ILiveDrawerLayoutInterceptor iLiveDrawerLayoutInterceptor) {
        this.g = (ILiveDrawerLayoutInterceptor) ZeusTransformUtils.wrapperContextForParams(iLiveDrawerLayoutInterceptor, ILiveDrawerLayoutInterceptor.class, "com.byted.broadcast.lite");
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }
}
