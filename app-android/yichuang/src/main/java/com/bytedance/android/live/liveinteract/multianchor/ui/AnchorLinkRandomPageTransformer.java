package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnchorLinkRandomPagerAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomPageTransformer;", "Landroidx/viewpager/widget/ViewPager$PageTransformer;", "viewPage", "Landroidx/viewpager/widget/ViewPager;", "(Landroid/support/v4/view/ViewPager;)V", "getViewPage", "()Landroid/support/v4/view/ViewPager;", "setViewPage", "transformPage", "", "page", "Landroid/view/View;", "position", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorLinkRandomPageTransformer implements ViewPager.PageTransformer {
    private ViewPager a;

    public AnchorLinkRandomPageTransformer(ViewPager viewPager) {
        l.d(viewPager, "viewPage");
        this.a = viewPager;
    }

    public void transformPage(View page, float position) {
        l.d(page, "page");
        com.bytedance.android.live.core.widget.b bVar = new com.bytedance.android.live.core.widget.b(0.32f, 0.94f, 0.6f, 1.0f);
        View findViewById = page.findViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head"));
        if (findViewById != null) {
            Object tag = page.getTag();
            if (!ZeusTransformUtils.instanceOf(tag, Integer.class)) {
                tag = null;
            }
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(tag, Integer.class, "com.byted.broadcast.lite");
            if (num != null) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
                if (intValue - this.a.getCurrentItem() == 2) {
                    findViewById.setPivotX(0.0f);
                } else if (this.a.getCurrentItem() - intValue == 2) {
                    findViewById.setPivotX(findViewById.getWidth());
                } else {
                    findViewById.setPivotX(findViewById.getWidth() / 2.0f);
                }
            }
            findViewById.setPivotY(findViewById.getHeight() / 2.0f);
            float f = 1;
            float f2 = 0.7f * position;
            findViewById.setScaleX(f - bVar.getInterpolation(Math.abs(f2)));
            findViewById.setScaleY(f - bVar.getInterpolation(Math.abs(f2)));
            findViewById.setAlpha(f - Math.abs(position));
        }
        if (position == 0.0f) {
            if (!ZeusTransformUtils.instanceOf(page, a.class)) {
                page = null;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(page, a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                aVar.a();
            }
        }
    }
}
