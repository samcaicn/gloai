package com.bytedance.android.livesdk.feed.drawerfeed.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.feed.banner.BannerViewPager;
import com.bytedance.android.livesdk.feed.drawer.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DrawerBannerViewPager extends BannerViewPager {
    public DrawerBannerViewPager(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            a((Boolean) true);
        } else if (action == 1 || action == 3) {
            a((Boolean) false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void a(Boolean bool) {
        a.a().a(new b(1));
    }
}
