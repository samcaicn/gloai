package com.android.ttcjpaysdk.base.utils;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaScannerConnection;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Toast;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintService;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayBasicUtils {
    private static final int MIN_CLICK_DELAY_TIME = 500;
    public static final String NETWORK_2G = "2g";
    public static final String NETWORK_3G = "3g";
    public static final String NETWORK_4G = "4g";
    public static final String NETWORK_MOBILE = "5g";
    public static final String NETWORK_NONE = "mobile";
    public static final String NETWORK_WIFI = "wifi";
    public static final int TOAST_LONG_DURATION = 3000;
    private static long lastClickTime;
    private static volatile String mAppName;
    private static volatile String mAppVersionName;
    public static final byte[] TT_CJ_PAY_TFCC_DEBUG_KEY = {48, 52, 97, 99, 97, 102, 54, 54, 51, 48, 99, 51, 98, 54, 51, 57, 99, 55, 49, 98, 55, 52, 55, 97, 99, 99, 53, 101, 50, 100, 97, 100, 54, 101, 98, 55, 50, 102, 57, 98, 101, 101, 52, 52, 52, 53, 55, 50, 53, 57, 100, 54, 48, 101, 54, 52, 98, 55, 100, 57, 50, 55, 51, 50, 49, 57, 57, 48, 97, 56, 100, 49, 57, 57, 102, 102, 54, 52, 55, 97, 102, 99, 57, 57, 56, 49, 101, 97, 102, 49, 98, 98, 50, 52, 51, 50, 98, 98, 97, 97, 57, 55, 52, 50, 51, 49, 53, 51, 99, 52, 48, 49, 100, 50, 98, 53, 56, 57, 99, 55, 101, 54, 100, 54, 53, 98, 97, 50, 48, 99};
    public static final byte[] TT_CJ_PAY_TFCC_ONLINE_KEY = {48, 52, 100, 97, 102, 49, 53, 57, 51, 98, 53, 49, 48, 49, 53, 55, 52, 101, 100, 50, 48, 49, 51, 98, 52, 49, 97, 48, 100, 51, 97, 52, 52, 98, 52, 48, 54, 54, 50, 97, 100, 50, 48, 98, 97, 102, 101, 57, 98, 98, 101, 51, 97, 99, 98, 97, 97, 99, 50, 48, 101, 48, 56, 49, 99, 99, 48, 102, 101, 100, 99, 54, 57, 97, 98, 102, 97, 57, 54, 50, 52, 48, 52, 48, 52, 49, 51, 50, 52, 53, 50, 49, 100, 57, 48, 51, 52, 51, 49, 57, 99, 100, 49, 48, 55, 55, 99, 50, 97, 56, 102, 98, 99, 102, 53, 102, 51, 57, 54, 51, 52, 51, 99, 100, 98, 99, 100, 100, 102, 57};
    private static volatile int mAppVersionCode = -9999;
    private static volatile int isJailBroken = -1;
    public static String SettingsVersionSuffix = "-bdpay";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnAnimationCallback {
        void onEndCallback();

        void onStartCallback();
    }

    public static String getVersionName() {
        return "6.1.6.0";
    }

    public static byte[] getTfccKey() {
        if (CJPayHostInfo.serverType != 2) {
            return TT_CJ_PAY_TFCC_ONLINE_KEY;
        }
        return TT_CJ_PAY_TFCC_DEBUG_KEY;
    }

    public static boolean isNetworkAvailable(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void displayToast(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return;
        }
        displayToast(context2, context2.getString(i));
    }

    public static void displayToast(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        displayToastInternal(context2, str, 0, 17, 0, 0);
    }

    public static void displayToast(Context context, String str, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        displayToastInternal(context2, str, i, 17, 0, 0);
    }

    public static void displayToastInternal(Context context, String str, int i, int i2, int i3, int i4) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!isInUIThread()) {
            new Handler(Looper.getMainLooper()).post(new Runnable(context2, str, i, i2, i3, i4) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.1
                final /* synthetic */ Context val$context;
                final /* synthetic */ int val$duration;
                final /* synthetic */ int val$gravity;
                final /* synthetic */ String val$message;
                final /* synthetic */ int val$xOffset;
                final /* synthetic */ int val$yOffset;

                {
                    this.val$context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                    this.val$message = str;
                    this.val$duration = i;
                    this.val$gravity = i2;
                    this.val$xOffset = i3;
                    this.val$yOffset = i4;
                }

                @Override // java.lang.Runnable
                public void run() {
                    CJPayBasicUtils.displayToastInternal(this.val$context, this.val$message, this.val$duration, this.val$gravity, this.val$xOffset, this.val$yOffset);
                }
            });
            return;
        }
        TTCJPayToastAdapter toastAdapter = CJPayCallBackCenter.getInstance().getToastAdapter();
        if (toastAdapter != null) {
            toastAdapter.showToast(context2, str, i);
            return;
        }
        try {
            Toast makeText = Toast.makeText(context2, str, i);
            if (makeText != null) {
                makeText.setGravity(i2, i3, i4);
                makeText.show();
            }
        } catch (Exception unused) {
        }
    }

    public static boolean isInUIThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static synchronized String getAppName(Context context) {
        ApplicationInfo applicationInfo;
        CharSequence applicationLabel;
        synchronized (CJPayBasicUtils.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(mAppName)) {
                return mAppName;
            }
            String str = "未知应用";
            if (context2 == null) {
                return "未知应用";
            }
            try {
                PackageManager packageManager = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageManager();
                if (packageManager != null && !TextUtils.isEmpty(context2.getPackageName()) && (applicationInfo = packageManager.getApplicationInfo(context2.getPackageName(), 128)) != null && (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) != null && !TextUtils.isEmpty(applicationLabel.toString())) {
                    str = applicationLabel.toString();
                }
            } catch (Exception unused) {
            }
            mAppName = str;
            return str;
        }
    }

    public static String getAppVersionName(Context context) {
        PackageInfo packageInfo;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(mAppVersionName)) {
            return mAppVersionName;
        }
        String str = "未知版本";
        if (context2 == null) {
            return "未知版本";
        }
        try {
            PackageManager packageManager = context2.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0)) != null) {
                String str2 = packageInfo.versionName;
                if (!TextUtils.isEmpty(str2)) {
                    str = str2;
                }
            }
        } catch (Exception unused) {
        }
        mAppVersionName = str;
        return str;
    }

    public static int getAppVersionCode(Context context) {
        PackageInfo packageInfo;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (mAppVersionCode != -9999) {
            return mAppVersionCode;
        }
        int i = -1;
        if (context2 == null) {
            return -1;
        }
        try {
            PackageManager packageManager = context2.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0)) != null) {
                i = packageInfo.versionCode;
            }
        } catch (Exception unused) {
        }
        mAppVersionCode = i;
        return i;
    }

    public static String getUA(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return "";
        }
        return "CJPay-" + getRealVersion() + "-Android" + Build.VERSION.RELEASE + "-" + getAppName(context2) + "-" + getScreenHeight(context2) + "_" + getScreenWidth(context2) + "_" + Build.MODEL;
    }

    public static String intIP2StringIP(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static int getScreenMinimumSize(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return getScreenWidth(context2) <= getScreenHeight(context2) ? getScreenWidth(context2) : getScreenHeight(context2);
    }

    public static int getScreenWidth(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        return getScreenMetrics(context2).x;
    }

    public static int getScreenHeight(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        return getScreenMetrics(context2).y;
    }

    public static int getScreenHeight(Activity activity) {
        int i;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return 0;
        }
        View findViewById = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView().findViewById(R.id.content);
        if (findViewById != null) {
            if (ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView().getSystemUiVisibility() > 0) {
                i = findViewById.getHeight();
            } else {
                i = findViewById.getHeight() + getStatusBarHeight(activity2);
            }
        } else {
            i = ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite").getDisplayMetrics().heightPixels;
        }
        return i < ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite").getDisplayMetrics().heightPixels ? ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite").getDisplayMetrics().heightPixels : i;
    }

    public static int getStatusBarHeight(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite") == null) {
            return 0;
        }
        float dimension = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite"), "status_bar_height", "dimen", "android", "com.byted.broadcast.lite"));
        return (int) (dimension >= 0.0f ? dimension + 0.5f : dimension - 0.5f);
    }

    public static int getNavigationBarHeight(Activity activity) {
        Resources resources;
        int identifier;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || !hasNavBar(activity2)) {
            return 0;
        }
        try {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView(), ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup == null) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                try {
                    ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getChildAt(i2).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName();
                    if (viewGroup.getChildAt(i2).getId() != -1 && "navigationBarBackground".equals(ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite").getResourceEntryName(viewGroup.getChildAt(i2).getId())) && (identifier = ZeusTransformUtils.getIdentifier((resources = ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite")), "navigation_bar_height", "dimen", "android", "com.byted.broadcast.lite")) > 0) {
                        i = resources.getDimensionPixelSize(identifier);
                    }
                } catch (Exception unused) {
                }
            }
            return i;
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static boolean hasNavBar(Context context) {
        Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        int identifier = ZeusTransformUtils.getIdentifier(resources, "config_showNavigationBar", "bool", "android", "com.byted.broadcast.lite");
        if (identifier != 0) {
            boolean z = resources.getBoolean(identifier);
            if (TextUtils.equals(Build.BRAND, "samsung") && TextUtils.equals(Build.MODEL, "SM-A9100")) {
                return z;
            }
            String navBarOverride = getNavBarOverride();
            if ("1".equals(navBarOverride)) {
                return false;
            }
            if ("0".equals(navBarOverride)) {
                return true;
            }
            return z;
        }
        return !ViewConfiguration.get(r5).hasPermanentMenuKey();
    }

    private static String getNavBarOverride() {
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        try {
            Method declaredMethod = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite").getDeclaredMethod("get", String.class);
            declaredMethod.setAccessible(true);
            return (String) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(null, "qemu.hw.mainkeys"), String.class, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Point getScreenMetrics(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite") == null) {
            return new Point(0, 0);
        }
        DisplayMetrics displayMetrics = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics();
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static int dipToPX(Context context, float f) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        return (int) TypedValue.applyDimension(1, f, ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics());
    }

    public static int sp2px(Context context, float f) {
        return (int) ((f * ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics().scaledDensity) + 0.5d);
    }

    public static String getNetworkState(Context context) {
        NetworkInfo activeNetworkInfo;
        NetworkInfo.State state;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return NETWORK_NONE;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite");
            if (connectivityManager != null && (activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, "com.byted.broadcast.lite")) != null && activeNetworkInfo.isAvailable()) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                    return NETWORK_WIFI;
                }
                switch (((TelephonyManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite")).getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return NETWORK_2G;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return NETWORK_3G;
                    case 13:
                        return NETWORK_4G;
                    default:
                        return NETWORK_MOBILE;
                }
            }
        } catch (Throwable unused) {
        }
        return NETWORK_NONE;
    }

    public static String getValueStr(long j) {
        return new DecimalFormat("0.00").format(j * 0.01d);
    }

    public static String getAutoValueStr(long j) {
        if (j % 100 == 0) {
            return (j / 100) + "";
        }
        return new DecimalFormat("0.00").format(j * 0.01d);
    }

    public static void upAndDownAnimation(View view, boolean z, Activity activity, OnAnimationCallback onAnimationCallback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        OnAnimationCallback onAnimationCallback2 = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback, OnAnimationCallback.class, "com.byted.broadcast.lite");
        if (activity2 == null || view == null) {
            return;
        }
        if (z) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", getScreenHeight(activity2), 0.0f).setDuration(300L);
            duration.start();
            view.setVisibility(0);
            duration.addListener(new AnimatorListenerAdapter(onAnimationCallback2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.2
                final /* synthetic */ OnAnimationCallback val$callback;

                {
                    this.val$callback = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback2, OnAnimationCallback.class, "com.byted.broadcast.lite");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    OnAnimationCallback onAnimationCallback3 = this.val$callback;
                    if (onAnimationCallback3 != null) {
                        onAnimationCallback3.onEndCallback();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    OnAnimationCallback onAnimationCallback3 = this.val$callback;
                    if (onAnimationCallback3 != null) {
                        onAnimationCallback3.onStartCallback();
                    }
                }
            });
            return;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, getScreenHeight(activity2)).setDuration(300L);
        duration2.start();
        duration2.addListener(new AnimatorListenerAdapter(view, onAnimationCallback2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.3
            final /* synthetic */ OnAnimationCallback val$callback;
            final /* synthetic */ View val$view;

            {
                this.val$callback = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback2, OnAnimationCallback.class, "com.byted.broadcast.lite");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.val$view.setVisibility(8);
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onEndCallback();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onStartCallback();
                }
            }
        });
    }

    public static void upAndDownAnimation(View view, boolean z, int i, OnAnimationCallback onAnimationCallback) {
        OnAnimationCallback onAnimationCallback2 = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback, OnAnimationCallback.class, "com.byted.broadcast.lite");
        if (view == null) {
            return;
        }
        view.setVisibility(0);
        float[] fArr = new float[2];
        fArr[0] = z ? i : 0.0f;
        fArr[1] = z ? 0.0f : i;
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", fArr).setDuration(300L);
        duration.start();
        duration.addListener(new AnimatorListenerAdapter(z, view, onAnimationCallback2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.4
            final /* synthetic */ OnAnimationCallback val$callback;
            final /* synthetic */ boolean val$isUp;
            final /* synthetic */ View val$view;

            {
                this.val$callback = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback2, OnAnimationCallback.class, "com.byted.broadcast.lite");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (!this.val$isUp) {
                    this.val$view.setVisibility(8);
                }
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onEndCallback();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onStartCallback();
                }
            }
        });
    }

    public static void rightInAndRightOutAnimation(View view, boolean z, Activity activity, OnAnimationCallback onAnimationCallback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        OnAnimationCallback onAnimationCallback2 = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback, OnAnimationCallback.class, "com.byted.broadcast.lite");
        if (activity2 == null || view == null) {
            return;
        }
        if (z) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationX", getScreenWidth(activity2), 0.0f).setDuration(300L);
            duration.start();
            view.setVisibility(0);
            duration.addListener(new AnimatorListenerAdapter(onAnimationCallback2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.5
                final /* synthetic */ OnAnimationCallback val$callback;

                {
                    this.val$callback = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback2, OnAnimationCallback.class, "com.byted.broadcast.lite");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    OnAnimationCallback onAnimationCallback3 = this.val$callback;
                    if (onAnimationCallback3 != null) {
                        onAnimationCallback3.onEndCallback();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    OnAnimationCallback onAnimationCallback3 = this.val$callback;
                    if (onAnimationCallback3 != null) {
                        onAnimationCallback3.onStartCallback();
                    }
                }
            });
            return;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, getScreenWidth(activity2)).setDuration(300L);
        duration2.start();
        duration2.addListener(new AnimatorListenerAdapter(view, onAnimationCallback2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.6
            final /* synthetic */ OnAnimationCallback val$callback;
            final /* synthetic */ View val$view;

            {
                this.val$callback = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback2, OnAnimationCallback.class, "com.byted.broadcast.lite");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.val$view.setVisibility(8);
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onEndCallback();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onStartCallback();
                }
            }
        });
    }

    public static void fadeInOrOutAnimation(View view, boolean z, Activity activity, OnAnimationCallback onAnimationCallback) {
        fadeInOrOutAnimation(view, z, (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback, OnAnimationCallback.class, "com.byted.broadcast.lite"), 300);
    }

    public static void fadeInOrOutAnimation(View view, boolean z, Activity activity, OnAnimationCallback onAnimationCallback, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        OnAnimationCallback onAnimationCallback2 = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback, OnAnimationCallback.class, "com.byted.broadcast.lite");
        if (activity2 == null || view == null) {
            return;
        }
        if (z) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(i);
            duration.start();
            view.setVisibility(0);
            duration.addListener(new AnimatorListenerAdapter(onAnimationCallback2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.7
                final /* synthetic */ OnAnimationCallback val$callback;

                {
                    this.val$callback = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback2, OnAnimationCallback.class, "com.byted.broadcast.lite");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    OnAnimationCallback onAnimationCallback3 = this.val$callback;
                    if (onAnimationCallback3 != null) {
                        onAnimationCallback3.onEndCallback();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    OnAnimationCallback onAnimationCallback3 = this.val$callback;
                    if (onAnimationCallback3 != null) {
                        onAnimationCallback3.onStartCallback();
                    }
                }
            });
            return;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(i);
        duration2.start();
        duration2.addListener(new AnimatorListenerAdapter(view, onAnimationCallback2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.8
            final /* synthetic */ OnAnimationCallback val$callback;
            final /* synthetic */ View val$view;

            {
                this.val$callback = (OnAnimationCallback) ZeusTransformUtils.wrapperContextForParams(onAnimationCallback2, OnAnimationCallback.class, "com.byted.broadcast.lite");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.val$view.setVisibility(8);
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onEndCallback();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                OnAnimationCallback onAnimationCallback3 = this.val$callback;
                if (onAnimationCallback3 != null) {
                    onAnimationCallback3.onStartCallback();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isClickValid() {
        /*
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L20
            long r4 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.lastClickTime
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L20
            long r6 = r0 - r4
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 < 0) goto L20
            long r2 = r0 - r4
            r4 = 500(0x1f4, double:2.47E-321)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L20
            r2 = 0
            goto L21
        L20:
            r2 = 1
        L21:
            if (r2 == 0) goto L25
            com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.lastClickTime = r0
        L25:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.isClickValid():boolean");
    }

    public static void displayToastInternal(Context context, String str, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!isInUIThread()) {
            new Handler(Looper.getMainLooper()).post(new Runnable(i, context2, str) { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.9
                final /* synthetic */ Context val$context;
                final /* synthetic */ String val$message;
                final /* synthetic */ int val$showStyle;

                {
                    this.val$context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                    this.val$message = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    int i2 = this.val$showStyle;
                    if (i2 == 0) {
                        Context context3 = this.val$context;
                        CJPayBasicUtils.displayToastInternal(context3, this.val$message, 0, 49, 0, (CJPayBasicUtils.getScreenHeight(context3) - CJPayBasicUtils.dipToPX(this.val$context, 235.0f)) - CJPayBasicUtils.getStatusBarHeight(this.val$context));
                        return;
                    }
                    if (i2 == 1) {
                        CJPayBasicUtils.displayToastInternal(this.val$context, this.val$message, 0, 17, 0, 0);
                        return;
                    }
                    if (i2 == 2) {
                        CJPayBasicUtils.displayToastInternal(this.val$context, this.val$message, 0, 17, 0, 0);
                        return;
                    }
                    if (i2 == 3) {
                        if (CJPayBasicUtils.getScreenWidth(this.val$context) > CJPayBasicUtils.getScreenHeight(this.val$context)) {
                            CJPayBasicUtils.displayToastInternal(this.val$context, this.val$message, 0, 17, 0, 0);
                            return;
                        } else {
                            Context context4 = this.val$context;
                            CJPayBasicUtils.displayToastInternal(context4, this.val$message, 0, 49, 0, (CJPayBasicUtils.getScreenHeight(context4) - CJPayBasicUtils.dipToPX(this.val$context, 165.0f)) - CJPayBasicUtils.getStatusBarHeight(this.val$context));
                            return;
                        }
                    }
                    CJPayBasicUtils.displayToastInternal(this.val$context, this.val$message, 0, 17, 0, 0);
                }
            });
            return;
        }
        TTCJPayToastAdapter toastAdapter = CJPayCallBackCenter.getInstance().getToastAdapter();
        if (toastAdapter != null) {
            toastAdapter.showToast(context2, str, 0);
            return;
        }
        try {
            Toast makeText = Toast.makeText(context2, (CharSequence) null, 0);
            if (makeText != null) {
                if (i == 0) {
                    makeText.setGravity(49, 0, (getScreenHeight(context2) - dipToPX(context2, 235.0f)) - getStatusBarHeight(context2));
                } else if (i == 1) {
                    makeText.setGravity(17, 0, 0);
                } else if (i == 2) {
                    makeText.setGravity(17, 0, 0);
                } else if (i == 3) {
                    if (getScreenWidth(context2) > getScreenHeight(context2)) {
                        makeText.setGravity(17, 0, 0);
                    } else {
                        makeText.setGravity(49, 0, (getScreenHeight(context2) - dipToPX(context2, 165.0f)) - getStatusBarHeight(context2));
                    }
                } else {
                    makeText.setGravity(17, 0, 0);
                }
                makeText.setText(str);
                makeText.show();
            }
        } catch (Exception unused) {
        }
    }

    public static Bitmap updateArrowColour(Context context, int i, int i2, int i3, int i4) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Bitmap createBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(1);
            paint.setColor(i2);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, i3, i4), 0.0f, 0.0f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(BitmapFactory.decodeResource(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite"), i), 0.0f, 0.0f, paint);
            return createBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot read field "wordsInUse" because "set" is null
        	at java.base/java.util.BitSet.or(BitSet.java:943)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:759)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:838)
        	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:711)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public static boolean checkAppInstalled(android.content.Context r2, java.lang.String r3) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            android.content.Context r2 = (android.content.Context) r2
            r0 = 0
            if (r2 == 0) goto L21
            if (r3 == 0) goto L21
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L16
            goto L21
        L16:
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.Exception -> L21
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r0)     // Catch: java.lang.Exception -> L21
            if (r2 == 0) goto L21
            r0 = 1
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.checkAppInstalled(android.content.Context, java.lang.String):boolean");
    }

    public static void initStatusBar(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 != null && Build.VERSION.SDK_INT >= 21) {
            Window window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite");
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(Color.parseColor("#00000000"));
            window.getDecorView().setSystemUiVisibility(9728);
        }
    }

    public static Map<String, String> getBasicRiskInfo(String str) {
        Context context = CJPayHostInfo.applicationContext;
        if (context == null) {
            return new HashMap();
        }
        String str2 = CJPayHostInfo.aid;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = CJPayHostInfo.did;
        if (str3 == null) {
            str3 = "";
        }
        if (str == null) {
            str = "";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_name", getAppName(context));
        hashMap.put("platform", UserInfo.PWD_NOT_CHECK_PWD);
        hashMap.put("device_id", str3);
        hashMap.put("did", str3);
        hashMap.put("device_type", Build.MODEL);
        hashMap.put("device_platform", "android");
        hashMap.put("version_code", String.valueOf(getAppVersionCode(context)));
        hashMap.put("aid", str2);
        hashMap.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("os_version", Build.VERSION.RELEASE);
        hashMap.put("ac", getNetworkState(context));
        hashMap.put("brand", Build.MANUFACTURER);
        hashMap.put("biometric_params", "1");
        hashMap.put("merchant_id", str);
        hashMap.put("resolution", getScreenHeight(context) + "*" + getScreenWidth(context));
        hashMap.put("is_jailbreak", isJailBroken() ? "1" : "2");
        return hashMap;
    }

    public static void switchLanguage(Activity activity) {
        Locale locale;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (CJPayHostInfo.languageTypeStr != null && CJPayConstant.TT_CJ_PAY_ENGLISH_LANGUAGE.equals(CJPayHostInfo.languageTypeStr)) {
            locale = Locale.ENGLISH;
        } else {
            locale = Locale.SIMPLIFIED_CHINESE;
        }
        Configuration configuration = ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite").getConfiguration();
        Resources resources = ZeusTransformUtils.getResources(activity2, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration.locale = locale;
        resources.updateConfiguration(configuration, displayMetrics);
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static boolean isJailBroken() {
        if (isJailBroken != -1) {
            return isJailBroken == 1;
        }
        var r1 = (checkAccessRootData() || checkSuperuserApk() || checkRootPathSU()) ? 1 : 0;
        isJailBroken = r1;
        return r1;
    }

    private static boolean checkSuperuserApk() {
        try {
            return new File("/system/app/Superuser.apk").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkRootPathSU() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 5; i++) {
            try {
                if (new File(strArr[i] + "su").exists()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private static synchronized boolean checkAccessRootData() {
        boolean equals;
        synchronized (CJPayBasicUtils.class) {
            try {
                writeFile("/data/su_test", "test_ok");
                equals = "test_ok".equals(readFile("/data/su_test"));
            } catch (Exception unused) {
                return false;
            }
        }
        return equals;
    }

    private static Boolean writeFile(String str, String str2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(str2.getBytes());
            fileOutputStream.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static String readFile(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return new String(byteArrayOutputStream.toByteArray());
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static void addBitmapToAlbum(Context context, Bitmap bitmap, String str, String str2, Bitmap.CompressFormat compressFormat) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        String str3 = Environment.getExternalStorageDirectory().getPath() + "/" + Environment.DIRECTORY_PICTURES + "/QrCodePay";
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/QrCodePay");
        } else {
            File file = new File(str3);
            if (!file.exists()) {
                file.mkdir();
            }
            str3 = str3 + "/" + str;
            contentValues.put("_data", str3);
        }
        Uri insert = ZeusProviderTransform.insert(context2.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues, "com.byted.broadcast.lite");
        if (insert != null) {
            try {
                OutputStream openOutputStream = context2.getContentResolver().openOutputStream(insert);
                if (openOutputStream != null) {
                    bitmap.compress(compressFormat, 100, openOutputStream);
                    openOutputStream.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        MediaScannerConnection.scanFile(context2, new String[]{str3}, new String[]{"image/jpeg"}, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.10
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String str4, Uri uri) {
            }
        });
    }

    public static void detachFromParent(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            try {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean isSupportFingerPrint(Context context) {
        ICJPayFingerprintService iCJPayFingerprintService;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            if (Build.VERSION.SDK_INT < 23 || (iCJPayFingerprintService = (ICJPayFingerprintService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFingerprintService.class), ICJPayFingerprintService.class, "com.byted.broadcast.lite")) == null) {
                return false;
            }
            return iCJPayFingerprintService.isSupportFingerprint(context2);
        } catch (Exception unused) {
            return false;
        }
    }

    public static void deleteDir(String str) {
        if (str != null) {
            deleteAllFiles(new File(str));
        }
    }

    public static void deleteAllFiles(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                deleteAllFiles(file2);
            }
        }
        file.delete();
    }

    public static Map<String, String> Json2Map(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                try {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    Object opt = jSONObject.opt(str);
                    if (opt != null) {
                        hashMap.put(str, opt.toString());
                    }
                } catch (Exception unused) {
                }
            }
        }
        return hashMap;
    }

    public static String getRealVersion() {
        return !TextUtils.isEmpty("6.1.6.0") ? "6.1.6" : "6.1.6.0";
    }

    public boolean isPublishType() {
        if (TextUtils.isEmpty(getVersionName())) {
            return true;
        }
        return !Pattern.compile(".*[a-zA-Z]+.*").matcher(r0).matches();
    }

    public static String getSafeUrlBase64(String str) {
        return !TextUtils.isEmpty(str) ? str.replace('+', '-').replace('/', '_').replaceAll("=", "") : str;
    }

    public static String getSettingsVersion() {
        String substring = "6.1.6.0".endsWith(SettingsVersionSuffix) ? "6.1.6.0".substring(0, "6.1.6.0".indexOf(SettingsVersionSuffix)) : "6.1.6.0";
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String[] split = substring.split("\\.");
            int length = split.length >= 4 ? 4 : split.length;
            for (int i = 0; i < length; i++) {
                stringBuffer.append(formatSettingsSubCode(split[i]));
                stringBuffer.append(".");
            }
            for (int i2 = 0; i2 < 4 - split.length; i2++) {
                stringBuffer.append("0.");
            }
        } catch (Exception unused) {
        }
        return stringBuffer.substring(0, stringBuffer.length() - 1).toString();
    }

    public static boolean isHwFoldableDevice() {
        return "huawei".equalsIgnoreCase(Build.MANUFACTURER) && Arrays.asList("TXL-AN00", "TXL-AN10", "TXL-NX9", "TAH-AN00", "TAH-N29", "TAH-AN00m", "TAH-N29m", "RLI-AN00", "RLI-N29", "RHA-AN00m", "RHA-N29m", "TET-AN00", "TET-AN10", "TET-NX9", "TET-AL00", "TET-AN50").contains(Build.MODEL);
    }

    private static String formatSettingsSubCode(String str) {
        int i;
        try {
            i = Integer.parseInt(str);
        } catch (Exception unused) {
            i = -1;
        }
        return (i == -1 || i > 9) ? "0" : str;
    }

    public static String getBiometricsInfo() {
        String str = "1";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("biometric_params", "1");
            if (!isJailBroken()) {
                str = "2";
            }
            jSONObject.put("is_jailbreak", str);
            jSONObject.put("cj_sdk", getRealVersion());
            jSONObject.put("bio_type", isSupportFingerPrint(CJPayHostInfo.applicationContext) ? 1 : 0);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public static String getBioTypeInfo() {
        return String.valueOf(isSupportFingerPrint(CJPayHostInfo.applicationContext) ? 1 : 0);
    }

    public static String getJailBreakInfo() {
        return isJailBroken() ? "1" : "2";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum HalfType {
        TOP,
        BUTTON,
        ALL;

        public static HalfType valueOf(String str) {
            return (HalfType) ZeusTransformUtils.preCheckCast(Enum.valueOf(HalfType.class, str), HalfType.class, "com.byted.broadcast.lite");
        }
    }

    public static Bitmap getRoundCornerImage(Bitmap bitmap, int i, HalfType halfType) {
        if (i <= 0) {
            return bitmap;
        }
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            try {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint();
                Rect rect = new Rect(0, 0, width, height);
                RectF rectF = new RectF(rect);
                paint.setAntiAlias(true);
                float f = i;
                canvas.drawRoundRect(rectF, f, f, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                int i2 = AnonymousClass11.$SwitchMap$com$android$ttcjpaysdk$base$utils$CJPayBasicUtils$HalfType[halfType.ordinal()];
                if (i2 == 1) {
                    return Bitmap.createBitmap(createBitmap, 0, 0, width, height - i);
                }
                if (i2 != 2) {
                    return createBitmap;
                }
                int i3 = height - i;
                return Bitmap.createBitmap(createBitmap, 0, i3, width, i3);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: com.android.ttcjpaysdk.base.utils.CJPayBasicUtils$11, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass11 {
        static final /* synthetic */ int[] $SwitchMap$com$android$ttcjpaysdk$base$utils$CJPayBasicUtils$HalfType;

        static {
            int[] iArr = new int[HalfType.values().length];
            $SwitchMap$com$android$ttcjpaysdk$base$utils$CJPayBasicUtils$HalfType = iArr;
            try {
                iArr[HalfType.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$base$utils$CJPayBasicUtils$HalfType[HalfType.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$base$utils$CJPayBasicUtils$HalfType[HalfType.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
