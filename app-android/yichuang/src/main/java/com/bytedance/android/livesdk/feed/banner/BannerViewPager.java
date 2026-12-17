package com.bytedance.android.livesdk.feed.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.uikit.rtl.RtlViewPager;
import com.bytedance.android.livesdkapi.view.ISupportNestedScrollViewPager;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BannerViewPager extends RtlViewPager {
    private boolean a;
    private Boolean b;
    private MotionEvent c;

    public BannerViewPager(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.uikit.rtl.RtlViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.setOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
    }

    public void a() {
        MotionEvent motionEvent = this.c;
        if (motionEvent == null || motionEvent.getAction() == 3 || this.c.getAction() == 1) {
            post(new Runnable() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$BannerViewPager$ilD0CVd2cjJSsh6ZHDYAXFREKsM
                @Override // java.lang.Runnable
                public final void run() {
                    BannerViewPager.this.d();
                }
            });
        }
        Logger.d("BannerViewPager", "onPageSelected ");
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            b();
        } else if (motionEvent.getAction() != 2) {
            d();
        } else if (onInterceptTouchEvent) {
            b();
        }
        this.c = motionEvent;
        return onInterceptTouchEvent;
    }

    private void b() {
        if (getChildCount() > 1 && this.a) {
            Logger.d("BannerViewPager", "disableParent");
            this.a = false;
            ISupportNestedScrollViewPager parentViewPager = getParentViewPager();
            if (parentViewPager != null) {
                if (this.b == null) {
                    this.b = Boolean.valueOf(parentViewPager.isSupportNestViewPagerNoScroll());
                }
                parentViewPager.supportNestViewPagerNoScroll(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d() {
        Boolean bool;
        if (this.a) {
            return;
        }
        Logger.d("BannerViewPager", "enableParent");
        this.a = true;
        ISupportNestedScrollViewPager parentViewPager = getParentViewPager();
        if (parentViewPager == null || (bool = this.b) == null) {
            return;
        }
        parentViewPager.supportNestViewPagerNoScroll(bool.booleanValue());
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewParent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    private ISupportNestedScrollViewPager getParentViewPager() {
        var r0 = this;
        while (r0 != 0 && !ZeusTransformUtils.instanceOf((Object) r0, ISupportNestedScrollViewPager.class)) {
            r0 = r0.getParent();
        }
        return (ISupportNestedScrollViewPager) ZeusTransformUtils.preCheckCast((Object) r0, ISupportNestedScrollViewPager.class, "com.byted.broadcast.lite");
    }
}
