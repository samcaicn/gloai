package com.bytedance.android.livesdk.feed.ui;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BannerSwipeRefreshLayout extends com.bytedance.android.live.uikit.refresh.b {
    ViewPager c;
    View d;
    private List<RecyclerView> e;
    private RecyclerView f;
    private int g;
    private boolean h;
    private float i;
    private float j;
    private float k;
    private float l;
    private int m;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(RecyclerView recyclerView);

        void a(ViewPager viewPager, View view);
    }

    public void a(ViewPager viewPager, View view) {
        this.c = viewPager;
        this.d = view;
    }

    public void a(RecyclerView recyclerView) {
        this.f = recyclerView;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BannerSwipeRefreshLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r2.e = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context) {
        this.g = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")));
        this.h = false;
    }

    @Override // com.bytedance.android.live.uikit.refresh.b, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            if ((this.c != null && this.d != null) || this.f != null) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    float x = motionEvent.getX();
                    this.i = x;
                    this.k = x;
                    float y = motionEvent.getY();
                    this.j = y;
                    this.l = y;
                    this.h = false;
                    this.m = MotionEventCompat.getPointerId(motionEvent, 0);
                } else if (action == 2) {
                    if (this.h) {
                        return false;
                    }
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.m);
                    float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float abs = Math.abs(x2 - this.k);
                    float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    float abs2 = Math.abs(y2 - this.l);
                    float f = y2 - this.l;
                    ViewPager viewPager = this.c;
                    if (viewPager != null && this.d != null) {
                        if (x2 - this.k > 0.0f && viewPager.getCurrentItem() == 0) {
                            Log.i("onInterceptTouchEvent", "do nothing");
                        } else if (abs > this.g && abs * 0.5f > abs2 && this.d.getBottom() > y2) {
                            this.h = true;
                            return false;
                        }
                        int i = this.g;
                        if (abs2 < i + 100) {
                            return false;
                        }
                        float f2 = this.i;
                        float f3 = i;
                        this.k = x2 - f2 > 0.0f ? f2 + f3 : f2 - f3;
                        this.l = y2;
                    } else if (this.f != null) {
                        Log.e("zjl", "onInterceptTouchEvent: yDiff=" + abs2 + ", yDistance=" + f + ", recyclerView can scroll=" + this.f.canScrollVertically(-1) + "， mTouchSlop=" + this.g + "xDiff=" + abs);
                        if (x2 - this.k > 0.0f && abs > abs2 && this.f.getScrollX() == 0) {
                            Log.e("zjl", "onInterceptTouchEvent: 横向移动 场景1");
                        } else {
                            if (abs > this.g && 0.5f * abs > abs2 && this.f.getBottom() > y2) {
                                Log.e("zjl", "onInterceptTouchEvent: 横向移动 场景2");
                                this.h = true;
                                return false;
                            }
                            if (abs2 > abs && f > 0.0f && this.f.canScrollVertically(-1)) {
                                return false;
                            }
                        }
                        int i2 = this.g;
                        if (abs2 < i2 + 100) {
                            return false;
                        }
                        float f4 = this.i;
                        float f5 = i2;
                        this.k = x2 - f4 > 0.0f ? f4 + f5 : f4 - f5;
                        this.l = y2;
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }
}
