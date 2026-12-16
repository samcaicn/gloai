package WV;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.util.function.Consumer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZH extends AbstractC1047fk {
    public static final boolean y;
    public static Float z;
    public final Context u;
    public final YH v;
    public final Display w;
    public WH x;

    static {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 31) {
            z2 = true;
        } else {
            z2 = false;
        }
        y = z2;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [WV.WH] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, WV.XH] */
    public ZH(Display display, boolean z2) {
        super(display.getDisplayId());
        boolean isHdrSdrRatioAvailable;
        Context createWindowContext;
        Display display2;
        if (y) {
            Context context = AbstractC0721ah.a;
            C1670pR a = C1670pR.a();
            try {
                createWindowContext = context.createWindowContext(display, 2, null);
                this.u = createWindowContext;
                a.close();
                YH yh = new YH(this);
                this.v = yh;
                createWindowContext.registerComponentCallbacks(yh);
                display2 = createWindowContext.getDisplay();
                this.w = display2;
                e();
            } catch (Throwable th) {
                try {
                    a.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } else {
            this.u = null;
            this.v = null;
            this.w = display;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            isHdrSdrRatioAvailable = this.w.isHdrSdrRatioAvailable();
            if (isHdrSdrRatioAvailable && !z2) {
                ?? r4 = new Consumer() { // from class: WV.WH
                    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
                    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
                    @Override // java.util.function.Consumer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void accept(java.lang.Object r19) {
                        /*
                            r18 = this;
                            r0 = r19
                            android.view.Display r0 = (android.view.Display) r0
                            r0 = r18
                            WV.ZH r0 = WV.ZH.this
                            android.view.Display r1 = r0.w
                            int r2 = android.os.Build.VERSION.SDK_INT
                            r3 = 34
                            if (r2 >= r3) goto L11
                            goto L1f
                        L11:
                            boolean r4 = r1.isHdr()
                            if (r4 == 0) goto L1f
                            boolean r4 = WV.UH.d(r1)
                            if (r4 == 0) goto L1f
                            r4 = 1
                            goto L20
                        L1f:
                            r4 = 0
                        L20:
                            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r4)
                            if (r2 >= r3) goto L2a
                            r1 = 0
                        L27:
                            r16 = r1
                            goto L33
                        L2a:
                            float r1 = WV.UH.a(r1)
                            java.lang.Float r1 = java.lang.Float.valueOf(r1)
                            goto L27
                        L33:
                            r13 = 0
                            r14 = 0
                            r1 = 0
                            r2 = 0
                            r3 = 0
                            r4 = 0
                            r5 = 0
                            r6 = 0
                            r7 = 0
                            r8 = 0
                            r9 = 0
                            r10 = 0
                            r11 = 0
                            r12 = 0
                            r17 = 0
                            r0.c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: WV.WH.accept(java.lang.Object):void");
                    }
                };
                this.x = r4;
                this.w.registerHdrSdrRatioChangedListener(new Object(), r4);
                return;
            }
        }
        this.x = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        r3 = r27.getDeviceProductInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b5, code lost:
    
        if (r14 == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.graphics.Rect r22, android.graphics.Insets r23, float r24, float r25, float r26, android.view.Display r27) {
        /*
            r21 = this;
            java.lang.Float r0 = WV.ZH.z
            r1 = 0
            if (r0 != 0) goto L2f
            WV.Ef r0 = WV.C0109Ef.d
            java.lang.String r2 = "force-device-scale-factor"
            java.lang.String r0 = r0.b(r2)
            if (r0 == 0) goto L28
            java.lang.Float r2 = java.lang.Float.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L18
            float r2 = r2.floatValue()     // Catch: java.lang.NumberFormatException -> L18
            goto L19
        L18:
            r2 = r1
        L19:
            int r3 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r3 > 0) goto L29
            java.lang.String r2 = "Ignoring invalid forced DIP scale: "
            java.lang.String r0 = r2.concat(r0)
            java.lang.String r2 = "cr_DisplayAndroid"
            android.util.Log.w(r2, r0)
        L28:
            r2 = r1
        L29:
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            WV.ZH.z = r0
        L2f:
            java.lang.Float r0 = WV.ZH.z
            float r0 = r0.floatValue()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L40
            java.lang.Float r0 = WV.ZH.z
            float r0 = r0.floatValue()
            goto L42
        L40:
            r0 = r24
        L42:
            int r1 = android.os.Build.VERSION.SDK_INT
            boolean r2 = r27.isWideColorGamut()
            android.view.Display$Mode r16 = r27.getMode()
            android.view.Display$Mode[] r3 = r27.getSupportedModes()
            r4 = 0
            if (r3 == 0) goto L5d
            int r5 = r3.length
            if (r5 <= 0) goto L5d
            java.util.List r3 = java.util.Arrays.asList(r3)
            r17 = r3
            goto L5f
        L5d:
            r17 = r4
        L5f:
            r3 = 31
            r5 = 1
            r6 = 0
            if (r1 < r3) goto L74
            android.hardware.display.DeviceProductInfo r3 = WV.TH.b(r27)
            if (r3 == 0) goto L74
            int r3 = WV.TH.a(r3)
            if (r3 != r5) goto L74
            r3 = r5
        L72:
            r7 = r4
            goto L76
        L74:
            r3 = r6
            goto L72
        L76:
            java.lang.String r4 = r27.getName()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Float r8 = java.lang.Float.valueOf(r25)
            java.lang.Float r9 = java.lang.Float.valueOf(r26)
            r10 = 24
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r11 = 8
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            int r12 = r27.getRotation()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r2)
            float r2 = r27.getRefreshRate()
            java.lang.Float r15 = java.lang.Float.valueOf(r2)
            r2 = 34
            if (r1 >= r2) goto Lab
            goto Lb8
        Lab:
            boolean r14 = r27.isHdr()
            if (r14 == 0) goto Lb8
            boolean r14 = WV.UH.d(r27)
            if (r14 == 0) goto Lb8
            goto Lb9
        Lb8:
            r5 = r6
        Lb9:
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r5)
            if (r1 >= r2) goto Lc2
            r19 = r7
            goto Lcc
        Lc2:
            float r1 = WV.UH.a(r27)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r19 = r1
        Lcc:
            java.lang.Boolean r20 = java.lang.Boolean.valueOf(r3)
            r14 = 0
            r3 = r21
            r5 = r22
            r6 = r23
            r7 = r0
            r3.c(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.ZH.d(android.graphics.Rect, android.graphics.Insets, float, float, float, android.view.Display):void");
    }

    public final void e() {
        WindowMetrics maximumWindowMetrics;
        Rect bounds;
        int systemBars;
        int displayCutout;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        Insets insetsIgnoringVisibility;
        Display display;
        Context context = this.u;
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
        bounds = maximumWindowMetrics.getBounds();
        systemBars = WindowInsets.Type.systemBars();
        displayCutout = WindowInsets.Type.displayCutout();
        currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(systemBars | displayCutout);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        boolean z2 = AbstractC0468Sb.a.m;
        Display display2 = this.w;
        if (z2 && C0109Ef.d.c("automotive-web-ui-scale-up-enabled")) {
            display2.getRealMetrics(displayMetrics);
            AbstractC1433lk.a(context, displayMetrics);
        } else if (AbstractC1276jH.b() && C0109Ef.d.c("xr-web-ui-scale-up-enabled")) {
            display2.getRealMetrics(displayMetrics);
            AbstractC1433lk.b(context, displayMetrics);
        }
        float f = displayMetrics.density;
        float f2 = displayMetrics.xdpi;
        float f3 = displayMetrics.ydpi;
        display = context.getDisplay();
        d(bounds, insetsIgnoringVisibility, f, f2, f3, display);
    }

    public final void f(Display display) {
        if (y) {
            e();
            return;
        }
        Point point = new Point();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealSize(point);
        display.getRealMetrics(displayMetrics);
        if (AbstractC0468Sb.a.m && C0109Ef.d.c("automotive-web-ui-scale-up-enabled")) {
            AbstractC1433lk.a(AbstractC0721ah.a, displayMetrics);
        } else if (AbstractC1276jH.b() && C0109Ef.d.c("xr-web-ui-scale-up-enabled")) {
            AbstractC1433lk.b(AbstractC0721ah.a, displayMetrics);
        }
        d(new Rect(0, 0, point.x, point.y), null, displayMetrics.density, displayMetrics.xdpi, displayMetrics.ydpi, display);
    }
}
