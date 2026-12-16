package android.view.springscroll.policy;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.springscroll.policy.RusConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class AbsPolicy {
    public abstract void initContext(Context context);

    public abstract boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent motionEvent);

    public abstract void support(View view);

    public static AbsPolicy create(RusConfig.Info info) {
        return info.type == 0 ? new SimplePolicy(info) : new ComplexPolicy(info);
    }

    public static boolean canScroll(View view) {
        if (view == null || !view.canScrollVertically(-1) || !view.canScrollVertically(1) || getBranchScrollY(view) <= 0) {
            return false;
        }
        return true;
    }

    public static int getBranchScrollY(View view) {
        if (view == null) {
            return 0;
        }
        if (view.getScrollY() != 0) {
            return view.getScrollY();
        }
        if (view instanceof ViewGroup) {
            for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                View child = ((ViewGroup) view).getChildAt(i);
                int scrollY = getBranchScrollY(child);
                if (scrollY != 0) {
                    return scrollY;
                }
            }
        }
        return 0;
    }
}
