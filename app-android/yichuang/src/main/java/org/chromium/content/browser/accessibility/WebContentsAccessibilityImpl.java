package org.chromium.content.browser.accessibility;

import WV.AbstractC0721ah;
import WV.AbstractC1663pK;
import WV.AbstractC1960u;
import WV.C0106Ec;
import WV.C0158Gc;
import WV.C0255Jv;
import WV.C0395Pg;
import WV.C0907dZ;
import WV.C0971eZ;
import WV.C1166hZ;
import WV.C1231iZ;
import WV.C1294jZ;
import WV.C1670pR;
import WV.C1775r5;
import WV.InterfaceC0805c0;
import WV.InterfaceC0842cZ;
import WV.InterfaceC1025fO;
import WV.InterfaceC1803rX;
import WV.InterfaceC2124wY;
import WV.M;
import WV.N;
import WV.P00;
import WV.Q00;
import WV.RunnableC1101gZ;
import WV.S;
import WV.S2;
import WV.W;
import WV.Z;
import android.content.Context;
import android.content.IntentFilter;
import android.content.ReceiverCallNotAllowedException;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillManager;
import android.widget.ListView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;
import org.chromium.content.browser.accessibility.captioning.CaptioningController;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.ui.accessibility.AccessibilityState;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WebContentsAccessibilityImpl extends Z implements InterfaceC0842cZ, P00, InterfaceC1803rX, InterfaceC0805c0, InterfaceC2124wY {
    public static final InterfaceC1025fO L = PostTask.a(1);
    public final N A;
    public boolean B;
    public final M D;
    public volatile String E;
    public C1231iZ F;
    public volatile boolean G;
    public final C1775r5 I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11J;
    public int K;
    public final C0971eZ b;
    public final AccessibilityManager c;
    public Context d;
    public final String e;
    public long f;
    public long g;
    public boolean h;
    public int j;
    public ViewGroup k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public ListView r;
    public final CaptioningController s;
    public boolean t;
    public int u;
    public int v;
    public String w;
    public final AccessibilityNodeInfoBuilder x;
    public boolean y;
    public C1294jZ z;
    public int i = -1;
    public final SparseArray C = new SparseArray();
    public final HashSet H = new HashSet();

    /* JADX WARN: Type inference failed for: r1v18, types: [org.chromium.content.browser.accessibility.captioning.CaptioningController, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [WV.N, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [WV.M, java.lang.Object] */
    public WebContentsAccessibilityImpl(C0971eZ c0971eZ) {
        TraceEvent.a("WebContentsAccessibilityImpl.ctor", null);
        this.b = c0971eZ;
        WebContentsImpl webContentsImpl = c0971eZ.a;
        ViewGroup viewGroup = webContentsImpl.H().b;
        this.k = viewGroup;
        Context context = viewGroup.getContext();
        this.d = context;
        this.e = webContentsImpl.j;
        this.c = (AccessibilityManager) context.getSystemService("accessibility");
        ?? obj = new Object();
        obj.f = -1L;
        obj.g = -1L;
        obj.h = -1L;
        this.A = obj;
        if (webContentsImpl != null) {
            ?? obj2 = new Object();
            if (C0106Ec.c == null) {
                C0106Ec.c = new C0106Ec();
            }
            obj2.a = C0106Ec.c;
            obj2.b = J.N.JOO(7, obj2, webContentsImpl);
            this.s = obj2;
            Q00.c(webContentsImpl).a(this);
            webContentsImpl.H().d.b(this);
        }
        AccessibilityState.o.add(this);
        this.x = new AccessibilityNodeInfoBuilder(new C1166hZ(this));
        this.I = new C1775r5(new C1166hZ(this));
        HashMap hashMap = new HashMap();
        hashMap.put(4096, 100);
        hashMap.put(2048, 100);
        hashMap.put(128, 50);
        HashSet hashSet = new HashSet();
        hashSet.add(128);
        C1166hZ c1166hZ = new C1166hZ(this);
        HashSet hashSet2 = new HashSet();
        ?? obj3 = new Object();
        obj3.d = new HashMap();
        obj3.e = new HashMap();
        obj3.f = c1166hZ;
        obj3.a = hashMap;
        obj3.b = hashSet;
        obj3.c = hashSet2;
        this.D = obj3;
        try {
            AutofillManager autofillManager = (AutofillManager) this.d.getSystemService(AutofillManager.class);
            if (autofillManager != null && autofillManager.isEnabled() && autofillManager.hasEnabledAutofillServices()) {
                k();
            }
        } catch (Exception unused) {
            Log.e("cr_A11yImpl", "AutofillManager did not resolve before time limit.");
        }
        TraceEvent.b("WebContentsAccessibilityImpl.ctor");
    }

    public final void A(int i) {
        this.o = i;
        if (J.N.ZIJ(5, this.p, this.f)) {
            if (J.N.ZIJ(6, this.p, this.f)) {
                if (this.u == -1) {
                    this.u = J.N.IIJ(1, this.p, this.f);
                }
                if (this.v == -1) {
                    this.v = J.N.IIJ(0, this.p, this.f);
                }
            }
        }
    }

    public final void B(AccessibilityEvent accessibilityEvent) {
        if (J.N.ZIJ(5, this.q, this.f)) {
            if (J.N.ZIJ(6, this.q, this.f)) {
                J.N.VIIIJ(0, this.q, accessibilityEvent.getFromIndex(), accessibilityEvent.getToIndex(), this.f);
            }
        }
    }

    @Override // WV.InterfaceC2124wY
    public final void a(ViewGroup viewGroup) {
        this.D.a();
        this.C.clear();
        this.k = viewGroup;
    }

    public final void announceLiveRegionText(String str) {
        AccessibilityEvent obtain;
        if (m() && (obtain = AccessibilityEvent.obtain(16384)) != null) {
            obtain.getText().add(str);
            obtain.setContentDescription(null);
            x(obtain);
        }
    }

    @Override // WV.Z
    public final void c(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
        int[] iArr;
        str.getClass();
        if (!str.equals("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            if (str.equals("AccessibilityNodeInfo.requestImageData")) {
                HashSet hashSet = this.H;
                if (!J.N.ZIJOZ(0, i, this.f, accessibilityNodeInfoCompat, hashSet.contains(Integer.valueOf(i)))) {
                    hashSet.add(Integer.valueOf(i));
                    return;
                }
                return;
            }
            return;
        }
        if (bundle != null) {
            boolean ZIJ = J.N.ZIJ(3, i, this.f);
            int i2 = 0;
            N n = this.A;
            if (!ZIJ) {
                n.getClass();
                AbstractC1663pK.c("Accessibility.Android.InlineTextBoxes.DuplicateRequest", false);
                J.N.VIJ(21, i, this.f);
            } else {
                n.getClass();
                AbstractC1663pK.c("Accessibility.Android.InlineTextBoxes.DuplicateRequest", true);
            }
            int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i4 > 0 && i3 >= 0 && (iArr = (int[]) J.N.OIIIJ(0, i, i3, i4, this.f)) != null) {
                RectF[] rectFArr = new RectF[i4];
                while (true) {
                    AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.a;
                    if (i2 < i4) {
                        int i5 = i2 * 4;
                        Rect rect = new Rect(iArr[i5], iArr[i5 + 1], iArr[i5 + 2], iArr[i5 + 3]);
                        AccessibilityNodeInfoBuilder.a(rect, accessibilityNodeInfo.getExtras(), this.b.b, this.k);
                        rectFArr[i2] = new RectF(rect);
                        i2++;
                    } else {
                        accessibilityNodeInfo.getExtras().putParcelableArray("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY", rectFArr);
                        return;
                    }
                }
            }
        }
    }

    public final void clearNodeInfoCacheForGivenId(int i) {
        SparseArray sparseArray = this.C;
        if (sparseArray.get(i) != null) {
            ((AccessibilityNodeInfoCompat) sparseArray.get(i)).getClass();
            sparseArray.remove(i);
        }
        this.H.remove(Integer.valueOf(i));
    }

    @Override // WV.Z
    public final AccessibilityNodeInfoCompat e(int i) {
        if (!m()) {
            return null;
        }
        N n = this.A;
        n.getClass();
        n.j = SystemClock.elapsedRealtime();
        if (this.j == -1) {
            this.j = J.N.IJ(7, this.f);
        }
        if (i == -1) {
            int i2 = this.j;
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.k);
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(obtain);
            AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(this.k);
            this.k.onInitializeAccessibilityNodeInfo(obtain2);
            Rect rect = new Rect();
            obtain2.getBoundsInParent(rect);
            obtain.setBoundsInParent(rect);
            obtain2.getBoundsInScreen(rect);
            obtain.setBoundsInScreen(rect);
            Object parentForAccessibility = this.k.getParentForAccessibility();
            if (parentForAccessibility instanceof View) {
                accessibilityNodeInfoCompat.b = -1;
                obtain.setParent((View) parentForAccessibility);
            }
            obtain.setVisibleToUser(obtain2.isVisibleToUser());
            obtain.setEnabled(obtain2.isEnabled());
            obtain.setPackageName(obtain2.getPackageName());
            obtain.setClassName(obtain2.getClassName());
            if (n()) {
                obtain.addChild(this.k, i2);
            }
            n.a();
            return accessibilityNodeInfoCompat;
        }
        if (!n()) {
            n.a();
            return null;
        }
        SparseArray sparseArray = this.C;
        boolean z = false;
        if (sparseArray.get(i) != null) {
            AccessibilityNodeInfo obtain3 = AccessibilityNodeInfo.obtain(((AccessibilityNodeInfoCompat) sparseArray.get(i)).a);
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = new AccessibilityNodeInfoCompat(obtain3);
            ViewGroup viewGroup = this.k;
            accessibilityNodeInfoCompat2.c = i;
            obtain3.setSource(viewGroup, i);
            if (J.N.ZIJO(1, i, this.f, accessibilityNodeInfoCompat2)) {
                if (this.p == i) {
                    z = true;
                }
                obtain3.setAccessibilityFocused(z);
                if (this.p == i) {
                    accessibilityNodeInfoCompat2.a(S.h);
                    obtain3.removeAction((AccessibilityNodeInfo.AccessibilityAction) S.g.a);
                } else {
                    obtain3.removeAction((AccessibilityNodeInfo.AccessibilityAction) S.h.a);
                    accessibilityNodeInfoCompat2.a(S.g);
                }
                n.d++;
                n.a();
                return accessibilityNodeInfoCompat2;
            }
            ((AccessibilityNodeInfoCompat) sparseArray.get(i)).getClass();
            sparseArray.remove(i);
            n.a();
            return null;
        }
        AccessibilityNodeInfo obtain4 = AccessibilityNodeInfo.obtain(this.k);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat3 = new AccessibilityNodeInfoCompat(obtain4);
        obtain4.setPackageName(this.d.getPackageName());
        ViewGroup viewGroup2 = this.k;
        accessibilityNodeInfoCompat3.c = i;
        obtain4.setSource(viewGroup2, i);
        if (i == this.j) {
            ViewGroup viewGroup3 = this.k;
            accessibilityNodeInfoCompat3.b = -1;
            obtain4.setParent(viewGroup3);
        }
        if (J.N.ZIJO(0, i, this.f, accessibilityNodeInfoCompat3)) {
            sparseArray.put(i, new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain(obtain4)));
            n.e++;
            n.a();
            return accessibilityNodeInfoCompat3;
        }
        n.a();
        return null;
    }

    public final void finishGranularityMoveNext(String str, boolean z, int i, int i2) {
        AccessibilityEvent i3 = i(this.q, 8192);
        if (i3 == null) {
            return;
        }
        AccessibilityEvent i4 = i(this.q, 131072);
        if (i4 == null) {
            i3.recycle();
            return;
        }
        if (z) {
            if (!this.t) {
                this.t = true;
                this.u = i;
            }
            i3.setFromIndex(this.u);
            i3.setToIndex(i2);
        } else {
            this.t = false;
            this.u = i2;
            i3.setFromIndex(i2);
            i3.setToIndex(i2);
        }
        this.v = i2;
        i3.setItemCount(str.length());
        B(i3);
        i4.setFromIndex(i);
        i4.setToIndex(i2);
        i4.setItemCount(str.length());
        i4.setMovementGranularity(this.o);
        i4.setContentDescription(str);
        i4.setAction(S.i.a());
        x(i3);
        x(i4);
        this.B = true;
    }

    public final void finishGranularityMovePrevious(String str, boolean z, int i, int i2) {
        AccessibilityEvent i3 = i(this.q, 8192);
        if (i3 == null) {
            return;
        }
        AccessibilityEvent i4 = i(this.q, 131072);
        if (i4 == null) {
            i3.recycle();
            return;
        }
        if (z) {
            if (!this.t) {
                this.t = true;
                this.u = i2;
            }
            i3.setFromIndex(this.u);
            i3.setToIndex(i);
        } else {
            this.t = false;
            this.u = i;
            i3.setFromIndex(i);
            i3.setToIndex(i);
        }
        this.v = i;
        i3.setItemCount(str.length());
        B(i3);
        i4.setFromIndex(i);
        i4.setToIndex(i2);
        i4.setItemCount(str.length());
        i4.setMovementGranularity(this.o);
        i4.setContentDescription(str);
        i4.setAction(S.j.a());
        x(i3);
        x(i4);
        this.B = true;
    }

    @Override // WV.Z
    public final List g() {
        return new ArrayList();
    }

    public final String generateAccessibilityNodeInfoString(int i) {
        W w;
        W w2;
        W w3;
        String str;
        W w4;
        String str2;
        W w5;
        String str3;
        this.n = true;
        AccessibilityNodeInfoCompat e = e(i);
        String str4 = "";
        if (e != null) {
            StringBuilder sb = new StringBuilder();
            AccessibilityNodeInfo accessibilityNodeInfo = e.a;
            String[] split = accessibilityNodeInfo.getClassName().toString().split("\\.");
            sb.append(split[split.length - 1]);
            if (e.g() == null) {
                sb.append(" text:\"null\"");
            } else if (!e.g().toString().isEmpty()) {
                sb.append(" text:\"");
                sb.append(e.g().toString().replace("\n", "\\n"));
                sb.append("\"");
            }
            if (accessibilityNodeInfo.getHintText() != null && !accessibilityNodeInfo.getHintText().toString().isEmpty()) {
                sb.append(" hint:\"");
                sb.append(accessibilityNodeInfo.getHintText());
                sb.append("\"");
            }
            if (accessibilityNodeInfo.getContentDescription() != null) {
                sb.append(" contentDescription:\"");
                sb.append(accessibilityNodeInfo.getContentDescription().toString().replace("\n", "\\n"));
                sb.append("\"");
            }
            if (accessibilityNodeInfo.getPaneTitle() != null) {
                sb.append(" paneTitle:\"");
                sb.append(accessibilityNodeInfo.getPaneTitle());
                sb.append("\"");
            }
            if (accessibilityNodeInfo.getViewIdResourceName() != null) {
                sb.append(" viewIdResName:\"");
                sb.append(accessibilityNodeInfo.getViewIdResourceName());
                sb.append("\"");
            }
            if (accessibilityNodeInfo.getError() != null) {
                sb.append(" error:\"");
                sb.append(accessibilityNodeInfo.getError());
                sb.append("\"");
            }
            if (e.f() != null && !e.f().toString().isEmpty()) {
                sb.append(" stateDescription:\"");
                sb.append(e.f());
                sb.append("\"");
            }
            if (accessibilityNodeInfo.canOpenPopup()) {
                sb.append(" canOpenPopUp");
            }
            if (accessibilityNodeInfo.isCheckable()) {
                sb.append(" checkable");
            }
            if (accessibilityNodeInfo.isChecked()) {
                sb.append(" checked");
            }
            if (accessibilityNodeInfo.isClickable()) {
                sb.append(" clickable");
            }
            if (accessibilityNodeInfo.isContentInvalid()) {
                sb.append(" contentInvalid");
            }
            if (accessibilityNodeInfo.isDismissable()) {
                sb.append(" dismissable");
            }
            if (accessibilityNodeInfo.isEditable()) {
                sb.append(" editable");
            }
            if (!accessibilityNodeInfo.isEnabled()) {
                sb.append(" disabled");
            }
            if (accessibilityNodeInfo.isFocusable()) {
                sb.append(" focusable");
            }
            if (accessibilityNodeInfo.isFocused()) {
                sb.append(" focused");
            }
            if (accessibilityNodeInfo.isMultiLine()) {
                sb.append(" multiLine");
            }
            if (accessibilityNodeInfo.isPassword()) {
                sb.append(" password");
            }
            if (accessibilityNodeInfo.isScrollable()) {
                sb.append(" scrollable");
            }
            if (accessibilityNodeInfo.isSelected()) {
                sb.append(" selected");
            }
            if (!accessibilityNodeInfo.isVisibleToUser()) {
                sb.append(" notVisibleToUser");
            }
            if (accessibilityNodeInfo.getInputType() != 0) {
                sb.append(" inputType:");
                sb.append(accessibilityNodeInfo.getInputType());
            }
            if (accessibilityNodeInfo.getTextSelectionStart() != -1) {
                sb.append(" textSelectionStart:");
                sb.append(accessibilityNodeInfo.getTextSelectionStart());
            }
            if (accessibilityNodeInfo.getTextSelectionEnd() != -1) {
                sb.append(" textSelectionEnd:");
                sb.append(accessibilityNodeInfo.getTextSelectionEnd());
            }
            if (accessibilityNodeInfo.getMaxTextLength() != -1) {
                sb.append(" maxTextLength:");
                sb.append(accessibilityNodeInfo.getMaxTextLength());
            }
            if (accessibilityNodeInfo.getLiveRegion() != 0) {
                sb.append(" liveRegion:");
                sb.append(accessibilityNodeInfo.getLiveRegion());
            }
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            W w6 = null;
            if (collectionInfo != null) {
                w = new W(collectionInfo);
            } else {
                w = null;
            }
            if (w != null) {
                sb.append(" CollectionInfo:");
                AccessibilityNodeInfo.CollectionInfo collectionInfo2 = accessibilityNodeInfo.getCollectionInfo();
                if (collectionInfo2 != null) {
                    w5 = new W(collectionInfo2);
                } else {
                    w5 = null;
                }
                if (!((AccessibilityNodeInfo.CollectionInfo) w5.a).isHierarchical()) {
                    str3 = "[";
                } else {
                    str3 = "[hierarchical, ";
                }
                AccessibilityNodeInfo.CollectionInfo collectionInfo3 = (AccessibilityNodeInfo.CollectionInfo) w5.a;
                sb.append(str3 + "rows=" + collectionInfo3.getRowCount() + ", cols=" + collectionInfo3.getColumnCount() + "]");
            }
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
            if (collectionItemInfo != null) {
                w2 = new W(collectionItemInfo);
            } else {
                w2 = null;
            }
            if (w2 != null) {
                sb.append(" CollectionItemInfo:");
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo2 != null) {
                    w4 = new W(collectionItemInfo2);
                } else {
                    w4 = null;
                }
                if (!((AccessibilityNodeInfo.CollectionItemInfo) w4.a).isHeading()) {
                    str2 = "[";
                } else {
                    str2 = "[heading, ";
                }
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo3 = (AccessibilityNodeInfo.CollectionItemInfo) w4.a;
                if (collectionItemInfo3.isSelected()) {
                    str2 = str2.concat("selected, ");
                }
                if (collectionItemInfo3.getRowSpan() != 1) {
                    str2 = AbstractC1960u.a(str2, S2.b("rowSpan=", collectionItemInfo3.getRowSpan(), ", "));
                }
                if (collectionItemInfo3.getColumnSpan() != 1) {
                    str2 = AbstractC1960u.a(str2, S2.b("colSpan=", collectionItemInfo3.getColumnSpan(), ", "));
                }
                sb.append(str2 + "rowIndex=" + collectionItemInfo3.getRowIndex() + ", colIndex=" + collectionItemInfo3.getColumnIndex() + "]");
            }
            AccessibilityNodeInfo.RangeInfo rangeInfo = accessibilityNodeInfo.getRangeInfo();
            if (rangeInfo != null) {
                w3 = new W(rangeInfo);
            } else {
                w3 = null;
            }
            if (w3 != null) {
                sb.append(" RangeInfo:");
                AccessibilityNodeInfo.RangeInfo rangeInfo2 = accessibilityNodeInfo.getRangeInfo();
                if (rangeInfo2 != null) {
                    w6 = new W(rangeInfo2);
                }
                float current = ((AccessibilityNodeInfo.RangeInfo) w6.a).getCurrent();
                AccessibilityNodeInfo.RangeInfo rangeInfo3 = (AccessibilityNodeInfo.RangeInfo) w6.a;
                sb.append("[current=" + current + ", min=" + rangeInfo3.getMin() + ", max=" + rangeInfo3.getMax() + "]");
            }
            sb.append(" actions:");
            ArrayList c = e.c();
            c.sort(new Object());
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder("[");
            int size = c.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = c.get(i2);
                i2++;
                S s = (S) obj;
                if (!s.equals(S.k) && !s.equals(S.l) && !s.equals(S.v) && !s.equals(S.E)) {
                    S s2 = S.f;
                    if (!s.equals(s2)) {
                        int a = s.a();
                        if (a == S.i.a()) {
                            str = "NEXT";
                        } else if (a == S.j.a()) {
                            str = "PREVIOUS";
                        } else if (a == S.u.a()) {
                            str = "SET_TEXT";
                        } else if (a == S.p.a()) {
                            str = "PASTE";
                        } else if (a == S.G.a()) {
                            str = "IME_ENTER";
                        } else if (a == S.r.a()) {
                            str = "SET_SELECTION";
                        } else if (a == S.q.a()) {
                            str = "CUT";
                        } else if (a == S.o.a()) {
                            str = "COPY";
                        } else if (a == S.m.a()) {
                            str = "SCROLL_FORWARD";
                        } else if (a == S.n.a()) {
                            str = "SCROLL_BACKWARD";
                        } else if (a == S.w.a()) {
                            str = "SCROLL_UP";
                        } else if (a == S.A.a()) {
                            str = "PAGE_UP";
                        } else if (a == S.y.a()) {
                            str = "SCROLL_DOWN";
                        } else if (a == S.B.a()) {
                            str = "PAGE_DOWN";
                        } else if (a == S.x.a()) {
                            str = "SCROLL_LEFT";
                        } else if (a == S.C.a()) {
                            str = "PAGE_LEFT";
                        } else if (a == S.z.a()) {
                            str = "SCROLL_RIGHT";
                        } else if (a == S.D.a()) {
                            str = "PAGE_RIGHT";
                        } else if (a == S.d.a()) {
                            str = "CLEAR_FOCUS";
                        } else if (a == S.c.a()) {
                            str = "FOCUS";
                        } else if (a == S.h.a()) {
                            str = "CLEAR_AX_FOCUS";
                        } else if (a == S.g.a()) {
                            str = "AX_FOCUS";
                        } else if (a == S.e.a()) {
                            str = "CLICK";
                        } else if (a == S.s.a()) {
                            str = "EXPAND";
                        } else if (a == S.t.a()) {
                            str = "COLLAPSE";
                        } else if (a == S.F.a()) {
                            str = "SET_PROGRESS";
                        } else if (a == s2.a()) {
                            str = "LONG_CLICK";
                        } else {
                            str = "NOT_IMPLEMENTED";
                        }
                        arrayList.add(str);
                    }
                }
            }
            sb2.append(TextUtils.join(", ", arrayList));
            sb2.append("]");
            sb.append(sb2.toString());
            sb.append(" bundle:");
            Bundle extras = accessibilityNodeInfo.getExtras();
            ArrayList arrayList2 = new ArrayList(extras.keySet());
            arrayList2.sort(String.CASE_INSENSITIVE_ORDER);
            ArrayList arrayList3 = new ArrayList();
            StringBuilder sb3 = new StringBuilder("[");
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                String str5 = (String) obj2;
                Object obj3 = extras.get(str5);
                if (obj3 != null && !obj3.toString().isEmpty() && !str5.equals("ACTION_ARGUMENT_HTML_ELEMENT_STRING_VALUES") && !str5.contains("AccessibilityNodeInfoCompat") && !str5.equals("AccessibilityNodeInfo.cssDisplay")) {
                    arrayList3.add(str5.replace("AccessibilityNodeInfo.", "") + "=\"" + String.valueOf(obj3) + "\"");
                }
            }
            sb3.append(TextUtils.join(", ", arrayList3));
            sb3.append("]");
            sb.append(sb3.toString());
            Rect rect = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect);
            sb.append(" bounds:[");
            sb.append(rect.left);
            sb.append(", ");
            sb.append(rect.top);
            sb.append(" - ");
            sb.append(rect.width());
            sb.append("x");
            sb.append(rect.height());
            sb.append("] boundsInParent:[");
            Rect rect2 = new Rect();
            accessibilityNodeInfo.getBoundsInParent(rect2);
            sb.append(rect2.left);
            sb.append(", ");
            sb.append(rect2.top);
            sb.append(" - ");
            sb.append(rect2.width());
            sb.append("x");
            sb.append(rect2.height());
            sb.append("]");
            str4 = sb.toString();
        }
        this.n = false;
        return str4;
    }

    @Override // WV.Z
    public final boolean h(int i, int i2, Bundle bundle) {
        WebContentsImpl webContentsImpl;
        boolean z;
        int i3;
        int i4;
        CharSequence charSequence;
        String string;
        boolean z2;
        String string2;
        boolean z3 = false;
        if (m() && J.N.ZIJ(7, i, this.f)) {
            if (i2 == S.g.a()) {
                if (t(i)) {
                    if (!this.h) {
                        y(this.p);
                        return true;
                    }
                    this.l = true;
                    return true;
                }
            } else if (i2 == S.h.a()) {
                z(i, 65536);
                int i5 = this.p;
                if (i5 == i) {
                    J.N.VIIJ(4, i5, -1, this.f);
                    this.p = -1;
                }
                int i6 = this.i;
                if (i6 == i) {
                    z(i6, 256);
                    this.i = -1;
                }
            } else {
                int a = S.e.a();
                C0971eZ c0971eZ = this.b;
                if (i2 == a) {
                    if (!this.k.hasFocus()) {
                        this.k.requestFocus();
                    }
                    c0971eZ.getClass();
                    J.N.VIJ(19, i, this.f);
                    return true;
                }
                if (i2 == S.c.a()) {
                    if (!this.k.hasFocus()) {
                        this.k.requestFocus();
                    }
                    J.N.VIJ(20, i, this.f);
                    return true;
                }
                if (i2 == S.d.a()) {
                    J.N.VJ(47, this.f);
                    return true;
                }
                int a2 = S.k.a();
                Locale locale = Locale.US;
                if (i2 == a2) {
                    if (bundle != null && (string2 = bundle.getString("ACTION_ARGUMENT_HTML_ELEMENT_STRING")) != null) {
                        return s(i, string2.toUpperCase(locale), true, false, true);
                    }
                } else if (i2 == S.l.a()) {
                    if (bundle != null && (string = bundle.getString("ACTION_ARGUMENT_HTML_ELEMENT_STRING")) != null) {
                        String upperCase = string.toUpperCase(locale);
                        if (i == this.j) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return s(i, upperCase, false, z2, true);
                    }
                } else if (i2 == S.u.a()) {
                    if (J.N.ZIJ(5, i, this.f) && bundle != null && (charSequence = bundle.getCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) != null) {
                        String charSequence2 = charSequence.toString();
                        J.N.VIJO(15, i, this.f, charSequence2);
                        J.N.VIIIJ(0, i, charSequence2.length(), charSequence2.length(), this.f);
                        return true;
                    }
                } else if (i2 == S.r.a()) {
                    if (J.N.ZIJ(5, i, this.f)) {
                        if (bundle != null) {
                            int i7 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT");
                            i4 = bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT");
                            i3 = i7;
                        } else {
                            i3 = 0;
                            i4 = 0;
                        }
                        J.N.VIIIJ(0, i, i3, i4, this.f);
                        return true;
                    }
                } else if (i2 == S.i.a()) {
                    if (bundle != null) {
                        int i8 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                        boolean z4 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                        if (i8 != 1 && i8 != 2 && i8 != 4 && i8 != 8) {
                            return false;
                        }
                        if (i8 == 8) {
                            return s(i, "PARAGRAPH", true, false, false);
                        }
                        if (i == this.q) {
                            A(i8);
                            if (z4 && this.t) {
                                return J.N.ZIIIJZ(0, this.o, i, this.v, this.f, z4);
                            }
                            return J.N.ZIIIJZ(0, this.o, i, this.u, this.f, z4);
                        }
                    }
                } else if (i2 == S.j.a()) {
                    if (bundle != null) {
                        int i9 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                        boolean z5 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                        if (i9 != 1 && i9 != 2 && i9 != 4 && i9 != 8) {
                            return false;
                        }
                        if (i9 == 8) {
                            if (i == this.j) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return s(i, "PARAGRAPH", false, z, false);
                        }
                        if (i == this.q) {
                            A(i9);
                            return J.N.ZIIIJZ(1, this.o, i, this.v, this.f, z5);
                        }
                    }
                } else {
                    if (i2 == S.m.a()) {
                        if (J.N.ZIJ(8, i, this.f)) {
                            return J.N.ZIJZ(0, i, this.f, true);
                        }
                        return J.N.ZIIJZ(0, i, 0, this.f, false);
                    }
                    if (i2 == S.n.a()) {
                        if (J.N.ZIJ(8, i, this.f)) {
                            return J.N.ZIJZ(0, i, this.f, false);
                        }
                        return J.N.ZIIJZ(0, i, 1, this.f, false);
                    }
                    if (i2 == S.q.a()) {
                        WebContentsImpl webContentsImpl2 = c0971eZ.a;
                        if (webContentsImpl2 != null) {
                            webContentsImpl2.u();
                            J.N.VJ(64, webContentsImpl2.b);
                            return true;
                        }
                    } else if (i2 == S.o.a()) {
                        WebContentsImpl webContentsImpl3 = c0971eZ.a;
                        if (webContentsImpl3 != null) {
                            webContentsImpl3.u();
                            J.N.VJ(63, webContentsImpl3.b);
                            return true;
                        }
                    } else if (i2 == S.p.a()) {
                        WebContentsImpl webContentsImpl4 = c0971eZ.a;
                        if (webContentsImpl4 != null) {
                            webContentsImpl4.u();
                            J.N.VJ(72, webContentsImpl4.b);
                            return true;
                        }
                    } else if (i2 != S.t.a() && i2 != S.s.a()) {
                        if (i2 == S.v.a()) {
                            y(i);
                            return true;
                        }
                        if (i2 != S.E.a() && i2 != S.f.a()) {
                            if (i2 != S.w.a() && i2 != S.A.a()) {
                                if (i2 != S.y.a() && i2 != S.B.a()) {
                                    if (i2 != S.x.a() && i2 != S.C.a()) {
                                        if (i2 != S.z.a() && i2 != S.D.a()) {
                                            if (i2 == S.F.a()) {
                                                if (bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                                    return J.N.ZFIJ(0, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"), i, this.f);
                                                }
                                            } else if (i2 == S.G.a() && (webContentsImpl = c0971eZ.a) != null && ImeAdapterImpl.a(webContentsImpl) != null) {
                                                return ImeAdapterImpl.a(c0971eZ.a).g(0);
                                            }
                                        } else {
                                            long j = this.f;
                                            if (i2 == S.D.a()) {
                                                z3 = true;
                                            }
                                            return J.N.ZIIJZ(0, i, 5, j, z3);
                                        }
                                    } else {
                                        long j2 = this.f;
                                        if (i2 == S.C.a()) {
                                            z3 = true;
                                        }
                                        return J.N.ZIIJZ(0, i, 4, j2, z3);
                                    }
                                } else {
                                    long j3 = this.f;
                                    if (i2 == S.B.a()) {
                                        z3 = true;
                                    }
                                    return J.N.ZIIJZ(0, i, 3, j3, z3);
                                }
                            } else {
                                long j4 = this.f;
                                if (i2 == S.A.a()) {
                                    z3 = true;
                                }
                                return J.N.ZIIJZ(0, i, 2, j4, z3);
                            }
                        } else {
                            J.N.VIJ(24, i, this.f);
                            return true;
                        }
                    } else {
                        c0971eZ.getClass();
                        J.N.VIJ(19, i, this.f);
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void handleCheckStateChanged(int i) {
        if (this.p == i) {
            z(i, 1);
        }
    }

    public final void handleClicked(int i) {
        z(i, 1);
    }

    public final void handleContentChanged(int i) {
        z(i, 2048);
    }

    public final void handleEditableTextChanged(int i) {
        z(i, 16);
    }

    public final void handleFocusChanged(int i) {
        if (this.p != -1) {
            if (this.y) {
                this.y = false;
                if (this.j == i) {
                    return;
                }
            }
            z(i, 8);
            t(i);
        }
    }

    public final void handleHover(int i) {
        if (this.i == i || !this.h) {
            return;
        }
        z(i, 128);
        this.b.getClass();
    }

    public final void handleNavigate(int i) {
        this.p = -1;
        this.j = i;
        z(-1, 2048);
    }

    public final void handlePaneOpened(int i) {
        AccessibilityEvent obtain;
        if (m() && (obtain = AccessibilityEvent.obtain(32)) != null) {
            obtain.setContentChangeTypes(16);
            obtain.setSource(this.k, i);
            x(obtain);
        }
    }

    public final void handleScrollPositionChanged(int i) {
        z(i, 4096);
        if (this.l) {
            z(i, 2048);
            this.l = false;
        }
    }

    public final void handleScrolledToAnchor(int i) {
        t(i);
    }

    public final void handleSliderChanged(int i) {
        if (this.p == i) {
            z(i, 4);
        } else {
            z(i, 4096);
        }
    }

    public final void handleStateDescriptionChanged(int i) {
        AccessibilityEvent obtain;
        if (m() && (obtain = AccessibilityEvent.obtain(2048)) != null) {
            obtain.setContentChangeTypes(64);
            obtain.setSource(this.k, i);
            x(obtain);
        }
    }

    public final void handleTextContentChanged(int i) {
        AccessibilityEvent i2 = i(i, 2048);
        if (i2 != null) {
            i2.setContentChangeTypes(2);
            x(i2);
        }
    }

    public final void handleTextSelectionChanged(int i) {
        z(i, 8192);
    }

    public final AccessibilityEvent i(int i, int i2) {
        if (!m() || !n() || !J.N.ZIJ(7, i, this.f)) {
            return null;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        obtain.setPackageName(this.d.getPackageName());
        obtain.setSource(this.k, i);
        if (i2 == 2048) {
            obtain.setContentChangeTypes(1);
        }
        if (!J.N.ZIIJO(1, i, i2, this.f, obtain)) {
            obtain.recycle();
            return null;
        }
        return obtain;
    }

    public final AccessibilityNodeProvider k() {
        boolean z;
        boolean z2 = this.f11J;
        C0971eZ c0971eZ = this.b;
        if (z2) {
            TraceEvent.a("WebContentsAccessibilityImpl.reEnableRendererAccessibility", null);
            if (this.K == 0) {
                z = true;
            } else {
                z = false;
            }
            N n = this.A;
            n.getClass();
            TraceEvent.a("AccessibilityHistogramRecorder.onReEnabledCalled", null);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (z) {
                AbstractC1663pK.i((elapsedRealtime - n.h) + n.i, "Accessibility.Android.AutoDisableV2.DisabledTime.Initial");
                AbstractC1663pK.c("Accessibility.Android.AutoDisableV2.ReEnableCalled.Initial", true);
            } else {
                AbstractC1663pK.i((elapsedRealtime - n.h) + n.i, "Accessibility.Android.AutoDisableV2.DisabledTime.Successive");
                AbstractC1663pK.c("Accessibility.Android.AutoDisableV2.ReEnabledCalled.Successive", true);
            }
            n.g = elapsedRealtime;
            n.h = -1L;
            n.i = 0L;
            TraceEvent.b("AccessibilityHistogramRecorder.onReEnabledCalled");
            J.N.VJO(90, this.f, c0971eZ.a);
            this.f11J = false;
            this.K++;
            TraceEvent.b("WebContentsAccessibilityImpl.reEnableRendererAccessibility");
        }
        if (!p()) {
            this.f = J.N.JOOO(1, this, c0971eZ.a, this.x);
            TraceEvent.a("WebContentsAccessibilityImpl.onNativeInit", null);
            N n2 = this.A;
            n2.getClass();
            n2.g = SystemClock.elapsedRealtime();
            this.p = -1;
            this.q = -1;
            this.h = false;
            this.j = -1;
            this.w = (String) J.N.OJ(15, this.f);
            this.F = new C1231iZ(this);
            if (this.k.isAttachedToWindow()) {
                if (C0395Pg.b.b("AccessibilityManageBroadcastReceiverOnBackground")) {
                    this.E = Locale.getDefault().toLanguageTag();
                    L.execute(new RunnableC1101gZ(this, 0));
                } else {
                    w();
                }
            }
            this.k.post(new RunnableC1101gZ(this, 1));
            v();
            TraceEvent.b("WebContentsAccessibilityImpl.onNativeInit");
        }
        if (!p() || !J.N.ZJ(24, this.f)) {
            J.N.VJ(48, this.f);
            this = null;
        }
        if (this == null) {
            return null;
        }
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.P00
    public final void l(WindowAndroid windowAndroid) {
        TraceEvent.a("WebContentsAccessibilityImpl.onWindowAndroidChanged", null);
        this.C.clear();
        if (windowAndroid != null) {
            C0255Jv c0255Jv = windowAndroid.d;
            if (c0255Jv.get() != 0) {
                this.d = (Context) c0255Jv.get();
            }
        }
        TraceEvent.b("WebContentsAccessibilityImpl.onWindowAndroidChanged");
    }

    public final boolean m() {
        boolean z;
        if (p()) {
            if (!this.n && !this.c.isEnabled()) {
                if (!AccessibilityState.k) {
                    z = AccessibilityState.a().isEnabled();
                } else {
                    z = AccessibilityState.j.d;
                }
                if (z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean n() {
        C0971eZ c0971eZ = this.b;
        if (c0971eZ.a != null || this.f != 0) {
            C0907dZ c0907dZ = c0971eZ.b;
            if (c0907dZ.g().c == 0.0d && c0907dZ.g().d == 0.0d) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void notifyFrameInfoInitialized() {
        if (this.m) {
            return;
        }
        this.m = true;
        z(-1, 2048);
    }

    @Override // WV.P00
    public final void onAttachedToWindow() {
        TraceEvent.a("WebContentsAccessibilityImpl.onAttachedToWindow", null);
        WebContentsImpl webContentsImpl = this.b.a;
        if (webContentsImpl != null) {
            if (this.z == null) {
                this.z = new C1294jZ(this, webContentsImpl);
            }
            this.z.onVisibilityChanged(2);
        }
        v();
        C1670pR e = C1670pR.e();
        try {
            CaptioningController captioningController = this.s;
            C0106Ec c0106Ec = captioningController.a;
            C0158Gc c0158Gc = c0106Ec.a;
            if (c0158Gc.i.isEmpty()) {
                c0106Ec.b.addCaptioningChangeListener(c0106Ec);
                c0106Ec.b();
            }
            c0158Gc.i.add(new WeakReference(captioningController));
            c0158Gc.b(captioningController);
            e.close();
            if (p()) {
                if (C0395Pg.b.b("AccessibilityManageBroadcastReceiverOnBackground")) {
                    this.E = Locale.getDefault().toLanguageTag();
                    L.execute(new RunnableC1101gZ(this, 0));
                } else {
                    w();
                }
            }
            TraceEvent.b("WebContentsAccessibilityImpl.onAttachedToWindow");
        } catch (Throwable th) {
            try {
                e.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    @Override // WV.P00
    public final void onDetachedFromWindow() {
        TraceEvent i = TraceEvent.i("WebContentsAccessibilityImpl.onDetachedFromWindow", null);
        try {
            final CaptioningController captioningController = this.s;
            C0106Ec c0106Ec = captioningController.a;
            C0158Gc c0158Gc = c0106Ec.a;
            c0158Gc.i.removeIf(new Predicate() { // from class: WV.Fc
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    CaptioningController captioningController2 = (CaptioningController) ((WeakReference) obj).get();
                    if (captioningController2 != null && captioningController2 != CaptioningController.this) {
                        return false;
                    }
                    return true;
                }
            });
            if (c0158Gc.i.isEmpty()) {
                c0106Ec.b.removeCaptioningChangeListener(c0106Ec);
            }
            if (this.z != null) {
                this.A.c();
                this.z.c(null);
                this.z = null;
            }
            if (p()) {
                if (this.G) {
                    if (C0395Pg.b.b("AccessibilityManageBroadcastReceiverOnBackground")) {
                        L.execute(new RunnableC1101gZ(this, 2));
                    } else {
                        AbstractC0721ah.a.unregisterReceiver(this.F);
                    }
                    this.G = false;
                }
                this.A.b();
                if (this.f11J) {
                    N n = this.A;
                    n.i = (SystemClock.elapsedRealtime() - n.h) + n.i;
                }
                this.I.a();
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final boolean onHoverEvent(int i) {
        if (!m()) {
            return false;
        }
        if (i == 10) {
            this.h = false;
            return true;
        }
        this.h = true;
        return true;
    }

    public final void onNativeObjectDestroyed() {
        this.f = 0L;
    }

    public final boolean p() {
        if (this.f != 0) {
            return true;
        }
        return false;
    }

    public final boolean s(int i, String str, boolean z, boolean z2, boolean z3) {
        Pair b = AccessibilityState.b();
        int IIJOZZZZZ = J.N.IIJOZZZZZ(0, i, this.f, str, z, z2, str.isEmpty(), ((Boolean) b.first).booleanValue(), ((Boolean) b.second).booleanValue());
        if (IIJOZZZZZ == 0) {
            return false;
        }
        if (z3) {
            this.y = true;
            J.N.VIJ(23, IIJOZZZZZ, this.f);
        }
        t(IIJOZZZZZ);
        y(this.p);
        return true;
    }

    public final void sendDelayedWindowContentChangedEvent() {
        z(-1, 2048);
    }

    public final void setAccessibilityEventBaseAttributes(AccessibilityEvent accessibilityEvent, boolean z, boolean z2, boolean z3, boolean z4, int i, int i2, int i3, int i4, int i5, int i6, String str) {
        accessibilityEvent.setChecked(z);
        accessibilityEvent.setEnabled(z2);
        accessibilityEvent.setPassword(z3);
        accessibilityEvent.setScrollable(z4);
        accessibilityEvent.setCurrentItemIndex(i);
        accessibilityEvent.setItemCount(i2);
        accessibilityEvent.setScrollX(i3);
        accessibilityEvent.setScrollY(i4);
        accessibilityEvent.setMaxScrollX(i5);
        accessibilityEvent.setMaxScrollY(i6);
        accessibilityEvent.setClassName(str);
    }

    public final void setAccessibilityEventSelectionAttrs(AccessibilityEvent accessibilityEvent, int i, int i2, int i3, String str) {
        accessibilityEvent.setFromIndex(i);
        accessibilityEvent.setToIndex(i2);
        accessibilityEvent.setItemCount(i3);
        accessibilityEvent.getText().add(str);
    }

    public final void setAccessibilityEventTextChangedAttrs(AccessibilityEvent accessibilityEvent, int i, int i2, int i3, String str, String str2) {
        accessibilityEvent.setFromIndex(i);
        accessibilityEvent.setAddedCount(i2);
        accessibilityEvent.setRemovedCount(i3);
        accessibilityEvent.setBeforeText(str);
        accessibilityEvent.getText().add(str2);
    }

    public final boolean t(int i) {
        int i2 = this.p;
        if (i == i2) {
            return false;
        }
        J.N.VIIJ(4, i2, i, this.f);
        this.p = i;
        this.q = i;
        this.o = 0;
        this.t = false;
        this.u = -1;
        this.v = J.N.IIJ(2, i, this.f);
        this.B = false;
        if (J.N.ZIJ(4, this.p, this.f)) {
            this.r.requestFocus();
        }
        this.k.invalidate();
        z(this.p, 32768);
        return true;
    }

    public final void u(ViewStructure viewStructure) {
        viewStructure.asyncCommit();
        if (C0395Pg.b.b("AccessibilityUnifiedSnapshots") && !p()) {
            J.N.VJ(49, this.g);
            this.g = 0L;
        }
    }

    public final void updateMaxNodesInCache() {
        int size = this.C.size();
        N n = this.A;
        n.c = Math.max(n.c, size);
    }

    public final void v() {
        TraceEvent i = TraceEvent.i("WebContentsAccessibilityImpl.refreshNativeState", null);
        try {
            if (!p()) {
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            if (!AccessibilityState.k) {
                AccessibilityState.e();
            }
            J.N.VOZZZ(0, this, AccessibilityState.j.a, AccessibilityState.c(), true);
            J.N.VJZ(12, this.f, false);
            this.D.c = AccessibilityState.d();
            this.I.a();
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final void w() {
        try {
            AbstractC0721ah.c(AbstractC0721ah.a, this.F, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
            this.G = true;
        } catch (ReceiverCallNotAllowedException unused) {
        }
        this.E = Locale.getDefault().toLanguageTag();
    }

    public final void x(AccessibilityEvent accessibilityEvent) {
        if (this.k.getParent() != null && m()) {
            N n = this.A;
            n.b++;
            if (accessibilityEvent.getEventType() == 32768) {
                n.d();
            }
            try {
                this.k.getParent().requestSendAccessibilityEvent(this.k, accessibilityEvent);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public final void y(int i) {
        this.b.getClass();
        this.l = true;
        J.N.VIJ(22, i, this.f);
    }

    public final void z(final int i, final int i2) {
        long j;
        N n = this.A;
        if (i == -1) {
            if (i2 == 32768) {
                n.d();
            }
            this.k.sendAccessibilityEvent(i2);
            return;
        }
        if (this.B && i2 == 8192) {
            this.B = false;
            return;
        }
        n.a++;
        final M m = this.D;
        if (!m.c.contains(Integer.valueOf(i2))) {
            return;
        }
        Integer valueOf = Integer.valueOf(i2);
        boolean containsKey = m.a.containsKey(valueOf);
        C1166hZ c1166hZ = m.f;
        if (!containsKey) {
            c1166hZ.a(i, i2);
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m.b.contains(Integer.valueOf(i2))) {
            j = i2;
        } else {
            j = (i << 32) | i2;
        }
        final long j2 = j;
        HashMap hashMap = m.d;
        Object obj = hashMap.get(Long.valueOf(j2));
        HashMap hashMap2 = m.e;
        if (obj != null && elapsedRealtime - ((Long) hashMap.get(Long.valueOf(j2))).longValue() < ((Integer) r0.get(Integer.valueOf(i2))).intValue()) {
            c1166hZ.a.k.removeCallbacks((Runnable) hashMap2.get(Long.valueOf(j2)));
            Runnable runnable = new Runnable() { // from class: WV.L
                @Override // java.lang.Runnable
                public final void run() {
                    M m2 = M.this;
                    C1166hZ c1166hZ2 = m2.f;
                    boolean a = c1166hZ2.a(i, i2);
                    long j3 = j2;
                    if (a) {
                        m2.d.put(Long.valueOf(j3), Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                    HashMap hashMap3 = m2.e;
                    c1166hZ2.a.k.removeCallbacks((Runnable) hashMap3.get(Long.valueOf(j3)));
                    hashMap3.remove(Long.valueOf(j3));
                }
            };
            c1166hZ.a.k.postDelayed(runnable, (((Long) hashMap.get(Long.valueOf(j2))).longValue() + ((Integer) r0.get(Integer.valueOf(i2))).intValue()) - elapsedRealtime);
            hashMap2.put(Long.valueOf(j2), runnable);
            return;
        }
        if (c1166hZ.a(i, i2)) {
            hashMap.put(Long.valueOf(j2), Long.valueOf(elapsedRealtime));
        }
        c1166hZ.a.k.removeCallbacks((Runnable) hashMap2.get(Long.valueOf(j2)));
        hashMap2.remove(Long.valueOf(j2));
    }

    public final void handleEndOfTestSignal() {
    }
}
