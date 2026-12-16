package org.chromium.ui.base;

import J.N;
import WV.AbstractC0655Zg;
import WV.AbstractC0721ah;
import WV.AbstractC1047fk;
import WV.AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH;
import WV.C0255Jv;
import WV.C1189hw;
import WV.C1261j2;
import WV.C1275jG;
import WV.C1299je;
import WV.C1339kG;
import WV.C1403lG;
import WV.C1767qy;
import WV.C1865sV;
import WV.InterfaceC0982ek;
import WV.K2;
import WV.L0;
import WV.M3;
import WV.Q6;
import WV.RunnableC1198i2;
import WV.TW;
import android.R;
import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.chromium.content_public.browser.InputTransferHandler;
import org.chromium.ui.permissions.PermissionCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WindowAndroid implements InterfaceC0982ek, View.OnAttachStateChangeListener {
    public static final C0255Jv n = new WeakReference(null);
    public C1189hw a;
    public long b;
    public final AbstractC1047fk c;
    public final C0255Jv d;
    public final M3 e;
    public L0 f;
    public ArrayList g;
    public final TW h;
    public final boolean i;
    public final AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH j;
    public final C1403lG k;
    public final C1403lG l;
    public final boolean m;

    /* JADX WARN: Type inference failed for: r4v4, types: [WV.Jv, java.lang.ref.WeakReference] */
    public WindowAndroid(C1299je c1299je, AbstractC1047fk abstractC1047fk) {
        int i;
        AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH;
        AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH2;
        WindowAndroid windowAndroid;
        int i2 = C1767qy.b;
        new HashSet();
        this.e = new M3();
        this.h = new TW();
        boolean z = true;
        this.i = true;
        this.k = new C1403lG();
        this.l = new C1403lG();
        new ArrayList();
        new C1275jG(0);
        this.d = new WeakReference(c1299je);
        this.c = abstractC1047fk;
        abstractC1047fk.a.put(this, null);
        int i3 = Build.VERSION.SDK_INT;
        UiModeManager uiModeManager = (UiModeManager) c1299je.getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            z = false;
        }
        this.m = z;
        e();
        if (!Build.VERSION.RELEASE.equals("8.0.0") && AbstractC0721ah.a(c1299je) != null) {
            attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH = null;
            i = i3;
            abstractC1047fk.c(null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(c1299je.getResources().getConfiguration().isScreenWideColorGamut()), null, null, null, null, null, null);
        } else {
            i = i3;
            attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH = null;
        }
        if (i >= 32) {
            if (c() == null) {
                windowAndroid = this;
                attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH2 = attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH;
            } else {
                windowAndroid = this;
                attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH2 = new AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH(windowAndroid);
            }
            windowAndroid.j = attachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH2;
        }
    }

    public C0255Jv a() {
        return n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Window c() {
        Activity a = AbstractC0721ah.a((Context) this.d.get());
        if (a != null && !a.isFinishing()) {
            return a.getWindow();
        }
        return null;
    }

    public final boolean canRequestPermission(String str) {
        boolean isPermissionRevokedByPolicy;
        boolean shouldShowRequestPermissionRationale;
        L0 l0 = this.f;
        if (l0 != null) {
            if (l0.a(str)) {
                return true;
            }
            Activity activity = (Activity) l0.d.get();
            if (activity == null) {
                isPermissionRevokedByPolicy = false;
            } else {
                isPermissionRevokedByPolicy = activity.getPackageManager().isPermissionRevokedByPolicy(str, activity.getPackageName());
            }
            if (isPermissionRevokedByPolicy) {
                return false;
            }
            Activity activity2 = (Activity) l0.d.get();
            if (activity2 == null) {
                shouldShowRequestPermissionRationale = false;
            } else {
                shouldShowRequestPermissionRationale = activity2.shouldShowRequestPermissionRationale(str);
            }
            if (shouldShowRequestPermissionRationale) {
                SharedPreferences.Editor edit = AbstractC0655Zg.a.edit();
                edit.remove("HasRequestedAndroidPermission::" + str);
                edit.apply();
                return true;
            }
            SharedPreferences sharedPreferences = AbstractC0655Zg.a;
            return !sharedPreferences.getBoolean("HasRequestedAndroidPermission::" + str, false);
        }
        Log.w("cr_WindowAndroid", "Cannot determine the request permission state as the context is not an Activity");
        return false;
    }

    public final void clearNativePointer() {
        this.b = 0L;
    }

    @Override // WV.InterfaceC0982ek
    public final void d() {
        e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r0 = r0.getRootSurfaceControl();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void destroy() {
        /*
            r4 = this;
            WV.fk r0 = r4.c
            java.util.WeakHashMap r0 = r0.a
            r0.remove(r4)
            long r0 = r4.b
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L14
            r2 = 140(0x8c, float:1.96E-43)
            J.N.VJO(r2, r0, r4)
        L14:
            WV.TW r0 = r4.h
            WV.mj r1 = r0.a
            boolean r1 = r1.a
            if (r1 == 0) goto L1d
            goto L46
        L1d:
            java.util.HashSet r1 = new java.util.HashSet
            java.util.HashMap r2 = r0.c
            java.util.Set r2 = r2.keySet()
            r1.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L2c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r1.next()
            WV.UW r2 = (WV.UW) r2
            r2.a(r0)
            goto L2c
        L3c:
            r1 = 0
            r0.c = r1
            r0.b = r1
            WV.mj r0 = r0.a
            r1 = 1
            r0.a = r1
        L46:
            WV.M3 r0 = r4.e
            r0.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 32
            if (r0 < r1) goto L74
            WV.eH r4 = r4.j
            if (r4 == 0) goto L74
            r4.a()
            boolean r0 = r4.c
            if (r0 != 0) goto L5d
            goto L74
        L5d:
            java.lang.ref.WeakReference r0 = r4.b
            java.lang.Object r0 = r0.get()
            android.view.Window r0 = (android.view.Window) r0
            if (r0 != 0) goto L68
            goto L74
        L68:
            android.view.AttachedSurfaceControl r0 = WV.AbstractC0824cH.a(r0)
            if (r0 == 0) goto L74
            WV.AbstractC0889dH.c(r0, r4)
            r0 = 0
            r4.c = r0
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.ui.base.WindowAndroid.destroy():void");
    }

    public final void e() {
        AbstractC1047fk abstractC1047fk = this.c;
        Display.Mode mode = abstractC1047fk.m;
        List list = abstractC1047fk.n;
        if (mode != null && list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                if (mode.equals(list.get(i))) {
                    arrayList.add((Display.Mode) list.get(i));
                } else if (mode.getPhysicalWidth() == ((Display.Mode) list.get(i)).getPhysicalWidth() && mode.getPhysicalHeight() == ((Display.Mode) list.get(i)).getPhysicalHeight() && mode.getRefreshRate() != ((Display.Mode) list.get(i)).getRefreshRate()) {
                    arrayList.add((Display.Mode) list.get(i));
                }
            }
            if (!arrayList.equals(this.g)) {
                this.g = arrayList;
                long j = this.b;
                if (j != 0) {
                    N.VJOO(30, j, this, getSupportedRefreshRates());
                }
            }
        }
    }

    public final void g(String[] strArr, PermissionCallback permissionCallback) {
        L0 l0 = this.f;
        if (l0 != null) {
            int i = l0.c;
            int i2 = i + 1000;
            l0.c = (i + 1) % 100;
            SparseArray sparseArray = l0.b;
            sparseArray.put(i2, new C1261j2(l0, strArr, permissionCallback));
            Activity activity = (Activity) l0.d.get();
            if (activity == null) {
                sparseArray.delete(i2);
                l0.a.post(new RunnableC1198i2(l0, strArr, permissionCallback));
                return;
            }
            activity.requestPermissions(strArr, i2);
            for (String str : strArr) {
                if (TextUtils.equals(str, "android.permission.POST_NOTIFICATIONS")) {
                    AbstractC0655Zg.a.edit().putLong("AndroidPermissionRequestTimestamp::android.permission.POST_NOTIFICATIONS", System.currentTimeMillis()).apply();
                    return;
                }
            }
            return;
        }
        Log.w("cr_WindowAndroid", "Cannot request permissions as the context is not an Activity");
    }

    public final long getNativeModalDialogManagerBridge() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long getNativePointer() {
        float f;
        boolean isWideColorGamut;
        if (this.b == 0) {
            int i = this.c.b;
            TypedValue typedValue = new TypedValue();
            Context context = (Context) this.d.get();
            if (context != null && context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                f = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                f = 0.0f;
            }
            Window c = c();
            if (c == null) {
                isWideColorGamut = false;
            } else {
                isWideColorGamut = c.isWideColorGamut();
            }
            long JFIOZ = N.JFIOZ(0, f, i, this, isWideColorGamut);
            this.b = JFIOZ;
            N.VJOZ(26, JFIOZ, this, false);
        }
        return this.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        r0 = r0.getRootSurfaceControl();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getOverlayTransform() {
        /*
            r9 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 32
            r2 = 5
            r3 = 6
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r0 < r1) goto L40
            WV.eH r0 = r9.j
            if (r0 == 0) goto L40
            java.lang.ref.WeakReference r0 = r0.b
            java.lang.Object r0 = r0.get()
            android.view.Window r0 = (android.view.Window) r0
            if (r0 != 0) goto L1c
            goto L40
        L1c:
            android.view.AttachedSurfaceControl r0 = WV.AbstractC0824cH.a(r0)
            if (r0 != 0) goto L23
            goto L40
        L23:
            int r0 = WV.AbstractC0889dH.a(r0)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L3f
            if (r0 == r7) goto L3d
            if (r0 == r6) goto L3b
            if (r0 == r5) goto L39
            if (r0 == r4) goto L37
            r1 = 7
            if (r0 == r1) goto L35
            goto L40
        L35:
            r8 = r3
            goto L40
        L37:
            r8 = r4
            goto L40
        L39:
            r8 = r2
            goto L40
        L3b:
            r8 = r5
            goto L40
        L3d:
            r8 = r6
            goto L40
        L3f:
            r8 = r7
        L40:
            if (r8 != 0) goto L50
            WV.fk r9 = r9.c
            int r9 = r9.k
            if (r9 == r7) goto L4f
            if (r9 == r6) goto L4e
            if (r9 == r5) goto L4d
            return r7
        L4d:
            return r3
        L4e:
            return r2
        L4f:
            return r4
        L50:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.ui.base.WindowAndroid.getOverlayTransform():int");
    }

    public final int[] getProgressBarConfig() {
        int[] iArr = new int[5];
        Arrays.fill(iArr, 0);
        return iArr;
    }

    public final float getRefreshRate() {
        return this.c.l;
    }

    public final float[] getSupportedRefreshRates() {
        ArrayList arrayList = this.g;
        if (arrayList != null && this.m) {
            float[] fArr = new float[arrayList.size()];
            for (int i = 0; i < this.g.size(); i++) {
                fArr[i] = ((Display.Mode) this.g.get(i)).getRefreshRate();
            }
            return fArr;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(android.content.Intent r5, WV.M00 r6, java.lang.Integer r7) {
        /*
            r4 = this;
            WV.hw r4 = r4.a
            r0 = 0
            if (r4 != 0) goto L9
            java.lang.String.valueOf(r5)
            return r0
        L9:
            int r1 = r4.b
            int r2 = r1 + 1000
            r3 = 1
            int r1 = r1 + r3
            int r1 = r1 % 100
            r4.b = r1
            WV.O0 r1 = r4.c
            WV.Jv r1 = r1.a
            java.lang.Object r1 = r1.get()
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 != 0) goto L20
            goto L40
        L20:
            r1.startActivityForResult(r5, r2)     // Catch: android.content.ActivityNotFoundException -> L40
            android.util.SparseArray r5 = r4.a
            r5.put(r2, r6)
            java.util.HashMap r4 = r4.d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            if (r7 != 0) goto L32
            r6 = 0
            goto L3c
        L32:
            android.content.Context r6 = WV.AbstractC0721ah.a
            int r7 = r7.intValue()
            java.lang.String r6 = r6.getString(r7)
        L3c:
            r4.put(r5, r6)
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 < 0) goto L44
            r0 = r3
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.ui.base.WindowAndroid.h(android.content.Intent, WV.M00, java.lang.Integer):boolean");
    }

    public final boolean hasPermission(String str) {
        L0 l0 = this.f;
        if (l0 != null) {
            return l0.a(str);
        }
        if (K2.a(AbstractC0721ah.a, str, Process.myPid(), Process.myUid()) == 0) {
            return true;
        }
        return false;
    }

    @Override // WV.InterfaceC0982ek
    public final void j(float f) {
        long j = this.b;
        if (j != 0) {
            N.VFJO(2, f, j, this);
        }
    }

    public final void onSelectionHandlesStateChanged(boolean z) {
        C1403lG c1403lG = this.l;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((InputTransferHandler) a.next()).getClass();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getWindowToken();
    }

    @Override // WV.InterfaceC0982ek
    public final void q() {
        e();
    }

    public final void setPreferredRefreshRate(float f) {
        if (this.i && this.g != null && this.m) {
            int i = 0;
            if (f != 0.0f) {
                Display.Mode mode = null;
                float f2 = Float.MAX_VALUE;
                for (int i2 = 0; i2 < this.g.size(); i2++) {
                    Display.Mode mode2 = (Display.Mode) this.g.get(i2);
                    float abs = Math.abs(f - mode2.getRefreshRate());
                    if (abs < f2) {
                        mode = mode2;
                        f2 = abs;
                    }
                }
                if (mode != null && f2 <= 2.0f) {
                    i = mode.getModeId();
                } else {
                    Log.e("cr_WindowAndroid", "Refresh rate not supported : " + f);
                }
            }
            Window c = c();
            if (c != null) {
                WindowManager.LayoutParams attributes = c.getAttributes();
                if (attributes.preferredDisplayModeId != i) {
                    attributes.preferredDisplayModeId = i;
                    c.setAttributes(attributes);
                }
            }
        }
    }

    public final void setWideColorEnabled(boolean z) {
        Window c = c();
        if (c == null) {
            return;
        }
        c.setColorMode(z ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showToast(String str) {
        Context context = (Context) this.d.get();
        if (context != null) {
            C1865sV.b(0, context, str).c();
        }
    }

    public void b() {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
