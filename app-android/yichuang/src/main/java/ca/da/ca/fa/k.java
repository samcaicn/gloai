package ca.da.ca.fa;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.android.live.browser.IBrowserService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DisplayLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class k extends c {
    public final Context e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(true, false);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00ce -> B:14:0x00cf). Please report as a decompilation issue!!! */
    @Override // ca.da.ca.fa.c
    public boolean a(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        int i;
        ?? r1;
        String str3;
        String str4;
        String str5;
        ?? intValue;
        String str6 = "com.byted.broadcast.lite";
        int i2 = ZeusTransformUtils.getResources(this.e, "com.byted.broadcast.lite").getDisplayMetrics().densityDpi;
        switch (i2) {
            case 120:
                str = "ldpi";
                break;
            case IBrowserService.DEFAULT_HALF_SCREEN_WIDTH_DP_LANDSCAPE /* 240 */:
                str = "hdpi";
                break;
            case 260:
            case 280:
            case 300:
            case IBrowserService.DEFAULT_HALF_SCREEN_HEIGHT_DP_LANDSCAPE /* 320 */:
                str = "xhdpi";
                break;
            case 340:
            case 360:
            case IBrowserService.DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT /* 400 */:
            case 420:
            case 440:
            case 480:
                str = "xxhdpi";
                break;
            case 560:
            case 640:
                str = "xxxhdpi";
                break;
            default:
                str = "mdpi";
                break;
        }
        jSONObject.put("density_dpi", i2);
        jSONObject.put("display_density", str);
        WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(this.e.getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            str6 = null;
        }
        if (Build.VERSION.SDK_INT < 17) {
            Method method = Display.class.getMethod("getRawHeight", new Class[0]);
            try {
                intValue = ((Integer) ZeusTransformUtils.preCheckCast(Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0]), Integer.class, "com.byted.broadcast.lite")).intValue();
            } catch (IllegalAccessException e) {
                e = e;
                str5 = null;
            } catch (IllegalArgumentException e2) {
                e = e2;
                str4 = null;
            } catch (InvocationTargetException e3) {
                e = e3;
                str3 = null;
            }
            try {
                i = ((Integer) ZeusTransformUtils.preCheckCast(method.invoke(defaultDisplay, new Object[0]), Integer.class, "com.byted.broadcast.lite")).intValue();
                r1 = intValue;
            } catch (IllegalAccessException e4) {
                e = e4;
                str5 = intValue;
                e.printStackTrace();
                str2 = str5;
                i = 0;
                r1 = str2;
                ?? r2 = {r1, i};
                jSONObject.put("resolution", r2[1] + "x" + r2[0]);
                return true;
            } catch (IllegalArgumentException e5) {
                e = e5;
                str4 = intValue;
                e.printStackTrace();
                str2 = str4;
                i = 0;
                r1 = str2;
                ?? r22 = {r1, i};
                jSONObject.put("resolution", r22[1] + "x" + r22[0]);
                return true;
            } catch (InvocationTargetException e6) {
                e = e6;
                str3 = intValue;
                e.printStackTrace();
                str2 = str3;
                i = 0;
                r1 = str2;
                ?? r222 = {r1, i};
                jSONObject.put("resolution", r222[1] + "x" + r222[0]);
                return true;
            } catch (Throwable th3) {
                th = th3;
                str6 = intValue;
                th.printStackTrace();
                str2 = str6;
                i = 0;
                r1 = str2;
                ?? r2222 = {r1, i};
                jSONObject.put("resolution", r2222[1] + "x" + r2222[0]);
                return true;
            }
            ?? r22222 = {r1, i};
            jSONObject.put("resolution", r22222[1] + "x" + r22222[0]);
            return true;
        }
        if (defaultDisplay == null) {
            DisplayMetrics displayMetrics2 = ZeusTransformUtils.getResources(this.e, "com.byted.broadcast.lite").getDisplayMetrics();
            if (displayMetrics2 != null) {
                int i3 = displayMetrics2.widthPixels;
                i = displayMetrics2.heightPixels;
                r1 = i3;
            } else {
                str2 = null;
                i = 0;
                r1 = str2;
            }
        } else {
            defaultDisplay.getRealMetrics(displayMetrics);
            int i4 = displayMetrics.widthPixels;
            i = displayMetrics.heightPixels;
            r1 = i4;
        }
        ?? r222222 = {r1, i};
        jSONObject.put("resolution", r222222[1] + "x" + r222222[0]);
        return true;
    }
}
