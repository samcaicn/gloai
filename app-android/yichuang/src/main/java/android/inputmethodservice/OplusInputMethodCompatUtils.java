package android.inputmethodservice;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusInputMethodCompatUtils {
    private static final int FULL_NAV_HEIGHT = 44;
    private static final int HALF_NAV_HEIGHT = 16;
    private static final int MAX_FLOATING_HEIGHT = 100;
    private static final int MIN_FLOATING_HEIGHT = 17;
    private static final float PIXEL_OFFSET = 0.5f;
    private static final int VALUE_DEFAULT_GESTURE_BOTTOM = 22;
    private static final int VALUE_DEFAULT_GESTURE_SIDE = 24;
    private static final int VALUE_DEFAULT_GESTURE_SIDE_MAX = 40;
    private Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OplusInputMethodCompatUtils(Context context) {
        this.mContext = context;
    }

    public boolean supportFloating() {
        return true;
    }

    public int getMinFloatingHeight() {
        return dpToPx(17);
    }

    public int getMaxFloatingHeight() {
        return dpToPx(100);
    }

    public int getHalfNavHeight() {
        return dpToPx(16);
    }

    public int getFullNavHeight() {
        return dpToPx(44);
    }

    public int getBottomGestureHeight() {
        return dpToPx(22);
    }

    public int getMaxSideGestureWidth() {
        return dpToPx(40);
    }

    public int getSideGestureWidth() {
        return dpToPx(24);
    }

    public int dpToPx(int dp) {
        return (int) ((this.mContext.getResources().getDisplayMetrics().density * dp) + 0.5f);
    }
}
