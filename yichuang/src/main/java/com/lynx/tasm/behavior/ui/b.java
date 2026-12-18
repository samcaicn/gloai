package com.lynx.tasm.behavior.ui;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.Constant;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: LynxAccessibilityNodeProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends AccessibilityNodeProvider {
    private static String c = "LynxAccessibilityNodeProvider";
    private final UIGroup f;
    private final View h;
    private final AccessibilityManager i;
    private a j;
    private boolean k;
    private final int d = 50;
    private final ArrayList<a> g = new ArrayList<>();
    boolean a = true;
    boolean b = true;
    private int e = DisplayMetricsHolder.b().heightPixels / 50;

    public b(UIGroup uIGroup) {
        this.f = uIGroup;
        this.h = uIGroup.getRealParentView();
        this.i = (AccessibilityManager) ZeusTransformUtils.preCheckCast(uIGroup.mContext.getSystemService("accessibility"), AccessibilityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        if (i == -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.h);
            a();
            this.h.onInitializeAccessibilityNodeInfo(obtain);
            for (int i2 = 0; i2 < this.g.size(); i2++) {
                obtain.addChild(this.h, i2);
            }
            Rect rect = new Rect();
            a(this.h, rect);
            rect.set(rect.left, rect.top, rect.left + this.f.getWidth(), rect.top + this.f.getHeight());
            return obtain;
        }
        if (i < 0 || i >= this.g.size()) {
            return null;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.g.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(this.h, i);
        this.h.onInitializeAccessibilityNodeInfo(obtain2);
        if (aVar.a != null) {
            aVar.c = a(aVar.a);
            obtain2.setBoundsInScreen(aVar.c);
            obtain2.setClassName(aVar.a.getClass().getName());
            String c2 = c(aVar.a);
            obtain2.setContentDescription(c2);
            obtain2.setText(c2);
            obtain2.setScrollable(aVar.a.isScrollable());
            obtain2.setClickable(aVar.a.isClickable());
            obtain2.setLongClickable(aVar.a.isLongClickable());
            obtain2.setFocusable(aVar.a.isFocusable());
        } else if (aVar.b != null && ViewCompat.isAttachedToWindow(aVar.b)) {
            aVar.b.onInitializeAccessibilityNodeInfo(obtain2);
            obtain2.setSource(this.h, i);
        }
        obtain2.setParent(this.h);
        obtain2.addAction(this.j != aVar ? 64 : RoomErrorKt.ERROR_CODE_TEEN_MODE);
        obtain2.setAccessibilityFocused(this.j == aVar);
        obtain2.setFocused(this.j == aVar);
        obtain2.addAction(4096);
        obtain2.addAction(8192);
        obtain2.setVisibleToUser(true);
        return obtain2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
        LynxBaseUI lynxBaseUI;
        String b;
        String b2;
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.toLowerCase();
        if (i == -1) {
            for (int i2 = 0; i2 < this.g.size(); i2++) {
                if (((a) ZeusTransformUtils.preCheckCast(this.g.get(i2), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a != null && (b2 = b(((a) ZeusTransformUtils.preCheckCast(this.g.get(i2), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a)) != null && b2.toString().toLowerCase().contains(lowerCase)) {
                    arrayList.add(createAccessibilityNodeInfo(i2));
                }
            }
        } else if (i > 0 && i < this.g.size() && (lynxBaseUI = ((a) ZeusTransformUtils.preCheckCast(this.g.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a) != null && (b = b(lynxBaseUI)) != null && b.toString().toLowerCase().contains(lowerCase)) {
            arrayList.add(createAccessibilityNodeInfo(i));
        }
        return arrayList;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i, int i2, Bundle bundle) {
        LLog.b(c, "performAction on virtualViewId " + i + " action " + i2);
        if (i == -1 || i < 0 || i >= this.g.size()) {
            return false;
        }
        if (i2 == 64) {
            a(i, Constant.BUFFER_SIZE);
            a(i, 4);
            return true;
        }
        if (i2 != 128) {
            return false;
        }
        a(i, 65536);
        return true;
    }

    public boolean a(View view, MotionEvent motionEvent) {
        com.lynx.tasm.behavior.a_.a hitTest = this.f.hitTest((int) motionEvent.getX(), (int) motionEvent.getY());
        while (hitTest != null && !ZeusTransformUtils.instanceOf(hitTest, LynxBaseUI.class)) {
            hitTest = hitTest.parent();
        }
        if (hitTest == null || !ZeusTransformUtils.instanceOf(hitTest, LynxBaseUI.class)) {
            return false;
        }
        LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(hitTest, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        while (!d(lynxBaseUI)) {
            lynxBaseUI = lynxBaseUI.getParentBaseUI();
            if (lynxBaseUI == null) {
                return false;
            }
        }
        int size = this.g.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            }
            if (((a) ZeusTransformUtils.preCheckCast(this.g.get(size), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a == lynxBaseUI) {
                break;
            }
            size--;
        }
        Rect rect = new Rect();
        a(this.h, rect);
        int x = ((int) motionEvent.getX()) + rect.left;
        int y = ((int) motionEvent.getY()) + rect.top;
        int size2 = this.g.size() - 1;
        while (true) {
            if (size2 < size || size2 < 0) {
                break;
            }
            if (((a) ZeusTransformUtils.preCheckCast(this.g.get(size2), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c.contains(x, y)) {
                size = size2;
                break;
            }
            size2--;
        }
        if (size < 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 9) {
                motionEvent.setAction(9);
                a(size, motionEvent);
                this.j = null;
            } else if (action == 10) {
                this.j = null;
                a(size, motionEvent);
            }
        } else if (this.j == null) {
            a(size, motionEvent);
        } else {
            motionEvent.setAction(9);
            a(size, motionEvent);
            this.j = null;
        }
        return true;
    }

    private void a(int i, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.k) {
            if (action == 10 || action == 7) {
                this.k = false;
                a(i, 256);
            }
        } else if (action == 9 || action == 7) {
            a(i, RoomErrorKt.ERROR_CODE_TEEN_MODE);
            this.k = true;
        }
        if (action == 9) {
            this.h.setHovered(true);
        } else {
            if (action != 10) {
                return;
            }
            this.h.setHovered(false);
        }
    }

    private void a(int i, int i2) {
        if (this.i.isTouchExplorationEnabled()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
            if (i >= 0) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(this.g.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar.a != null) {
                    obtain.setPackageName(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.h.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName());
                    obtain.setClassName(aVar.a.getClass().getName());
                    obtain.setEnabled(true);
                    obtain.setContentDescription(c(aVar.a));
                } else if (aVar.b == null) {
                    return;
                } else {
                    aVar.b.onInitializeAccessibilityEvent(obtain);
                }
                obtain.setSource(this.h, i);
                this.h.invalidate();
                this.h.getParent().requestSendAccessibilityEvent(this.h, obtain);
            }
        }
    }

    private void a(LynxBaseUI lynxBaseUI, List<Rect> list) {
        List<Rect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = true;
        for (int size = lynxBaseUI.mChildren.size() - 1; size >= 0; size--) {
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI.mChildren.get(size), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!ZeusTransformUtils.instanceOf(lynxBaseUI2, LynxUI.class) || ViewCompat.isAttachedToWindow(((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView())) {
                a(lynxBaseUI2, list2);
            }
        }
        if (lynxBaseUI != this.f) {
            Rect a2 = a(lynxBaseUI);
            if (d(lynxBaseUI)) {
                if (!this.b) {
                    Iterator<Rect> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Rect) ZeusTransformUtils.preCheckCast(it.next(), Rect.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(a2)) {
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        this.g.add(new a(lynxBaseUI, a2));
                    }
                    list2.add(a2);
                } else {
                    this.g.add(new a(lynxBaseUI, a2));
                }
            }
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class) && lynxBaseUI.mChildren.isEmpty()) {
                LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(lynxUI.getView(), ViewGroup.class)) {
                    ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(lynxUI.getView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        a(viewGroup.getChildAt(i));
                    }
                }
            }
        }
    }

    private void a() {
        this.g.clear();
        a(this.f, new ArrayList());
        Collections.sort(this.g, new Comparator() { // from class: com.lynx.tasm.behavior.ui.b_.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                Rect rect = ((a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c;
                Rect rect2 = ((a) ZeusTransformUtils.preCheckCast(obj2, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c;
                int i = (rect.top / b.this.e) - (rect2.top / b.this.e);
                return i == 0 ? rect.left - rect2.left : i;
            }
        });
    }

    private void a(View view) {
        boolean z = true;
        boolean z2 = view.getVisibility() == 0;
        if (view.getImportantForAccessibility() != 1 && (view.getImportantForAccessibility() == 2 || TextUtils.isEmpty(view.getContentDescription()))) {
            z = false;
        }
        if (z2 && z) {
            Rect rect = new Rect();
            a(view, rect);
            this.g.add(new a(view, rect));
        }
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a(viewGroup.getChildAt(i));
            }
        }
    }

    private static void a(View view, Rect rect) {
        rect.set(0, 0, view.getRight() - view.getLeft(), view.getBottom() - view.getTop());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.offset(iArr[0], iArr[1]);
    }

    private Rect a(LynxBaseUI lynxBaseUI) {
        Rect rect = new Rect();
        if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
            a(((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), rect);
            rect.set(rect.left, rect.top, rect.left + lynxBaseUI.getWidth(), rect.top + lynxBaseUI.getHeight());
        } else if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxFlattenUI.class)) {
            LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
            while (parentBaseUI != null && !ZeusTransformUtils.instanceOf(parentBaseUI, LynxUI.class)) {
                parentBaseUI = parentBaseUI.getParentBaseUI();
            }
            if (parentBaseUI != null) {
                View view = ((LynxUI) ZeusTransformUtils.preCheckCast(parentBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
                a(view, rect);
                rect.offset(-view.getScrollX(), -view.getScrollY());
                rect.offset(lynxBaseUI.getLeft(), lynxBaseUI.getTop());
                rect.set(rect.left, rect.top, rect.left + lynxBaseUI.getWidth(), rect.top + lynxBaseUI.getHeight());
            }
        }
        return rect;
    }

    private static String b(LynxBaseUI lynxBaseUI) {
        CharSequence accessibilityLabel = lynxBaseUI.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        return accessibilityLabel.toString();
    }

    private String c(LynxBaseUI lynxBaseUI) {
        if (!d(lynxBaseUI)) {
            return "";
        }
        String b = b(lynxBaseUI);
        if (TextUtils.isEmpty(b)) {
            Iterator<LynxBaseUI> it = lynxBaseUI.mChildren.iterator();
            while (it.hasNext()) {
                b = ((Object) b) + b((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        return b.toString();
    }

    private boolean d(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI.getAccessibilityElementStatus() == -1) {
            return this.a;
        }
        return lynxBaseUI.getAccessibilityElementStatus() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxAccessibilityNodeProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        LynxBaseUI a;
        View b;
        Rect c;

        public a(LynxBaseUI lynxBaseUI, Rect rect) {
            this.a = lynxBaseUI;
            this.b = null;
            this.c = rect;
        }

        public a(View view, Rect rect) {
            this.a = null;
            this.b = view;
            this.c = rect;
        }
    }
}
