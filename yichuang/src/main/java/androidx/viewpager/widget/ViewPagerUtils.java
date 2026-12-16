package androidx.viewpager.widget;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ViewPagerUtils {
    public static View getCurrentView(ViewPager viewPager) {
        int currentItem = viewPager.getCurrentItem();
        for (int i = 0; i < viewPager.getChildCount(); i++) {
            View childAt = viewPager.getChildAt(i);
            ViewPager.LayoutParams layoutParams = (ViewPager.LayoutParams) ZeusTransformUtils.preCheckCast(childAt.getLayoutParams(), ViewPager.LayoutParams.class, "com.byted.broadcast.lite");
            try {
                if (!layoutParams.isDecor && currentItem == layoutParams.position) {
                    return childAt;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
