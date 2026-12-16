package r.a;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import jxl.biff.BaseCompoundFile;
import razerdp.basepopup.BasePopupHelper;

/* compiled from: PopupWindowProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g extends PopupWindow {
    public a a;
    public boolean b;
    public boolean c;

    /* compiled from: PopupWindowProxy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a extends ContextWrapper {
        public BasePopupHelper a;
        public i b;

        public a(Context context, BasePopupHelper basePopupHelper) {
            super(context);
            this.a = basePopupHelper;
        }

        public void a(boolean z) {
            i iVar = this.b;
            if (iVar != null) {
                iVar.c(z);
            }
            if (z) {
                this.a = null;
                this.b = null;
            }
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if (TextUtils.equals(str, "window")) {
                i iVar = this.b;
                if (iVar != null) {
                    return iVar;
                }
                i iVar2 = new i((WindowManager) super.getSystemService(str), this.a);
                this.b = iVar2;
                return iVar2;
            }
            return super.getSystemService(str);
        }
    }

    public g(a aVar) {
        super(aVar);
        this.b = true;
        this.a = aVar;
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        setInputMethodMode(1);
    }

    public void a(boolean z) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(z);
        }
        r.c.c.a(getContentView());
        if (z) {
            this.a = null;
        }
    }

    public final void b() {
        this.b = isFocusable();
        setFocusable(false);
        this.c = true;
    }

    public boolean c(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i2 = activity.getWindow().getAttributes().flags;
            int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
            return ((i2 & 1024) == 0 && (windowSystemUiVisibility & 2) == 0 && (windowSystemUiVisibility & BaseCompoundFile.BIG_BLOCK_SIZE) == 0) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void d(Activity activity) {
        if (this.c) {
            getContentView().setSystemUiVisibility(5894);
            g();
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        BasePopupHelper basePopupHelper;
        a aVar = this.a;
        if (aVar == null || (basePopupHelper = aVar.a) == null) {
            return;
        }
        basePopupHelper.f(true);
    }

    public void e(Activity activity) {
        if (c(activity)) {
            b();
        }
    }

    public i f() {
        i iVar;
        a aVar = this.a;
        if (aVar == null || (iVar = aVar.b) == null) {
            return null;
        }
        return iVar.g();
    }

    public final void g() {
        i iVar;
        a aVar = this.a;
        if (aVar != null && (iVar = aVar.b) != null) {
            iVar.i(this.b);
        }
        this.c = false;
    }

    public void h() {
        try {
            try {
                super.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            a(false);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i2, int i3, int i4) {
        if (isShowing()) {
            return;
        }
        Activity b = r.c.c.b(view.getContext());
        if (b == null) {
            Log.e("PopupWindowProxy", "please make sure that context is instance of activity");
            return;
        }
        e(b);
        super.showAtLocation(view, i2, i3, i4);
        d(b);
    }

    @Override // android.widget.PopupWindow
    public void update() {
        try {
            this.a.b.h();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
