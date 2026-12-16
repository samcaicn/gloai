package e.b.a.i;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* compiled from: DisplayLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f305e;

    public k(Context context) {
        super(true, false);
        this.f305e = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00bf -> B:14:0x00c0). Please report as a decompilation issue!!! */
    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        String str;
        DisplayMetrics displayMetrics;
        int i;
        ?? r1;
        DisplayMetrics displayMetrics2;
        DisplayMetrics displayMetrics3;
        DisplayMetrics displayMetrics4;
        ?? intValue;
        int i2 = this.f305e.getResources().getDisplayMetrics().densityDpi;
        switch (i2) {
            case 120:
                str = "ldpi";
                break;
            case 240:
                str = "hdpi";
                break;
            case 260:
            case 280:
            case 300:
            case 320:
                str = "xhdpi";
                break;
            case 340:
            case 360:
            case 400:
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
        WindowManager windowManager = (WindowManager) this.f305e.getSystemService("window");
        DisplayMetrics displayMetrics5 = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        String str2 = null;
        r2 = 0;
        r2 = null;
        r2 = 0;
        str2 = null;
        ?? r2 = 0;
        str2 = null;
        r2 = null;
        r2 = null;
        String str3 = null;
        str2 = null;
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            displayMetrics5 = null;
        }
        if (Build.VERSION.SDK_INT < 17) {
            Method method = Display.class.getMethod("getRawHeight", new Class[0]);
            try {
                intValue = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
            } catch (IllegalAccessException e2) {
                e = e2;
                displayMetrics4 = null;
            } catch (IllegalArgumentException e3) {
                e = e3;
                displayMetrics3 = null;
            } catch (InvocationTargetException e4) {
                e = e4;
                displayMetrics2 = null;
            }
            try {
                i = ((Integer) method.invoke(defaultDisplay, new Object[0])).intValue();
                r1 = intValue;
            } catch (IllegalAccessException e5) {
                e = e5;
                displayMetrics4 = intValue;
                e.printStackTrace();
                displayMetrics = displayMetrics4;
                i = 0;
                r1 = displayMetrics;
                r2 = str3;
                ?? r3 = new int[2];
                r3[r2] = r1;
                r3[1] = i;
                str2 = "resolution";
                jSONObject.put("resolution", r3[1] + "x" + r3[r2]);
                return true;
            } catch (IllegalArgumentException e6) {
                e = e6;
                displayMetrics3 = intValue;
                e.printStackTrace();
                displayMetrics = displayMetrics3;
                i = 0;
                r1 = displayMetrics;
                r2 = str3;
                ?? r32 = new int[2];
                r32[r2] = r1;
                r32[1] = i;
                str2 = "resolution";
                jSONObject.put("resolution", r32[1] + "x" + r32[r2]);
                return true;
            } catch (InvocationTargetException e7) {
                e = e7;
                displayMetrics2 = intValue;
                e.printStackTrace();
                displayMetrics = displayMetrics2;
                i = 0;
                r1 = displayMetrics;
                r2 = str3;
                ?? r322 = new int[2];
                r322[r2] = r1;
                r322[1] = i;
                str2 = "resolution";
                jSONObject.put("resolution", r322[1] + "x" + r322[r2]);
                return true;
            } catch (Throwable th3) {
                th = th3;
                displayMetrics5 = intValue;
                th.printStackTrace();
                displayMetrics = displayMetrics5;
                str3 = str2;
                i = 0;
                r1 = displayMetrics;
                r2 = str3;
                ?? r3222 = new int[2];
                r3222[r2] = r1;
                r3222[1] = i;
                str2 = "resolution";
                jSONObject.put("resolution", r3222[1] + "x" + r3222[r2]);
                return true;
            }
            ?? r32222 = new int[2];
            r32222[r2] = r1;
            r32222[1] = i;
            str2 = "resolution";
            jSONObject.put("resolution", r32222[1] + "x" + r32222[r2]);
            return true;
        }
        if (defaultDisplay == null) {
            DisplayMetrics displayMetrics6 = this.f305e.getResources().getDisplayMetrics();
            if (displayMetrics6 != null) {
                int i3 = displayMetrics6.widthPixels;
                i = displayMetrics6.heightPixels;
                r1 = i3;
            } else {
                displayMetrics = null;
                i = 0;
                r1 = displayMetrics;
                r2 = str3;
            }
        } else {
            defaultDisplay.getRealMetrics(displayMetrics5);
            ?? r0 = displayMetrics5.widthPixels;
            try {
                int i4 = displayMetrics5.heightPixels;
                r1 = r0;
                i = i4;
            } catch (Throwable th4) {
                displayMetrics5 = r0;
                th = th4;
                th.printStackTrace();
                displayMetrics = displayMetrics5;
                str3 = str2;
                i = 0;
                r1 = displayMetrics;
                r2 = str3;
                ?? r322222 = new int[2];
                r322222[r2] = r1;
                r322222[1] = i;
                str2 = "resolution";
                jSONObject.put("resolution", r322222[1] + "x" + r322222[r2]);
                return true;
            }
        }
        ?? r3222222 = new int[2];
        r3222222[r2] = r1;
        r3222222[1] = i;
        str2 = "resolution";
        jSONObject.put("resolution", r3222222[1] + "x" + r3222222[r2]);
        return true;
    }
}
