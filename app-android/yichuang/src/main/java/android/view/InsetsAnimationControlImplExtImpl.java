package android.view;

import android.app.ActivityThread;
import android.content.Context;
import android.content.res.OplusThemeResources;
import android.content.res.Resources;
import android.graphics.Insets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InsetsAnimationControlImplExtImpl implements IInsetsAnimationControlImplExt {
    private static final int ANIMATION_DURATION_MOVE_OUT_MS = 340;
    private static final int MAX_GESTURE_NAVIGATION_BAR_HEIGHT = 80;
    private long mAnimationDurationMS = 0;

    public InsetsAnimationControlImplExtImpl(Object base) {
    }

    public void setInsetsAnimationDurationMS(long duration) {
        this.mAnimationDurationMS = duration;
    }

    public boolean adjustThreeButtonInsetsHintForAnimation(InsetsSourceControl control, int insetType) {
        Context context;
        return this.mAnimationDurationMS == 340 && (insetType & 2) != 0 && control != null && control.getType() == 2 && (context = ActivityThread.currentApplication()) != null && isThreeButtonsNavigationBar(context) && isOrientationDismatch(context, control);
    }

    private boolean isThreeButtonsNavigationBar(Context context) {
        int resourceId;
        Resources resources = context.getResources();
        if (resources == null || (resourceId = resources.getIdentifier("navigation_bar_height", "dimen", OplusThemeResources.FRAMEWORK_PACKAGE)) == 0) {
            return false;
        }
        int height = resources.getDimensionPixelSize(resourceId);
        return height > 80;
    }

    private boolean isOrientationDismatch(Context context, InsetsSourceControl control) {
        if (context == null || context.getResources() == null || context.getResources().getImpl() == null || control.getInsetsHint() == null || control.getInsetsHint().equals(Insets.NONE)) {
            return false;
        }
        Insets navInsetsHint = control.getInsetsHint();
        int orientation = context.getResources().getConfiguration().orientation;
        return (orientation == 2 && navInsetsHint.bottom > 0) || ((navInsetsHint.right > 0 || navInsetsHint.left > 0) && orientation == 1);
    }
}
