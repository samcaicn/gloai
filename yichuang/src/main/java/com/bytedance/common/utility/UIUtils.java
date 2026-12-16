package com.bytedance.common.utility;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UIUtils {
    public static final boolean API_ET_20;
    private static final int BURY_WIDTH_DP = 20;
    public static final char ELLIPSIS_CHAR = 8230;
    private static final float FLOAT_BIAS = 0.5f;
    private static final float FLOAT_DOT999 = 0.999f;
    public static final int LAYOUT_PARAMS_KEEP_OLD = -3;
    private static final int MASK_1000 = 16777216;
    private static final int MASK_FF = 255;
    private static final int MASK_FFFF = 16777215;
    private static final int MAX_COUNT = 10000;
    private static final int MAX_WIDTH = 1375;
    private static int mDpi;
    private static String sScreenResolution;
    public static EllipsisMeasureResult sTempEllipsisResult;
    private static ToastHook sToastHook;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class EllipsisMeasureResult {
        public String ellipsisStr;
        public int length;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ToastHook {
        boolean showToast(Context context, int i, CharSequence charSequence, long j, int i2);
    }

    public static int floatToIntBig(float f) {
        return (int) (f + FLOAT_DOT999);
    }

    public static int setColorAlpha(int i, int i2) {
        if (i2 > MASK_FF) {
            i2 = MASK_FF;
        } else if (i2 < 0) {
            i2 = 0;
        }
        return (i & MASK_FFFF) | (i2 * MASK_1000);
    }

    private static boolean visibilityValid(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    static /* synthetic */ void access$000(Context context, int i, String str, int i2, int i3) {
        displayToastInternal((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, str, i2, i3);
    }

    private UIUtils() {
    }

    static {
        API_ET_20 = Build.VERSION.SDK_INT > 19;
        sScreenResolution = "";
        mDpi = -1;
        sTempEllipsisResult = new EllipsisMeasureResult();
    }

    public static void setToastHook(ToastHook toastHook) {
        sToastHook = (ToastHook) ZeusTransformUtils.wrapperContextForParams(toastHook, ToastHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void displayToast(Context context, String str) {
        displayToast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, str);
    }

    public static void displayToast(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        displayToast(context2, context2.getString(i));
    }

    public static void displayToastWithIcon(Context context, int i, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        displayToast(context2, i, context2.getString(i2));
    }

    public static void displayToastWithIcon(Context context, int i, String str) {
        displayToast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, str);
    }

    public static void displayToast(Context context, int i, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        displayToast(context2, context2.getString(i), i2);
    }

    public static void displayToast(Context context, String str, int i) {
        displayToastInternal((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, str, 0, i);
    }

    public static void displayToast(Context context, int i, String str) {
        displayToastInternal((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, str, 0, 17);
    }

    public static void displayLongTimeToast(Context context, int i, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return;
        }
        String string = context2.getString(i2);
        if (StringUtils.isEmpty(string)) {
            return;
        }
        displayToastInternal(context2, i, string, 1, 17);
    }

    private static void displayToastInternal(Context context, int i, String str, int i2, int i3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || StringUtils.isEmpty(str)) {
            return;
        }
        if (!isInUIThread()) {
            new Handler(Looper.getMainLooper()).post(new Runnable(context2, i, str, i2, i3) { // from class: com.bytedance.common.utility.UIUtils.1
                final /* synthetic */ Context val$context;
                final /* synthetic */ int val$duration;
                final /* synthetic */ int val$gravity;
                final /* synthetic */ int val$iconId;
                final /* synthetic */ String val$message;

                {
                    this.val$context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.val$iconId = i;
                    this.val$message = str;
                    this.val$duration = i2;
                    this.val$gravity = i3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    UIUtils.access$000(this.val$context, this.val$iconId, this.val$message, this.val$duration, this.val$gravity);
                }
            });
            return;
        }
        ToastHook toastHook = sToastHook;
        if (toastHook == null || !toastHook.showToast(context2, i, str, i2, i3)) {
            if (ZeusTransformUtils.instanceOf(context2, ICustomToast.class)) {
                if (i2 == 1) {
                    ((ICustomToast) ZeusTransformUtils.preCheckCast(context2, ICustomToast.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showCustomLongToast(i, str);
                    return;
                }
                ICustomToast iCustomToast = (ICustomToast) ZeusTransformUtils.preCheckCast(context2, ICustomToast.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (i2 == 0) {
                    i2 = 2000;
                }
                iCustomToast.showCustomToast(i, str, i2, i3);
                return;
            }
            try {
                Toast makeText = Toast.makeText(context2, str, i2);
                if (makeText != null) {
                    makeText.setGravity(i3, 0, 0);
                    makeText.show();
                }
            } catch (Exception e) {
                Logger.throwException(e);
            }
        }
    }

    public static float sp2px(Context context, float f) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            return TypedValue.applyDimension(2, f, ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics());
        }
        return 0.0f;
    }

    public static float dip2Px(Context context, float f) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            return (f * ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density) + 0.5f;
        }
        return 0.0f;
    }

    public static int px2dip(Context context, float f) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            return (int) ((f / ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }

    public static void expandClickRegion(final View view, final int i, final int i2, final int i3, final int i4) {
        view.post(new Runnable() { // from class: com.bytedance.common.utility.UIUtils.2
            @Override // java.lang.Runnable
            public void run() {
                Rect rect = new Rect();
                view.getHitRect(rect);
                rect.top += i2;
                rect.bottom += i4;
                rect.left += i;
                rect.right += i3;
                TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                if (ZeusTransformUtils.instanceOf(View.class, view.getParent())) {
                    ((View) ZeusTransformUtils.preCheckCast(view.getParent(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTouchDelegate(touchDelegate);
                }
            }
        });
    }

    public static void setViewBackgroundWithPadding(View view, int i) {
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        view.setBackgroundResource(i);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static void setViewBackgroundWithPadding(View view, Resources resources, int i) {
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        view.setBackgroundColor(resources.getColor(i));
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static void setViewBackgroundWithPadding(View view, Drawable drawable) {
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        view.setBackgroundDrawable(drawable);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static String getDisplayCount(int i) {
        if (i > 10000) {
            String format = String.format(Locale.getDefault(), "%.1f", Double.valueOf((i * 1.0d) / 10000.0d));
            if ('0' == format.charAt(format.length() - 1)) {
                return format.substring(0, format.length() - 2) + "万";
            }
            return format + "万";
        }
        return String.valueOf(i);
    }

    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || (displayMetrics = ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static int getRatioOfScreen(Context context, float f) {
        if (ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics() == null) {
            return 0;
        }
        return (int) (r2.widthPixels * f);
    }

    public static boolean isInUIThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void assertInUIThread() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        Logger.alertErrorInfo("not in UI thread");
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || (displayMetrics = ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static String getScreenResolution(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (StringUtils.isEmpty(sScreenResolution) && context2 != null) {
            int screenWidth = getScreenWidth(context2);
            int screenHeight = getScreenHeight(context2);
            if (screenWidth > 0 && screenHeight > 0) {
                sScreenResolution = screenWidth + "*" + screenHeight;
            }
        }
        return sScreenResolution;
    }

    public static int getDpi(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mDpi == -1 && context2 != null) {
            mDpi = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().densityDpi;
        }
        return mDpi;
    }

    public static int getDiggBuryWidth(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return ((ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().widthPixels * MAX_WIDTH) / 10000) + ((int) dip2Px(context2, 20.0f));
    }

    public static int getStatusBarHeight(Context context) {
        int identifier;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null && (identifier = ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), AppConstants.BUNDLE_STATUS_BAR_HEIGHT, "dimen", "android", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) > 0) {
            return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void setViewVisibility(View view, int i) {
        if (view == null || view.getVisibility() == i || !visibilityValid(i)) {
            return;
        }
        view.setVisibility(i);
    }

    public static boolean isViewVisible(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void getLocationInUpView(View view, View view2, int[] iArr, boolean z) {
        if (view == null || view2 == null || iArr == null || iArr.length < 2) {
            return;
        }
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view2.getLocationInWindow(iArr);
        int i3 = iArr[0] - i;
        int i4 = iArr[1] - i2;
        if (z) {
            i3 += view2.getWidth() / 2;
            i4 += view2.getHeight() / 2;
        }
        iArr[0] = i3;
        iArr[1] = i4;
    }

    public static void updateLayout(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (layoutParams.width == i && layoutParams.height == i2) {
            return;
        }
        if (i != -3) {
            layoutParams.width = i;
        }
        if (i2 != -3) {
            layoutParams.height = i2;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void updateLayoutMargin(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            return;
        }
        updateMargin(view, (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2, i3, i4);
    }

    private static void updateMargin(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
            return;
        }
        if (i != -3) {
            marginLayoutParams.leftMargin = i;
        }
        if (i2 != -3) {
            marginLayoutParams.topMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.rightMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static void setTopMargin(View view, float f) {
        if (view == null) {
            return;
        }
        updateLayoutMargin(view, -3, (int) TypedValue.applyDimension(1, f, ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics()), -3, -3);
    }

    public static void setLayoutParams(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i != Integer.MIN_VALUE) {
            layoutParams.width = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            layoutParams.height = i2;
        }
    }

    public static void setTxtAndAdjustVisible(TextView textView, CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence2)) {
            setViewVisibility(textView, 8);
        } else {
            setViewVisibility(textView, 0);
            textView.setText(charSequence2);
        }
    }

    public static void setText(TextView textView, CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (textView == null || TextUtils.isEmpty(charSequence2)) {
            return;
        }
        textView.setText(charSequence2);
    }

    public static void detachFromParent(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            try {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(view);
            } catch (Exception e) {
                Logger.throwException(e);
            }
        }
    }

    public static void setViewMinHeight(View view, int i) {
        if (view == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16 || view.getMinimumHeight() != i) {
            view.setMinimumHeight(i);
        }
    }

    public static void setTextViewMaxLines(TextView textView, int i) {
        if (textView == null || i <= 0) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16 || textView.getMaxLines() != i) {
            textView.setSingleLine(i == 1);
            textView.setMaxLines(i);
        }
    }

    public static int[] getLocationInAncestor(View view, View view2) {
        boolean z;
        if (view == null || view2 == null) {
            Logger.alertErrorInfo("invalid params: child:" + view + ",ancestor:" + view2);
            return null;
        }
        int[] iArr = new int[2];
        float[] fArr = {0.0f, 0.0f};
        fArr[0] = fArr[0] + view.getLeft();
        fArr[1] = fArr[1] + view.getTop();
        ViewParent parent = view.getParent();
        while (true) {
            if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
                z = false;
                break;
            }
            View view3 = (View) ZeusTransformUtils.preCheckCast(parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (parent == view2) {
                z = true;
                break;
            }
            fArr[0] = fArr[0] - view3.getScrollX();
            fArr[1] = fArr[1] - view3.getScrollY();
            fArr[0] = fArr[0] + view3.getLeft();
            fArr[1] = fArr[1] + view3.getTop();
            parent = view3.getParent();
        }
        if (!z) {
            Logger.alertErrorInfo("ancestorView:" + view2 + " is not the ancestor of child : " + view);
            return null;
        }
        iArr[0] = (int) (fArr[0] + 0.5f);
        iArr[1] = (int) (fArr[1] + 0.5f);
        return iArr;
    }

    public static void ellipseSingleLineStr(String str, int i, Paint paint, int i2, EllipsisMeasureResult ellipsisMeasureResult) {
        if (i <= i2 || StringUtils.isEmpty(str)) {
            ellipsisMeasureResult.ellipsisStr = "";
            ellipsisMeasureResult.length = 0;
            return;
        }
        int floatToIntBig = floatToIntBig(paint.measureText(str));
        if (floatToIntBig <= i) {
            ellipsisMeasureResult.ellipsisStr = str;
            ellipsisMeasureResult.length = floatToIntBig;
            return;
        }
        StringBuilder sb = new StringBuilder();
        int breakText = paint.breakText(str, 0, str.length(), true, i - i2, null);
        if (breakText < 1) {
            ellipsisMeasureResult.ellipsisStr = "";
            ellipsisMeasureResult.length = 0;
        } else {
            sb.append(str.substring(0, breakText));
            sb.append(ELLIPSIS_CHAR);
            ellipsisMeasureResult.ellipsisStr = sb.toString();
            ellipsisMeasureResult.length = i;
        }
    }

    public static void requestOrienation(Activity activity, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null || activity2.isFinishing()) {
            return;
        }
        activity2.setRequestedOrientation(!z ? 1 : 0);
        if (z) {
            ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).setFlags(BytePatchException.ErrorCode.modifySameFile, BytePatchException.ErrorCode.modifySameFile);
        } else {
            ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).clearFlags(BytePatchException.ErrorCode.modifySameFile);
        }
    }

    public static int getIndexInParent(View view) {
        if (view != null && view.getParent() != null) {
            ViewParent parent = view.getParent();
            if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                return ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).indexOfChild(view);
            }
        }
        return -1;
    }

    public static boolean clearAnimation(View view) {
        if (view == null || view.getAnimation() == null) {
            return false;
        }
        view.clearAnimation();
        return true;
    }

    public static void setClickListener(boolean z, View view, View.OnClickListener onClickListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view == null) {
            return;
        }
        if (z) {
            view.setOnClickListener(onClickListener2);
            view.setClickable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }
}
