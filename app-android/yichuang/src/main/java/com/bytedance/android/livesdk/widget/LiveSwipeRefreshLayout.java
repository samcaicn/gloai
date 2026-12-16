package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveSwipeRefreshLayout extends com.bytedance.android.live.uikit.refresh.b implements com.bytedance.android.livesdk.chatroom.widget.a.a {
    LiveVerticalViewPager c;
    View d;
    protected boolean e;
    private int f;
    private boolean g;
    private float h;
    private float i;
    private float j;
    private float k;
    private int l;

    public void a(LiveVerticalViewPager liveVerticalViewPager, View view) {
        this.c = liveVerticalViewPager;
        this.d = view;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveSwipeRefreshLayout(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r4 = 0
            r2.e = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context) {
        this.f = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        this.g = false;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (action == 3 || action == 1 || action == 7) {
            this.e = false;
        }
        return dispatchTouchEvent;
    }

    public void setDisallowInterceptTouchEvent(boolean z) {
        this.e = z;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.e) {
            return false;
        }
        try {
            if (this.c != null && this.d != null) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    float x = motionEvent.getX();
                    this.h = x;
                    this.j = x;
                    float y = motionEvent.getY();
                    this.i = y;
                    this.k = y;
                    this.g = false;
                    this.l = MotionEventCompat.getPointerId(motionEvent, 0);
                } else if (action == 2) {
                    if (this.g) {
                        return false;
                    }
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.l);
                    float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float abs = Math.abs(x2 - this.j);
                    float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    float abs2 = Math.abs(y2 - this.k);
                    LiveVerticalViewPager liveVerticalViewPager = this.c;
                    if (liveVerticalViewPager != null && this.d != null) {
                        if ((x2 - this.j <= 0.0f || liveVerticalViewPager.getCurrentItem() != 0) && abs > this.f && abs * 0.5f > abs2 && this.d.getBottom() > y2) {
                            this.g = true;
                            return false;
                        }
                        int i = this.f;
                        if (abs2 < i + 100) {
                            return false;
                        }
                        float f = this.h;
                        this.j = x2 - f > 0.0f ? f + i : f - i;
                        this.k = y2;
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public void requestDisallowInterceptTouchEvent(boolean z) {
        try {
            getParent().requestDisallowInterceptTouchEvent(z);
        } catch (Throwable unused) {
        }
    }

    public void setDisallowInterceptOnce(boolean z) {
        this.e = z;
    }
}
