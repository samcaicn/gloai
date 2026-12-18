package com.lynx.tasm.behavior.b_;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.animation.a_.b;
import com.lynx.tasm.behavior.b_.b;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: HeroAnimOwner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private final LynxUI a;
    private com.lynx.tasm.animation.a e;
    private com.lynx.tasm.animation.a f;
    private com.lynx.tasm.animation.a g;
    private com.lynx.tasm.animation.a h;
    private String i;
    private int com.lynx.tasm.behavior.b_.b = 0;
    private ViewGroup c = null;
    private UIGroup d = null;
    private volatile boolean j = false;
    private volatile boolean k = false;
    private HashMap<String, com.lynx.tasm.behavior.b_.b.c> l = new HashMap<>();

    public a(LynxUI lynxUI) {
        this.a = lynxUI;
    }

    private <T extends View> void c(String str) {
        View a = com.lynx.tasm.behavior.b_.b.b().a(str, this.a);
        UIBody.a a2 = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().a();
        if (a2 != null) {
            View view = this.a.getView();
            if (a != null) {
                view.setVisibility(a.getVisibility());
                view.setAlpha(a.getAlpha());
                view.setTranslationX(a.getTranslationX());
                view.setTranslationY(a.getTranslationY());
                view.setRotation(a.getRotation());
                view.setRotationX(a.getRotationX());
                view.setRotationY(a.getRotationY());
                view.setScaleX(a.getScaleX());
                view.setScaleY(a.getScaleY());
                int width = a.getWidth();
                int height = a.getHeight();
                if (ZeusTransformUtils.instanceOf(a2.getRootView(), ViewGroup.class)) {
                    ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(a2.getRootView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (view.getParent() != null) {
                        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(view.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = viewGroup2;
                        int childCount = viewGroup2.getChildCount();
                        int i = 0;
                        while (true) {
                            if (i >= childCount) {
                                break;
                            }
                            if (view == this.c.getChildAt(i)) {
                                this.b = i;
                                break;
                            }
                            i++;
                        }
                        this.c.removeView(view);
                        this.d = (UIGroup) ZeusTransformUtils.preCheckCast(this.a.getParent(), UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(width, height);
                    int[] iArr = new int[2];
                    a.getLocationInWindow(iArr);
                    marginLayoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                    viewGroup.addView(view, marginLayoutParams);
                    k.a(new Runnable() { // from class: com.lynx.tasm.behavior.b_.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.a.setAnimation(a.this.e);
                            a.this.a.requestLayout();
                        }
                    });
                    return;
                }
                return;
            }
            k.a(new Runnable() { // from class: com.lynx.tasm.behavior.b_.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a.setAnimation(a.this.e);
                    if (a.this.a.getKeyframeManager() != null) {
                        a.this.a.getKeyframeManager().c();
                    }
                }
            });
        }
    }

    public void a(String str) {
        com.lynx.tasm.behavior.b_.b.c cVar = (com.lynx.tasm.behavior.b_.b.c) ZeusTransformUtils.preCheckCast(this.l.get(str), com.lynx.tasm.behavior.b_.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar != null) {
            cVar.a(str);
            this.l.remove(str);
        }
    }

    public void a(com.lynx.tasm.animation.a aVar) {
        this.e = aVar;
    }

    public void com.lynx.tasm.behavior.b_.b(com.lynx.tasm.animation.a aVar) {
        this.f = aVar;
    }

    public void c(com.lynx.tasm.animation.a aVar) {
        this.g = aVar;
    }

    public void d(com.lynx.tasm.animation.a aVar) {
        this.h = aVar;
    }

    public void a() {
        com.lynx.tasm.animation.a aVar;
        if (!com.lynx.tasm.behavior.b_.b.b().a() || e() || (aVar = this.g) == null) {
            return;
        }
        this.a.setAnimation(aVar);
        if (this.a.getKeyframeManager() != null) {
            this.a.getKeyframeManager().c();
        }
    }

    public void com.lynx.tasm.behavior.b_.b() {
        com.lynx.tasm.animation.a aVar;
        if (!com.lynx.tasm.behavior.b_.b.b().a() || e() || (aVar = this.h) == null) {
            return;
        }
        this.a.setAnimation(aVar);
        if (this.a.getKeyframeManager() != null) {
            this.a.getKeyframeManager().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.c != null) {
            View view = this.a.getView();
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            viewGroup.removeView(view);
            int[] iArr = new int[2];
            this.c.getLocationOnScreen(iArr);
            this.d.removeChild(this.a);
            this.d.insertChild(this.a, this.b);
            this.a.updateLayout(view.getLeft() + iArr[0], view.getTop() - iArr[1], layoutParams.width, layoutParams.height, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, this.a.getBound());
        }
    }

    private void d() {
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().a().getRootView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View view = this.a.getView();
        view.getLocationInWindow(new int[2]);
        ViewParent parent = view.getParent();
        if (parent != null) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(view);
        }
        viewGroup.addView(view);
        this.a.setAnimation(this.f);
        if (this.a.getKeyframeManager() != null) {
            this.a.getKeyframeManager().c();
        }
    }

    public void a(com.lynx.tasm.behavior.b_.b.c cVar) {
        com.lynx.tasm.animation.a aVar;
        com.lynx.tasm.behavior.b_.b.c cVar2 = (com.lynx.tasm.behavior.b_.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.lynx.tasm.behavior.b_.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!com.lynx.tasm.behavior.b_.b.b().a() || e() || (aVar = this.f) == null) {
            return;
        }
        this.l.put(aVar.a(), new com.lynx.tasm.behavior.b_.b.c(this, cVar2) { // from class: com.lynx.tasm.behavior.b_.a.3
            final /* synthetic */ com.lynx.tasm.behavior.b_.b.c a;
            final /* synthetic */ a com.lynx.tasm.behavior.b_.b;

            {
                com.lynx.tasm.behavior.b_.b.c cVar3 = (com.lynx.tasm.behavior.b_.b.c) ZeusTransformUtils.wrapperContextForParams(cVar2, com.lynx.tasm.behavior.b_.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = cVar3;
            }

            @Override // com.lynx.tasm.animation.a_.b.c
            public void a(String str) {
                this.b.l.remove(str);
                View view = this.b.a.getView();
                ViewParent parent = view.getParent();
                if (parent != null) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(view);
                }
                com.lynx.tasm.behavior.b_.b.c cVar3 = this.a;
                if (cVar3 != null) {
                    cVar3.a();
                }
                this.b.k = false;
            }
        });
        if (this.i != null) {
            this.k = true;
            d();
        } else {
            this.a.setAnimation(this.f);
            if (this.a.getKeyframeManager() != null) {
                this.a.getKeyframeManager().c();
            }
        }
    }

    public void a(com.lynx.tasm.behavior.b_.b.InterfaceC0154b interfaceC0154b) {
        com.lynx.tasm.animation.a aVar;
        com.lynx.tasm.behavior.b_.b.InterfaceC0154b interfaceC0154b2 = (com.lynx.tasm.behavior.b_.b.InterfaceC0154b) ZeusTransformUtils.wrapperContextForParams(interfaceC0154b, com.lynx.tasm.behavior.b_.b.InterfaceC0154b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!com.lynx.tasm.behavior.b_.b.b().a() || e() || (aVar = this.e) == null) {
            return;
        }
        if (this.i != null) {
            this.j = true;
            c(this.i);
            this.l.put(this.e.a(), new com.lynx.tasm.behavior.b_.b.c(this, interfaceC0154b2) { // from class: com.lynx.tasm.behavior.b_.a.4
                final /* synthetic */ com.lynx.tasm.behavior.b_.b.InterfaceC0154b a;
                final /* synthetic */ a com.lynx.tasm.behavior.b_.b;

                {
                    com.lynx.tasm.behavior.b_.b.InterfaceC0154b interfaceC0154b3 = (com.lynx.tasm.behavior.b_.b.InterfaceC0154b) ZeusTransformUtils.wrapperContextForParams(interfaceC0154b2, com.lynx.tasm.behavior.b_.b.InterfaceC0154b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.b = this;
                    this.a = interfaceC0154b3;
                }

                @Override // com.lynx.tasm.animation.a_.b.c
                public void a(String str) {
                    this.b.l.remove(str);
                    this.b.c();
                    com.lynx.tasm.behavior.b_.b.InterfaceC0154b interfaceC0154b3 = this.a;
                    if (interfaceC0154b3 != null) {
                        interfaceC0154b3.a();
                    }
                    this.b.j = false;
                }
            });
        } else {
            this.a.setAnimation(aVar);
            if (this.a.getKeyframeManager() != null) {
                this.a.getKeyframeManager().c();
            }
        }
    }

    private boolean e() {
        return this.j || this.k;
    }

    public void com.lynx.tasm.behavior.b_.b(String str) {
        this.i = str;
        com.lynx.tasm.behavior.b_.b.b().a(this.a, str);
    }
}
