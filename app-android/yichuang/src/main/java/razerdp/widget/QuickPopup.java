package razerdp.widget;

import android.animation.Animator;
import android.view.View;
import android.view.animation.Animation;
import r.a.h;
import razerdp.basepopup.BaseLazyPopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class QuickPopup extends BaseLazyPopupWindow {

    /* renamed from: m, reason: collision with root package name */
    public h f658m;

    @Override // razerdp.basepopup.BasePopupWindow
    public void K(View view) {
        super.K(view);
        f0(this.f658m);
        throw null;
    }

    @Override // r.a.a
    public View b() {
        this.f658m.a();
        throw null;
    }

    public <C extends h> void f0(C c) {
        c.d();
        throw null;
    }

    @Override // razerdp.basepopup.BasePopupWindow
    public Animation t() {
        return this.f658m.b();
    }

    @Override // razerdp.basepopup.BasePopupWindow
    public Animator v() {
        return this.f658m.c();
    }

    @Override // razerdp.basepopup.BasePopupWindow
    public Animation x() {
        return this.f658m.e();
    }

    @Override // razerdp.basepopup.BasePopupWindow
    public Animator z() {
        return this.f658m.f();
    }
}
