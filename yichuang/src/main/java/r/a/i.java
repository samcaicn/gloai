package r.a;

import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.ut.device.AidConstants;
import java.util.HashMap;
import java.util.LinkedList;
import jxl.biff.BaseCompoundFile;
import razerdp.basepopup.BasePopupHelper;
import razerdp.util.log.PopupLog;

/* compiled from: WindowManagerProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i implements WindowManager {
    public WindowManager a;
    public e b;
    public BasePopupHelper c;
    public boolean d;

    /* compiled from: WindowManagerProxy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b {
        public static final HashMap<String, LinkedList<i>> a = new HashMap<>();

        /* compiled from: WindowManagerProxy.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public static class a {
            public static b a = new b();
        }

        public static b b() {
            return a.a;
        }

        public void a(String str) {
            HashMap<String, LinkedList<i>> hashMap = a;
            LinkedList<i> linkedList = hashMap.get(str);
            if (linkedList != null) {
                linkedList.clear();
            }
            hashMap.remove(str);
            PopupLog.a("WindowManagerProxy", linkedList, hashMap);
        }

        public String c(i iVar) {
            if (iVar == null || iVar.c == null || iVar.c.a == null) {
                return null;
            }
            return String.valueOf(iVar.c.a.i());
        }

        @Nullable
        public i d(i iVar) {
            LinkedList<i> linkedList;
            int indexOf;
            if (iVar == null) {
                return null;
            }
            String c = c(iVar);
            if (!TextUtils.isEmpty(c) && (linkedList = a.get(c)) != null && linkedList.indexOf(iVar) - 1 >= 0 && indexOf < linkedList.size()) {
                return linkedList.get(indexOf);
            }
            return null;
        }

        public void e(i iVar) {
            if (iVar == null || iVar.d) {
                return;
            }
            String c = c(iVar);
            if (TextUtils.isEmpty(c)) {
                return;
            }
            HashMap<String, LinkedList<i>> hashMap = a;
            LinkedList<i> linkedList = hashMap.get(c);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                hashMap.put(c, linkedList);
            }
            linkedList.addLast(iVar);
            iVar.d = true;
            PopupLog.a("WindowManagerProxy", linkedList);
        }

        public void f(i iVar) {
            if (iVar == null || !iVar.d) {
                return;
            }
            String c = c(iVar);
            if (TextUtils.isEmpty(c)) {
                return;
            }
            LinkedList<i> linkedList = a.get(c);
            if (linkedList != null) {
                linkedList.remove(iVar);
            }
            iVar.d = false;
            PopupLog.a("WindowManagerProxy", linkedList);
        }

        public b() {
        }
    }

    public i(WindowManager windowManager, BasePopupHelper basePopupHelper) {
        this.a = windowManager;
        this.c = basePopupHelper;
    }

    @Override // android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.addView  >>>  ");
        sb.append(view == null ? null : view.getClass().getName());
        objArr[0] = sb.toString();
        PopupLog.h("WindowManagerProxy", objArr);
        b.b().e(this);
        if (this.a == null || view == null) {
            return;
        }
        if (f(view)) {
            b(layoutParams, this.c);
            e eVar = new e(view.getContext(), this.c);
            this.b = eVar;
            eVar.j(view, (WindowManager.LayoutParams) layoutParams);
            WindowManager windowManager = this.a;
            e eVar2 = this.b;
            e(layoutParams);
            windowManager.addView(eVar2, layoutParams);
            return;
        }
        this.a.addView(view, layoutParams);
    }

    public final void b(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
        if (!(layoutParams instanceof WindowManager.LayoutParams) || basePopupHelper == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            layoutParams2.layoutInDisplayCutoutMode = 0;
        }
        if (basePopupHelper.R()) {
            PopupLog.h("WindowManagerProxy", "applyHelper  >>>  全屏（覆盖状态栏）");
            int i3 = layoutParams2.flags | 256;
            layoutParams2.flags = i3;
            if (i2 >= 28) {
                layoutParams2.layoutInDisplayCutoutMode = 1;
            }
            layoutParams2.flags = i3 | BaseCompoundFile.BIG_BLOCK_SIZE;
        }
    }

    public void c(boolean z) {
        try {
            e eVar = this.b;
            if (eVar != null) {
                removeViewImmediate(eVar);
            }
        } catch (Exception unused) {
        }
        if (z) {
            b.b().a(b.b().c(this));
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    public void d(MotionEvent motionEvent) {
        e eVar = this.b;
        if (eVar != null) {
            eVar.dispatchTouchEvent(motionEvent);
        }
    }

    public final ViewGroup.LayoutParams e(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            BasePopupHelper basePopupHelper = this.c;
            if (basePopupHelper != null) {
                if (basePopupHelper.F() > 1) {
                    layoutParams2.type = AidConstants.EVENT_REQUEST_FAILED;
                }
                layoutParams2.y = 0;
                layoutParams2.x = 0;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
            b(layoutParams2, this.c);
        }
        return layoutParams;
    }

    public final boolean f(View view) {
        return r.c.b.e(view) || r.c.b.f(view);
    }

    @Nullable
    public i g() {
        return b.b().d(this);
    }

    @Override // android.view.WindowManager
    public Display getDefaultDisplay() {
        WindowManager windowManager = this.a;
        if (windowManager == null) {
            return null;
        }
        return windowManager.getDefaultDisplay();
    }

    public void h() {
        e eVar;
        if (this.a == null || (eVar = this.b) == null) {
            return;
        }
        eVar.i();
    }

    public void i(boolean z) {
        e eVar;
        if (this.a == null || (eVar = this.b) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = eVar.getLayoutParams();
        if (layoutParams instanceof WindowManager.LayoutParams) {
            if (z) {
                ((WindowManager.LayoutParams) layoutParams).flags &= -9;
            } else {
                ((WindowManager.LayoutParams) layoutParams).flags |= 8;
            }
        }
        this.a.updateViewLayout(eVar, layoutParams);
    }

    @Override // android.view.ViewManager
    public void removeView(View view) {
        e eVar;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeView  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.h("WindowManagerProxy", objArr);
        b.b().f(this);
        if (this.a == null || view == null) {
            return;
        }
        if (f(view) && (eVar = this.b) != null) {
            this.a.removeView(eVar);
            this.b = null;
        } else {
            this.a.removeView(view);
        }
    }

    @Override // android.view.WindowManager
    public void removeViewImmediate(View view) {
        e eVar;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeViewImmediate  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.h("WindowManagerProxy", objArr);
        b.b().f(this);
        if (this.a == null || view == null) {
            return;
        }
        if (f(view) && (eVar = this.b) != null) {
            if (Build.VERSION.SDK_INT < 19 || eVar.isAttachedToWindow()) {
                this.a.removeViewImmediate(eVar);
                this.b.c(true);
                this.b = null;
                return;
            }
            return;
        }
        this.a.removeViewImmediate(view);
    }

    @Override // android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.updateViewLayout  >>>  ");
        sb.append(view == null ? null : view.getClass().getName());
        objArr[0] = sb.toString();
        PopupLog.h("WindowManagerProxy", objArr);
        if (this.a == null || view == null) {
            return;
        }
        if ((f(view) && this.b != null) || view == this.b) {
            WindowManager windowManager = this.a;
            e eVar = this.b;
            e(layoutParams);
            windowManager.updateViewLayout(eVar, layoutParams);
            return;
        }
        this.a.updateViewLayout(view, layoutParams);
    }
}
