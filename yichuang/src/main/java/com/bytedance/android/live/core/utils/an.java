package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.List;

/* compiled from: ResUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class an {

    /* renamed from: a, reason: collision with root package name */
    private static final List<Integer> f3607a = Arrays.asList(Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_brand, "color", "ttlive_std_brand")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_brand_click, "color", "ttlive_std_brand_click")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_brand_disable, "color", "ttlive_std_brand_disable")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_brand_gradient, "color", "ttlive_std_brand_gradient")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_tab, "color", "ttlive_std_tab")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_progress, "color", "ttlive_std_progress")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_badge, "color", "ttlive_std_badge")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_1, "color", "ttlive_std_link_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_2, "color", "ttlive_std_link_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_3, "color", "ttlive_std_link_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_4, "color", "ttlive_std_link_4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_success, "color", "ttlive_std_success")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_error, "color", "ttlive_std_error")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_toast, "color", "ttlive_std_bg_toast")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_tooltip, "color", "ttlive_std_bg_tooltip")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_1, "color", "ttlive_std_text_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_2, "color", "ttlive_std_text_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_3, "color", "ttlive_std_text_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_4, "color", "ttlive_std_text_4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_5, "color", "ttlive_std_text_5")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_1, "color", "ttlive_std_text_white_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_2, "color", "ttlive_std_text_white_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_3, "color", "ttlive_std_text_white_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_4, "color", "ttlive_std_text_white_4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_5, "color", "ttlive_std_text_white_5")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_black_1, "color", "ttlive_std_text_black_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_black_2, "color", "ttlive_std_text_black_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_black_3, "color", "ttlive_std_text_black_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_black_4, "color", "ttlive_std_text_black_4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_disable, "color", "ttlive_std_text_disable")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_tooltip, "color", "ttlive_std_text_tooltip")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_modal_1, "color", "ttlive_std_text_modal_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_modal_2, "color", "ttlive_std_text_modal_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_modal_3, "color", "ttlive_std_text_modal_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_text_modal_4, "color", "ttlive_std_text_modal_4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_1, "color", "ttlive_std_line_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_2, "color", "ttlive_std_line_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_3, "color", "ttlive_std_line_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_button, "color", "ttlive_std_line_button")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_button_click, "color", "ttlive_std_line_button_click")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_button_disable, "color", "ttlive_std_line_button_disable")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_white_1, "color", "ttlive_std_line_white_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_white_2, "color", "ttlive_std_line_white_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_white_3, "color", "ttlive_std_line_white_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_black_1, "color", "ttlive_std_line_black_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_black_2, "color", "ttlive_std_line_black_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_black_3, "color", "ttlive_std_line_black_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_line_modal, "color", "ttlive_std_line_modal")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_mask_1, "color", "ttlive_std_mask_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_mask_2, "color", "ttlive_std_mask_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_mask_3, "color", "ttlive_std_mask_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_mask_4, "color", "ttlive_std_mask_4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_mask_5, "color", "ttlive_std_mask_5")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_mask_6, "color", "ttlive_std_mask_6")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_mask_7, "color", "ttlive_std_mask_7")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_primary_1, "color", "ttlive_std_bg_primary_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_primary_2, "color", "ttlive_std_bg_primary_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_primary_black, "color", "ttlive_std_bg_primary_black")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_primary_white, "color", "ttlive_std_bg_primary_white")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_button_fill, "color", "ttlive_std_bg_button_fill")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_1, "color", "ttlive_std_bg_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_2, "color", "ttlive_std_bg_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_3, "color", "ttlive_std_bg_3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_4, "color", "ttlive_std_bg_4")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_white_1, "color", "ttlive_std_bg_white_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_white_2, "color", "ttlive_std_bg_white_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_black_1, "color", "ttlive_std_bg_black_1")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_black_2, "color", "ttlive_std_bg_black_2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_overlay, "color", "ttlive_std_bg_overlay")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_brand, "color", "ttlive_std_bg_brand")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_border, "color", "ttlive_std_bg_border")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_live_iOS, "color", "ttlive_std_bg_live_iOS")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_live_android, "color", "ttlive_std_bg_live_android")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_live_wall, "color", "ttlive_std_bg_live_wall")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_button_disable, "color", "ttlive_std_bg_button_disable")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_inverse, "color", "ttlive_std_bg_inverse")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_inverse2, "color", "ttlive_std_bg_inverse2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_inverse3, "color", "ttlive_std_bg_inverse3")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_view, "color", "ttlive_std_bg_view")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_bar, "color", "ttlive_std_bg_bar")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_creation, "color", "ttlive_std_bg_creation")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_creation2, "color", "ttlive_std_bg_creation2")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_ios_onbg, "color", "ttlive_std_switch_ios_onbg")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_ios_on, "color", "ttlive_std_switch_ios_on")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_ios_offbg, "color", "ttlive_std_switch_ios_offbg")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_ios_off, "color", "ttlive_std_switch_ios_off")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_android_on_bg, "color", "ttlive_std_switch_android_on_bg")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_android_on, "color", "ttlive_std_switch_android_on")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_android_off_bg, "color", "ttlive_std_switch_android_off_bg")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_switch_android_off, "color", "ttlive_std_switch_android_off")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_std_bg_actionsheet, "color", "ttlive_std_bg_actionsheet")));

    public static String a(int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        return context.getString(i);
    }

    public static String a(int i, Object... objArr) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        return context.getString(i, objArr);
    }

    public static String a(int i, int i2) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getQuantityString(i, i2);
    }

    public static int b(int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite") == null) {
            return 0;
        }
        return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(i);
    }

    @Deprecated
    public static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            if (!str.startsWith("#")) {
                str = "#" + str;
            }
            return Color.parseColor(str);
        } catch (IllegalArgumentException unused) {
            return i;
        }
    }

    public static Drawable c(int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite") == null) {
            return null;
        }
        return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(i);
    }

    public static int d(int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite") == null) {
            return 0;
        }
        return (int) ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDimension(i);
    }

    public static Resources getResources() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        return ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite");
    }

    public static int a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static float e(int i) {
        return i / Resources.getSystem().getDisplayMetrics().density;
    }

    public static int a() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    public static int b() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public static final int c() {
        int identifier = ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), "status_bar_height", "dimen", "android", "com.byted.broadcast.lite");
        if (identifier > 0) {
            return ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static float b(float f) {
        return TypedValue.applyDimension(2, f, Resources.getSystem().getDisplayMetrics());
    }

    public static float c(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static float d() {
        Configuration configuration = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getConfiguration();
        DisplayMetrics displayMetrics = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics();
        float f = configuration.fontScale;
        float f2 = displayMetrics.density;
        if (f <= 1.0f) {
            return f2;
        }
        return f2 * (((double) f) < 1.3d ? 1.15f : 1.3f);
    }

    public static float d(float f) {
        return d() * f;
    }

    public static Context getContext() {
        return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
    }

    public static Bitmap a(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    @Deprecated
    public static boolean e() {
        return getResources() == null || getResources().getConfiguration().orientation == 1;
    }

    public static int a(Activity activity) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).heightPixels;
    }

    public static DisplayMetrics a(Context context) {
        WindowManager windowManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            windowManager = ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).getWindowManager();
        } else {
            windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
        }
        if (windowManager == null) {
            return displayMetrics;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            try {
                ZeusTransformUtils.forName("android.view.Display", "com.byted.broadcast.lite").getMethod("getRealMetrics", DisplayMetrics.class).invoke(windowManager.getDefaultDisplay(), displayMetrics);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return displayMetrics;
    }

    public static void a(View view, Drawable drawable) {
        if (view == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16) {
            view.setBackgroundDrawable(drawable);
        } else {
            view.setBackground(drawable);
        }
    }

    public static Bitmap f(int i) {
        Drawable c2 = c(i);
        if (ZeusTransformUtils.instanceOf(c2, BitmapDrawable.class)) {
            return ((BitmapDrawable) ZeusTransformUtils.preCheckCast(c2, BitmapDrawable.class, "com.byted.broadcast.lite")).getBitmap();
        }
        Bitmap createBitmap = Bitmap.createBitmap(c2.getIntrinsicWidth(), c2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        c2.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        c2.draw(canvas);
        return createBitmap;
    }

    public static float f() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return 1.0f;
        }
        float f = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getConfiguration().fontScale;
        if (f > 1.3d) {
            return 1.3f;
        }
        return f;
    }
}
