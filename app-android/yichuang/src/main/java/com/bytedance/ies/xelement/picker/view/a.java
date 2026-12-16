package com.bytedance.ies.xelement.picker.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasePickerView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a {
    protected ViewGroup a;
    protected int b;
    protected View c;
    protected boolean d;
    private Context e;
    private ViewGroup f;
    private ViewGroup g;
    private com.bytedance.ies.xelement.picker.e.e h;
    private boolean i;
    private Animation j;
    private Animation k;
    private boolean l;
    private Dialog m;
    private boolean n;
    private View.OnKeyListener o;
    private final View.OnTouchListener p;

    public abstract com.bytedance.ies.xelement.picker.c.a a();

    public void d() {
    }

    public boolean m() {
        return false;
    }

    public a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 80;
        this.n = true;
        this.d = false;
        this.o = new View.OnKeyListener() { // from class: com.bytedance.ies.xelement.picker.view.a.4
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent.getAction() != 0 || !a.this.f()) {
                    return false;
                }
                a.this.g();
                return true;
            }
        };
        this.p = new View.OnTouchListener() { // from class: com.bytedance.ies.xelement.picker.view.a.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                a.this.g();
                return false;
            }
        };
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void b() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater from = LayoutInflater.from(this.e);
        if (m()) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(from, ZeusTransformUtils.mapRes(R.layout.lynx_layout_basepicker, "layout", "lynx_layout_basepicker"), (ViewGroup) null, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.g = viewGroup;
            viewGroup.setBackgroundColor(0);
            this.a = (ViewGroup) ZeusTransformUtils.preCheckCast(this.g.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            this.a.setLayoutParams(layoutParams);
            j();
        } else {
            if (a().d == null) {
                a().d = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(this.e, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDecorView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(from, ZeusTransformUtils.mapRes(R.layout.lynx_layout_basepicker, "layout", "lynx_layout_basepicker"), a().d, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.f = viewGroup2;
            viewGroup2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            if (a().u != -1) {
                this.f.setBackgroundColor(a().u);
            }
            ViewGroup viewGroup3 = (ViewGroup) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = viewGroup3;
            viewGroup3.setLayoutParams(layoutParams);
        }
        a(true);
        a(new com.bytedance.ies.xelement.picker.e.e() { // from class: com.bytedance.ies.xelement.picker.view.a.1
            @Override // com.bytedance.ies.xelement.picker.e.e
            public void a(Object obj) {
                if (a.this.d || a.this.a().a == null) {
                    return;
                }
                a.this.a().a.a();
            }
        });
    }

    public void c() {
        this.k = o();
        this.j = p();
    }

    public void a(View view) {
        this.c = view;
        e();
    }

    public void e() {
        if (m()) {
            q();
        } else {
            if (f()) {
                return;
            }
            this.l = true;
            c(this.f);
            this.f.requestFocus();
        }
    }

    private void n() {
        Dialog l;
        if (!m() || (l = l()) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        k().setLayoutParams(layoutParams);
        Window window = l.getWindow();
        if (window != null) {
            window.setWindowAnimations(ZeusTransformUtils.mapRes(R.style.lynx_picker_slide_anim, "style", "lynx_picker_slide_anim"));
            window.setGravity(80);
            window.setDimAmount(0.3f);
        }
    }

    public void b(View view) {
        n();
        a(view);
    }

    private void c(View view) {
        a().d.addView(view);
        if (this.n) {
            this.a.startAnimation(this.k);
        }
    }

    public boolean f() {
        if (m()) {
            return false;
        }
        return this.f.getParent() != null || this.l;
    }

    public void g() {
        if (m()) {
            r();
            return;
        }
        if (this.i) {
            return;
        }
        if (this.n) {
            this.j.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.ies.xelement.picker.view.a.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    a.this.h();
                }
            });
            this.a.startAnimation(this.j);
        } else {
            h();
        }
        this.i = true;
    }

    public void h() {
        a().d.post(new Runnable() { // from class: com.bytedance.ies.xelement.picker.view.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.a().d.removeView(a.this.f);
                a.this.l = false;
                a.this.i = false;
                if (a.this.h != null) {
                    a.this.h.a(a.this);
                }
            }
        });
    }

    private Animation o() {
        return AnimationUtils.loadAnimation(this.e, com.bytedance.ies.xelement.picker.g.a.a(this.b, true));
    }

    private Animation p() {
        return AnimationUtils.loadAnimation(this.e, com.bytedance.ies.xelement.picker.g.a.a(this.b, false));
    }

    public a a(com.bytedance.ies.xelement.picker.e.e eVar) {
        this.h = (com.bytedance.ies.xelement.picker.e.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.ies.xelement.picker.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public void a(boolean z) {
        ViewGroup viewGroup;
        if (m()) {
            viewGroup = this.g;
        } else {
            viewGroup = this.f;
        }
        viewGroup.setFocusable(z);
        viewGroup.setFocusableInTouchMode(z);
        if (z) {
            viewGroup.setOnKeyListener(this.o);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    public a b(boolean z) {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            View findViewById = viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.outmost_container, "id", "outmost_container"));
            if (z) {
                findViewById.setOnTouchListener(this.p);
            } else {
                findViewById.setOnTouchListener(null);
            }
        }
        return this;
    }

    public void i() {
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.setCancelable(a().x);
        }
    }

    public View a(int i) {
        return this.a.findViewById(i);
    }

    public void j() {
        if (this.g != null) {
            Dialog dialog = new Dialog(this.e, ZeusTransformUtils.mapRes(R.style.custom_dialog2, "style", "custom_dialog2"));
            this.m = dialog;
            dialog.setCancelable(a().x);
            this.m.setContentView(this.g);
            Window window = this.m.getWindow();
            if (window != null) {
                window.setWindowAnimations(ZeusTransformUtils.mapRes(R.style.lynx_picker_scale_anim, "style", "lynx_picker_scale_anim"));
                window.setGravity(17);
            }
            this.m.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.ies.xelement.picker.view.a.6
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (a.this.h != null) {
                        a.this.h.a(a.this);
                    }
                }
            });
        }
    }

    private void q() {
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.show();
            WindowManager.LayoutParams attributes = this.m.getWindow().getAttributes();
            attributes.width = -1;
            this.m.getWindow().setAttributes(attributes);
        }
    }

    private void r() {
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public ViewGroup k() {
        return this.a;
    }

    public Dialog l() {
        return this.m;
    }
}
