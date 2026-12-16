package org.chromium.content.browser.selection;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC0763bK;
import WV.AbstractC0827cK;
import WV.AbstractC0955eJ;
import WV.AbstractC1192hz;
import WV.AbstractC1276jH;
import WV.AbstractC1427le;
import WV.AbstractC1468mH;
import WV.AbstractC1663pK;
import WV.AbstractC1727qK;
import WV.AbstractC1960u;
import WV.AbstractC2150wy;
import WV.AbstractC2236yI;
import WV.C0649Za;
import WV.C0702aO;
import WV.C0826cJ;
import WV.C1085gJ;
import WV.C1275jG;
import WV.C1278jJ;
import WV.C1299je;
import WV.C1342kJ;
import WV.C1470mJ;
import WV.C1550nZ;
import WV.C1670pR;
import WV.C1867sX;
import WV.C1958ty;
import WV.C2086vy;
import WV.C2300zI;
import WV.CW;
import WV.H0;
import WV.H6;
import WV.InterfaceC1764qv;
import WV.InterfaceC1803rX;
import WV.InterfaceC2108wI;
import WV.InterfaceC2124wY;
import WV.J0;
import WV.P00;
import WV.PA;
import WV.PN;
import WV.PP;
import WV.Q00;
import WV.QA;
import WV.RN;
import WV.SN;
import WV.TA;
import WV.TJ;
import WV.TP;
import WV.U5;
import WV.UA;
import WV.UJ;
import WV.UN;
import WV.UP;
import WV.VN;
import WV.W8;
import WV.WJ;
import WV.WK;
import WV.WN;
import WV.X8;
import WV.XJ;
import WV.YJ;
import WV.YN;
import android.R;
import android.animation.Animator;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.ActionMode;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.textclassifier.SelectionEvent;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.widget.ListView;
import android.widget.Magnifier;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;
import org.chromium.content.browser.GestureListenerManagerImpl;
import org.chromium.content.browser.RenderWidgetHostViewImpl;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.ui.base.ViewAndroidDelegate;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SelectionPopupControllerImpl extends J0 implements InterfaceC1764qv, P00, InterfaceC2108wI, InterfaceC2124wY, InterfaceC1803rX {
    public static final /* synthetic */ int O = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public X8 E;
    public SmartSelectionClient F;
    public PP G;
    public C2300zI H;
    public PN I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12J;
    public U5 K;
    public TA L;
    public RN M;
    public final HashMap N;
    public Context c;
    public WindowAndroid d;
    public final WebContentsImpl e;
    public H0 f;
    public RenderFrameHost g;
    public long h;
    public final C0702aO i;
    public final YN k;
    public ViewGroup l;
    public ActionMode m;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public String y;
    public int z;
    public final Rect j = new Rect();
    public final C1275jG n = new C1275jG();
    public final Handler b = new Handler();

    public SelectionPopupControllerImpl(WebContents webContents) {
        WebContentsImpl webContentsImpl = (WebContentsImpl) webContents;
        this.e = webContentsImpl;
        this.H = null;
        this.c = webContentsImpl.v();
        this.d = webContentsImpl.O();
        ViewAndroidDelegate H = webContentsImpl.H();
        if (H != null) {
            this.l = H.b;
            H.d.b(this);
        }
        this.o = 7;
        this.k = new YN(this);
        Q00 c = Q00.c(webContentsImpl);
        if (c != null) {
            c.a(this);
        }
        this.h = N.JOO(9, this, webContentsImpl);
        ImeAdapterImpl a = ImeAdapterImpl.a(webContentsImpl);
        if (a != null) {
            a.i.add(this);
        }
        this.i = new C0702aO(this);
        this.y = "";
        this.N = new HashMap();
        if (this.H == null) {
            this.H = C2300zI.a(this.e);
        }
        this.H.a.add(this);
        this.f = J0.a;
    }

    public static Rect createJavaRect(int i, int i2, int i3, int i4) {
        return new Rect(i, i2, i3, i4);
    }

    private Context getContext() {
        return this.c;
    }

    public static SelectionPopupControllerImpl k(WebContents webContents) {
        C1550nZ a;
        C1867sX c1867sX;
        WebContentsImpl webContentsImpl = (WebContentsImpl) webContents;
        InterfaceC1803rX interfaceC1803rX = null;
        if (webContentsImpl.k) {
            H6 h6 = webContentsImpl.i;
            if (h6 == null || (a = h6.a()) == null) {
                c1867sX = null;
            } else {
                c1867sX = a.a;
            }
            if (c1867sX != null) {
                InterfaceC1803rX b = c1867sX.b(SelectionPopupControllerImpl.class);
                if (b == null) {
                    SelectionPopupControllerImpl selectionPopupControllerImpl = new SelectionPopupControllerImpl(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(SelectionPopupControllerImpl.class, selectionPopupControllerImpl);
                    b = c1867sX.b(SelectionPopupControllerImpl.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) SelectionPopupControllerImpl.class.cast(b);
            }
        }
        return (SelectionPopupControllerImpl) interfaceC1803rX;
    }

    public static Rect s(Rect rect, float f) {
        return new Rect((int) (rect.left * f), (int) (rect.top * f), (int) (rect.right * f), (int) (rect.bottom * f));
    }

    public static String z(int i, String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= i) {
            Log.w("cr_SelectionPopupCtlr", "Truncating oversized query (" + str.length() + ").");
            return AbstractC1960u.a(str.substring(0, i), "…");
        }
        return str;
    }

    public final void A() {
        Context context;
        String packageName;
        int c;
        int i;
        PopupWindow popupWindow;
        if (this.f != J0.a && this.l != null && p() == 0) {
            boolean z = false;
            if (v() && (!v() || this.m.getType() != 1)) {
                try {
                    this.m.invalidate();
                } catch (NullPointerException e) {
                    Log.w("cr_SelectionPopupCtlr", "Ignoring NPE from ActionMode.invalidate() as workaround for L", e);
                }
                u(false);
                return;
            }
            X8 x8 = this.E;
            if (x8 != null && (popupWindow = x8.a) != null) {
                popupWindow.dismiss();
            }
            long j = this.h;
            if (j != 0) {
                N.VJOZ(17, j, this, false);
            }
            h();
            ActionMode startActionMode = this.l.startActionMode(this.f, 1);
            if (startActionMode != null && (c = AbstractC1468mH.c((packageName = (context = this.c).getPackageName()))) != -1 && (i = context.getApplicationInfo().targetSdkVersion) >= 23 && i <= 24 && "com.lge.email".equals(packageName) && c <= 67502100) {
                Log.w("cr_Ime", "Working around action mode LG Email bug in WebView (http://crbug.com/651706). APK name: com.lge.email, versionCode: " + c);
                try {
                    C1958ty c1958ty = new C1958ty((ActionMode.Callback2) AbstractC2150wy.a(startActionMode, "mCallback"));
                    Field declaredField = startActionMode.getClass().getDeclaredField("mCallback");
                    declaredField.setAccessible(true);
                    declaredField.set(startActionMode, c1958ty);
                    Object a = AbstractC2150wy.a(startActionMode, "mFloatingToolbar");
                    Object a2 = AbstractC2150wy.a(a, "mPopup");
                    ViewGroup viewGroup = (ViewGroup) AbstractC2150wy.a(a2, "mContentContainer");
                    PopupWindow popupWindow2 = (PopupWindow) AbstractC2150wy.a(a2, "mPopupWindow");
                    Method declaredMethod = a.getClass().getDeclaredMethod("createExitAnimation", View.class, Integer.TYPE, Animator.AnimatorListener.class);
                    declaredMethod.setAccessible(true);
                    Object invoke = declaredMethod.invoke(null, viewGroup, 150, new C2086vy(popupWindow2, viewGroup));
                    Field declaredField2 = a2.getClass().getDeclaredField("mDismissAnimation");
                    declaredField2.setAccessible(true);
                    declaredField2.set(a2, invoke);
                } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException unused) {
                } catch (Exception e2) {
                    Log.w("cr_Ime", "Error occurred during LGEmailActionModeWorkaround: ", e2);
                }
            }
            this.m = startActionMode;
            if (v() && this.B) {
                z = true;
            }
            this.n.a(Boolean.valueOf(z));
            this.x = true;
            if (!v() && this.B) {
                g();
            }
        }
    }

    public final void B(int i, int i2) {
        WebContentsImpl webContentsImpl = this.e;
        if (webContentsImpl.B() != null) {
            RenderWidgetHostViewImpl B = webContentsImpl.B();
            long j = B.a;
            if (j != 0) {
                N.VIIJO(0, i, i2, j, B);
                return;
            }
            throw new IllegalStateException("Native RenderWidgetHostViewAndroid already destroyed", B.b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v20, types: [WV.bJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23, types: [WV.bJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void C() {
        Display display;
        Context createWindowContext;
        boolean z;
        boolean z2;
        int i;
        CharSequence charSequence;
        String str;
        String str2;
        int i2;
        PopupWindow popupWindow;
        int p = p();
        if (p != 0) {
            int i3 = 1;
            if (p == 1 && p() == 1) {
                h();
                X8 x8 = this.E;
                if (x8 != null && (popupWindow = x8.a) != null) {
                    popupWindow.dismiss();
                }
                long j = this.h;
                if (j != 0) {
                    N.VJOZ(17, j, this, true);
                }
                WK wk = this.e.h;
                float f = wk.j;
                int i4 = (int) (this.v * f);
                int i5 = (int) ((this.w * f) + wk.k);
                QA qa = new QA();
                int i6 = 0;
                if (this.E != null) {
                    Iterator it = ((TreeSet) n()).iterator();
                    int i7 = 0;
                    while (it.hasNext()) {
                        SN sn = (SN) it.next();
                        Iterator it2 = sn.c.iterator();
                        ?? r9 = i6;
                        while (it2.hasNext()) {
                            UN un = (UN) it2.next();
                            if (un.l && un.a(this.c) != null) {
                                r9 = i3;
                            } else {
                                r9 = i6;
                            }
                            if (r9 != 0) {
                                break;
                            }
                        }
                        if (i7 > 0) {
                            i = i3;
                        } else {
                            i = i6;
                        }
                        Iterator it3 = sn.c.iterator();
                        int i8 = i6;
                        while (it3.hasNext()) {
                            UN un2 = (UN) it3.next();
                            if (un2.l) {
                                int i9 = i8 + 1;
                                if (i8 == 0 && i != 0) {
                                    this.E.getClass();
                                    qa.b(new PA(i6, new C1470mJ(C1470mJ.a(new AbstractC0955eJ[i6]))));
                                }
                                Context context = this.c;
                                int i10 = un2.c;
                                if (i10 != 0) {
                                    charSequence = context.getString(i10);
                                } else {
                                    charSequence = un2.d;
                                }
                                X8 x82 = this.E;
                                if (charSequence != null) {
                                    str = charSequence.toString();
                                } else {
                                    str = null;
                                }
                                CharSequence charSequence2 = un2.i;
                                if (charSequence2 != null) {
                                    str2 = charSequence2.toString();
                                } else {
                                    str2 = null;
                                }
                                int i11 = i6;
                                Drawable a = un2.a(this.c);
                                x82.getClass();
                                int i12 = i5;
                                C0826cJ c0826cJ = new C0826cJ(AbstractC1192hz.p);
                                c0826cJ.a(AbstractC1192hz.b, str);
                                c0826cJ.a(AbstractC1192hz.c, str2);
                                c0826cJ.b(AbstractC1192hz.g, sn.a);
                                c0826cJ.b(AbstractC1192hz.h, un2.e);
                                c0826cJ.a(AbstractC1192hz.e, a);
                                C1278jJ c1278jJ = AbstractC1192hz.k;
                                ?? obj = new Object();
                                obj.a = true;
                                HashMap hashMap = c0826cJ.a;
                                hashMap.put(c1278jJ, obj);
                                c0826cJ.a(AbstractC1192hz.i, un2.j);
                                c0826cJ.a(AbstractC1192hz.j, un2.k);
                                C1085gJ c1085gJ = AbstractC1192hz.o;
                                ?? obj2 = new Object();
                                obj2.a = r9;
                                hashMap.put(c1085gJ, obj2);
                                c0826cJ.b(AbstractC1192hz.m, AbstractC0827cK.e);
                                C1342kJ c1342kJ = AbstractC1192hz.l;
                                if (un2.m) {
                                    i2 = TJ.n;
                                } else {
                                    i2 = i11;
                                }
                                c0826cJ.b(c1342kJ, i2);
                                qa.b(new PA(1, new C1470mJ(hashMap)));
                                i8 = i9;
                                i6 = i11;
                                i5 = i12;
                            }
                        }
                        i7++;
                        i3 = 1;
                    }
                }
                int i13 = i5;
                int i14 = i6;
                final X8 x83 = this.E;
                VN vn = new VN(this, x83);
                Context context2 = this.c;
                ViewGroup viewGroup = this.l;
                int i15 = Build.VERSION.SDK_INT;
                if (i15 < 34) {
                    x83.getClass();
                    return;
                }
                PopupWindow popupWindow2 = x83.a;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
                int[] iArr = new int[2];
                viewGroup.getLocationInWindow(iArr);
                int i16 = i4 + iArr[i14];
                int i17 = i13 + iArr[1];
                C1670pR a2 = C1670pR.a();
                try {
                    if (i15 >= 30) {
                        try {
                            display = context2.getDisplay();
                        } catch (UnsupportedOperationException unused) {
                            display = null;
                        }
                        if (display == null) {
                            display = ((DisplayManager) AbstractC0721ah.a.getSystemService("display")).getDisplay(i14);
                        }
                    } else {
                        display = ((WindowManager) context2.getSystemService("window")).getDefaultDisplay();
                    }
                    createWindowContext = context2.createWindowContext(display, 2, null);
                    C1299je a3 = AbstractC1427le.a(createWindowContext);
                    a2.close();
                    View inflate = ((LayoutInflater) a3.getSystemService("layout_inflater")).inflate(YJ.H, (ViewGroup) null);
                    C0649Za c0649Za = new C0649Za(a3, qa, inflate, (ListView) inflate.findViewById(WJ.q0), new W8(vn));
                    int[] a4 = CW.a(c0649Za.b, c0649Za.a);
                    View view = c0649Za.c;
                    int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                    int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                    int i18 = a4[0] + paddingRight;
                    a4[0] = i18;
                    a4[1] = a4[1] + paddingBottom;
                    int min = Math.min(Math.max(context2.getResources().getDimensionPixelSize(UJ.A), i18), context2.getResources().getDimensionPixelSize(UJ.z));
                    int i19 = a4[1];
                    if (viewGroup.getRight() - i16 >= min) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && i16 - viewGroup.getLeft() < min) {
                        x83.a = null;
                        return;
                    }
                    if (viewGroup.getBottom() - i17 >= i19) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 && i17 - viewGroup.getTop() < i19) {
                        x83.a = null;
                        return;
                    }
                    if (!z) {
                        i16 -= min;
                    }
                    if (!z2) {
                        i17 -= i19;
                    }
                    PopupWindow popupWindow3 = new PopupWindow(view, min, i19, true);
                    x83.a = popupWindow3;
                    popupWindow3.setAnimationStyle(R.style.Animation.Dialog);
                    x83.a.setElevation(context2.getResources().getDimensionPixelSize(UJ.y));
                    x83.a.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: WV.V8
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            X8.this.a = null;
                        }
                    });
                    x83.a.setFocusable(true);
                    try {
                        x83.a.showAtLocation(viewGroup, 0, i16, i17);
                        return;
                    } catch (WindowManager.BadTokenException unused2) {
                        Log.e("cr_AwSelectionDropdown", "Could not show text selection drop-down. Did you pass the Activity Context to the WebView constructor?");
                        x83.a = null;
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        a2.close();
                    } catch (Throwable unused3) {
                    }
                    throw th;
                }
            }
            return;
        }
        A();
    }

    public final void D(boolean z) {
        C1550nZ a;
        C1867sX c1867sX;
        boolean z2 = !z;
        long j = this.h;
        if (j != 0) {
            N.VJOZ(18, j, this, z2);
        }
        if (z) {
            restoreSelectionPopupsIfNecessary();
            return;
        }
        h();
        if (this.H == null) {
            WebContentsImpl webContentsImpl = this.e;
            InterfaceC1803rX interfaceC1803rX = null;
            if (webContentsImpl.k) {
                H6 h6 = webContentsImpl.i;
                if (h6 == null || (a = h6.a()) == null) {
                    c1867sX = null;
                } else {
                    c1867sX = a.a;
                }
                if (c1867sX != null) {
                    InterfaceC1803rX b = c1867sX.b(C2300zI.class);
                    if (b == null) {
                        C2300zI c2300zI = new C2300zI();
                        c1867sX.a();
                        c1867sX.a.put(C2300zI.class, c2300zI);
                        b = c1867sX.b(C2300zI.class);
                    }
                    interfaceC1803rX = (InterfaceC1803rX) C2300zI.class.cast(b);
                }
            }
            this.H = (C2300zI) interfaceC1803rX;
        }
        this.H.b();
    }

    @Override // WV.InterfaceC2124wY
    public final void a(ViewGroup viewGroup) {
        if (v()) {
            i();
        }
        this.x = true;
        if (viewGroup != null) {
            viewGroup.setClickable(true);
        }
        this.l = viewGroup;
        this.L = null;
    }

    @Override // WV.InterfaceC1764qv
    public final void c(boolean z, boolean z2) {
        if (!z && w()) {
            i();
        }
        if (z != this.q || z2 != this.r) {
            this.q = z;
            this.r = z2;
            if (v()) {
                this.m.invalidate();
            }
        }
    }

    @Override // WV.InterfaceC2108wI
    public final void e() {
        i();
    }

    public final void g() {
        WebContentsImpl webContentsImpl = this.e;
        if (webContentsImpl != null && this.f != J0.a) {
            if (!webContentsImpl.z()) {
                N.VJ(62, webContentsImpl.b);
            }
            this.I = null;
            boolean z = false;
            this.B = false;
            if (v() && this.B) {
                z = true;
            }
            this.n.a(Boolean.valueOf(z));
        }
    }

    public final void h() {
        this.x = false;
        i();
    }

    public final void hidePopupsAndPreserveSelection() {
        h();
        if (this.H == null) {
            this.H = C2300zI.a(this.e);
        }
        this.H.b();
    }

    public final void i() {
        boolean z = false;
        this.p = false;
        this.b.removeCallbacks(this.k);
        if (v()) {
            this.m.finish();
            this.m = null;
            if (v() && this.B) {
                z = true;
            }
            this.n.a(Boolean.valueOf(z));
        }
    }

    @Override // WV.P00
    public final void l(WindowAndroid windowAndroid) {
        C2300zI c2300zI;
        if (windowAndroid == null) {
            this.x = true;
            i();
            WebContentsImpl webContentsImpl = this.e;
            if (webContentsImpl.B() != null) {
                RenderWidgetHostViewImpl B = webContentsImpl.B();
                long j = B.a;
                if (j != 0) {
                    N.VJO(82, j, B);
                }
            }
            WebContentsImpl webContentsImpl2 = this.e;
            if (webContentsImpl2 != null && (c2300zI = (C2300zI) webContentsImpl2.A(C2300zI.class, AbstractC2236yI.a)) != null) {
                c2300zI.b();
            }
            g();
            this.c = null;
            this.d = null;
            return;
        }
        this.d = windowAndroid;
        this.c = this.e.v();
        this.L = null;
        i();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, WV.TA] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, WV.UA] */
    public final TA m() {
        TA ta = this.L;
        if (ta != null) {
            return ta;
        }
        WN wn = new WN(this);
        ?? obj = new Object();
        obj.b = wn;
        ?? obj2 = new Object();
        obj2.a = obj;
        obj2.a();
        obj2.h = -1.0f;
        obj2.i = -1.0f;
        this.L = obj2;
        return obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0070, code lost:
    
        if (r2 == false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x032d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0491 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023d A[LOOP:0: B:97:0x023b->B:98:0x023d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.SortedSet n() {
        /*
            Method dump skipped, instructions count: 1485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.content.browser.selection.SelectionPopupControllerImpl.n():java.util.SortedSet");
    }

    public final void nativeSelectionPopupControllerDestroyed() {
        this.h = 0L;
    }

    @Override // WV.InterfaceC0982ek
    public final void o(int i) {
        if (v()) {
            hidePopupsAndPreserveSelection();
            A();
        }
    }

    @Override // WV.P00
    public final void onAttachedToWindow() {
        D(true);
    }

    @Override // WV.P00
    public final void onDetachedFromWindow() {
        D(false);
    }

    public final void onDragUpdate(int i, float f, float f2) {
        if (i == 2 && Build.VERSION.SDK_INT < 31) {
            return;
        }
        m();
        WK wk = this.e.h;
        float f3 = wk.j;
        float f4 = f * f3;
        float f5 = (f2 * f3) + wk.k;
        TA m = m();
        UA ua = m.a;
        if (ua.b.a.l != null) {
            if (m.c && f5 != m.i) {
                if (m.b.isRunning()) {
                    m.b.cancel();
                    m.a();
                    m.f = m.d;
                    m.g = m.e;
                } else {
                    m.f = m.h;
                    m.g = m.i;
                }
                m.b.start();
            } else if (!m.b.isRunning()) {
                ua.a(f4, f5);
            }
            m.h = f4;
            m.i = f5;
            m.c = true;
        }
    }

    public final void onSelectionChanged(String str) {
        if ((TextUtils.isEmpty(str) && this.B) || this.C) {
            PP pp = this.G;
            if (pp != null) {
                pp.c(this.y, this.z, 107, null);
            }
            h();
        }
        this.y = str;
        this.C = false;
    }

    public final void onSelectionEvent(int i, int i2, int i3, int i4, int i5) {
        ViewGroup viewGroup;
        boolean z;
        ViewGroup viewGroup2;
        if (i2 == i4) {
            i4++;
        }
        if (i3 == i5) {
            i5++;
        }
        WebContentsImpl webContentsImpl = this.e;
        Object[] objArr = null;
        Rect rect = this.j;
        switch (i) {
            case 0:
                rect.set(i2, i3, i4, i5);
                break;
            case 1:
                rect.set(i2, i3, i4, i5);
                if (v()) {
                    this.m.invalidateContentRect();
                }
                if (this.A && (viewGroup = this.l) != null) {
                    viewGroup.performHapticFeedback(9);
                    break;
                }
                break;
            case 2:
                this.y = "";
                this.z = 0;
                this.B = false;
                if (v() && this.B) {
                    z = true;
                } else {
                    z = false;
                }
                this.n.a(Boolean.valueOf(z));
                this.x = false;
                rect.setEmpty();
                SmartSelectionClient smartSelectionClient = this.F;
                if (smartSelectionClient != null) {
                    long j = smartSelectionClient.a;
                    if (j != 0) {
                        N.VJO(108, j, smartSelectionClient);
                    }
                    UP up = smartSelectionClient.b;
                    TP tp = up.c;
                    if (tp != null) {
                        tp.a(false);
                        up.c = null;
                    }
                }
                i();
                Object[] objArr2 = {new Rect(0, 0, 0, 0)};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr2[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                List<Rect> unmodifiableList = Collections.unmodifiableList(arrayList);
                ViewGroup viewGroup3 = this.l;
                if (viewGroup3 != null) {
                    viewGroup3.setSystemGestureExclusionRects(unmodifiableList);
                    break;
                }
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                u(true);
                this.A = true;
                break;
            case 4:
                B(i2, i5);
                m();
                TA m = m();
                UA ua = m.a;
                Magnifier magnifier = ua.a;
                if (magnifier != null) {
                    magnifier.dismiss();
                    ua.a = null;
                }
                m.b.cancel();
                m.c = false;
                this.A = false;
                long j2 = this.h;
                if (j2 != 0) {
                    objArr = (Object[]) N.OJO(16, j2, this);
                }
                if (objArr != null) {
                    Rect rect2 = (Rect) objArr[0];
                    Rect rect3 = (Rect) objArr[1];
                    float f = webContentsImpl.h.j;
                    Rect s = s(rect2, f);
                    s.offset(0, (int) webContentsImpl.h.k);
                    Rect s2 = s(rect3, f);
                    s2.offset(0, (int) webContentsImpl.h.k);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(s);
                    arrayList2.add(s2);
                    ViewGroup viewGroup4 = this.l;
                    if (viewGroup4 != null) {
                        viewGroup4.setSystemGestureExclusionRects(arrayList2);
                        break;
                    }
                }
                break;
            case 5:
                rect.set(i2, i3, i4, i5);
                break;
            case 6:
                rect.set(i2, i3, i4, i5);
                if (!GestureListenerManagerImpl.c(webContentsImpl).k && w()) {
                    A();
                } else {
                    i();
                }
                if (this.A && (viewGroup2 = this.l) != null) {
                    viewGroup2.performHapticFeedback(9);
                    break;
                }
                break;
            case 7:
                if (this.D) {
                    i();
                } else {
                    B(rect.left, rect.bottom);
                }
                this.D = false;
                break;
            case 8:
                if (w()) {
                    i();
                }
                if (!this.B) {
                    rect.setEmpty();
                    break;
                }
                break;
            case 9:
                this.D = w();
                hidePopupsAndPreserveSelection();
                this.A = true;
                break;
            case 10:
                if (this.D) {
                    B(rect.left, rect.bottom);
                }
                this.D = false;
                m();
                TA m2 = m();
                UA ua2 = m2.a;
                Magnifier magnifier2 = ua2.a;
                if (magnifier2 != null) {
                    magnifier2.dismiss();
                    ua2.a = null;
                }
                m2.b.cancel();
                m2.c = false;
                this.A = false;
                break;
        }
        SmartSelectionClient smartSelectionClient2 = this.F;
        if (smartSelectionClient2 != null) {
            float f2 = this.e.h.j;
            int i6 = rect.left;
            smartSelectionClient2.getClass();
        }
    }

    @Override // WV.P00
    public final void onWindowFocusChanged(boolean z) {
        if (v()) {
            this.m.onWindowFocusChanged(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p() {
        int integer;
        boolean z;
        if (this.l != null && this.E != null && this.u == 1) {
            Context context = (Context) this.d.d.get();
            if (context == null) {
                integer = 0;
            } else {
                integer = context.getResources().getInteger(XJ.a);
            }
            if (integer >= 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return 1;
            }
        }
        return 0;
    }

    @Override // WV.P00
    public final void r(boolean z) {
        C2300zI c2300zI;
        if (z) {
            restoreSelectionPopupsIfNecessary();
            return;
        }
        ImeAdapterImpl.a(this.e).p.setEmpty();
        if (this.f12J) {
            this.f12J = false;
            hidePopupsAndPreserveSelection();
            return;
        }
        this.x = true;
        i();
        WebContentsImpl webContentsImpl = this.e;
        if (webContentsImpl.B() != null) {
            RenderWidgetHostViewImpl B = webContentsImpl.B();
            long j = B.a;
            if (j != 0) {
                N.VJO(82, j, B);
            }
        }
        WebContentsImpl webContentsImpl2 = this.e;
        if (webContentsImpl2 != null && (c2300zI = (C2300zI) webContentsImpl2.A(C2300zI.class, AbstractC2236yI.a)) != null) {
            c2300zI.b();
        }
        g();
    }

    public final void renderWidgetHostViewChanged() {
        m();
        TA m = m();
        UA ua = m.a;
        Magnifier magnifier = ua.a;
        if (magnifier != null) {
            magnifier.dismiss();
            ua.a = null;
        }
        m.b.cancel();
        m.c = false;
    }

    public final void restoreSelectionPopupsIfNecessary() {
        if (this.B && !v() && p() == 0) {
            A();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, WV.QN] */
    public final void showSelectionMenu(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, String str, int i8, boolean z3, boolean z4, boolean z5, int i9, RenderFrameHost renderFrameHost) {
        Context context;
        String str2;
        AbstractC1663pK.h(i9, 10, "Android.ShowSelectionMenuSourceType");
        this.v = i;
        this.w = i2;
        this.j.set(i3, i4, i5, i6 + i7);
        this.q = z;
        this.y = str;
        this.z = i8;
        this.s = z3;
        this.B = !str.isEmpty();
        this.n.a(Boolean.valueOf(v() && this.B));
        this.r = z2;
        this.t = z4;
        this.u = i9;
        this.x = true;
        if (this.B) {
            this.g = renderFrameHost;
            PP pp = this.G;
            if (pp != null && i9 != 7) {
                if (i9 == 9) {
                    pp.d(this.y, this.z, this.I);
                } else if (i9 != 10) {
                    String str3 = this.y;
                    int i10 = this.z;
                    WindowAndroid windowAndroid = pp.a;
                    if (windowAndroid != null && (context = (Context) windowAndroid.d.get()) != null) {
                        String packageName = context.getPackageName();
                        if (z) {
                            str2 = "edit-webview";
                        } else {
                            str2 = "webview";
                        }
                        pp.b = ((TextClassificationManager) context.getSystemService("textclassification")).createTextClassificationSession(new TextClassificationContext.Builder(packageName, str2).build());
                        ?? obj = new Object();
                        pp.c = obj;
                        obj.b(i10, str3);
                        pp.c.e = i10;
                        pp.b(SelectionEvent.createSelectionStartedEvent(1, 0));
                    }
                } else {
                    pp.c(this.y, this.z, 201, null);
                }
            }
            if (i9 == 9) {
                C();
                return;
            }
            SmartSelectionClient smartSelectionClient = this.F;
            if (smartSelectionClient != null) {
                long j = smartSelectionClient.a;
                if (j == 0) {
                    smartSelectionClient.onSurroundingTextReceived(z5 ? 1 : 0, "", 0, 0);
                    return;
                } else {
                    N.VIIJO(6, 240, z5 ? 1 : 0, j, smartSelectionClient);
                    return;
                }
            }
            C();
            return;
        }
        C();
    }

    public final void t(int i) {
        int i2 = WJ.d1;
        WebContentsImpl webContentsImpl = this.e;
        if (i == i2) {
            this.C = true;
            webContentsImpl.u();
            N.VJ(76, webContentsImpl.b);
            this.I = null;
            if (this.q) {
                AbstractC1727qK.a("MobileActionMode.SelectAllWasEditable");
                return;
            } else {
                AbstractC1727qK.a("MobileActionMode.SelectAllWasNonEditable");
                return;
            }
        }
        if (i == WJ.Z0) {
            webContentsImpl.u();
            N.VJ(64, webContentsImpl.b);
            return;
        }
        if (i == WJ.Y0) {
            webContentsImpl.u();
            N.VJ(63, webContentsImpl.b);
            return;
        }
        if (i == WJ.b1) {
            webContentsImpl.u();
            N.VJ(72, webContentsImpl.b);
            if (w()) {
                WebContentsImpl webContentsImpl2 = this.e;
                if (webContentsImpl2.B() != null) {
                    RenderWidgetHostViewImpl B = webContentsImpl2.B();
                    long j = B.a;
                    if (j != 0) {
                        N.VJO(82, j, B);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == WJ.c1) {
            webContentsImpl.u();
            N.VJ(73, webContentsImpl.b);
            if (w()) {
                WebContentsImpl webContentsImpl3 = this.e;
                if (webContentsImpl3.B() != null) {
                    RenderWidgetHostViewImpl B2 = webContentsImpl3.B();
                    long j2 = B2.a;
                    if (j2 != 0) {
                        N.VJO(82, j2, B2);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        try {
            if (i == WJ.e1) {
                AbstractC1727qK.a("MobileActionMode.Share");
                String z = z(100000, this.y);
                if (!TextUtils.isEmpty(z)) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", z);
                    Intent createChooser = Intent.createChooser(intent, this.c.getString(AbstractC0763bK.o));
                    createChooser.setFlags(268435456);
                    this.c.startActivity(createChooser);
                }
            } else if (i == WJ.g1) {
                AbstractC1727qK.a("MobileActionMode.WebSearch");
                String z2 = z(1000, this.y);
                if (!TextUtils.isEmpty(z2)) {
                    Intent intent2 = new Intent("android.intent.action.WEB_SEARCH");
                    intent2.putExtra("new_search", true);
                    intent2.putExtra("query", z2);
                    intent2.putExtra("com.android.browser.application_id", this.c.getPackageName());
                    intent2.addFlags(268435456);
                    this.c.startActivity(intent2);
                }
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    public final void u(boolean z) {
        if (v() && this.m.getType() == 1 && this.p != z) {
            this.p = z;
            YN yn = this.k;
            if (z) {
                yn.run();
                return;
            }
            this.b.removeCallbacks(yn);
            if (v()) {
                this.m.hide(300L);
            }
        }
    }

    public final boolean v() {
        if (this.m != null) {
            return true;
        }
        return false;
    }

    public final boolean w() {
        if (v() && !this.B) {
            return true;
        }
        return false;
    }

    public final boolean x(int i) {
        boolean z;
        if ((this.o & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (i == 1) {
            if (z) {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                if (AbstractC1276jH.a(65536, intent)) {
                    return true;
                }
            }
            return false;
        }
        return z;
    }

    public final void y(int i, int i2) {
        PP pp;
        int i3;
        if (this.B && (pp = this.G) != null) {
            String str = this.y;
            int i4 = this.z;
            if (i != 16908353 && i2 != 16908353) {
                if (i2 == WJ.d1) {
                    i3 = 200;
                } else if (i2 == WJ.Z0) {
                    i3 = 103;
                } else if (i2 == WJ.Y0) {
                    i3 = 101;
                } else if (i2 != WJ.b1 && i2 != WJ.c1) {
                    if (i2 == WJ.e1) {
                        i3 = 104;
                    } else {
                        i3 = 108;
                    }
                } else {
                    i3 = 102;
                }
            } else {
                i3 = 105;
            }
            pp.c(str, i4, i3, this.I);
        }
    }

    public final void childLocalSurfaceIdChanged() {
    }

    public final void onSelectAroundCaretFailure() {
    }

    public final void onSelectAroundCaretSuccess(int i, int i2, int i3, int i4) {
    }
}
