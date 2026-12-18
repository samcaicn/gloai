package com.lynx.tasm.behavior;

import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.b_.i;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: TouchEventDispatcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r {
    private m a;
    private GestureDetector b;
    private com.lynx.tasm.behavior.a_.a c;
    private com.lynx.tasm.behavior.a_.a d;
    private boolean h;
    private boolean i;
    private boolean j;
    private PointF k;
    private LinkedList<com.lynx.tasm.behavior.a_.a> e = new LinkedList<>();
    private PointF f = new PointF(Float.MIN_VALUE, Float.MIN_VALUE);
    private float g = 0.0f;
    private final HashSet<Integer> l = new HashSet<>();

    static /* synthetic */ void a(r rVar, com.lynx.tasm.behavior.a_.a aVar, String str, float f, float f2) {
        rVar.a((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, f, f2);
    }

    static /* synthetic */ boolean a(r rVar, com.lynx.tasm.behavior.a_.a aVar) {
        return rVar.a((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public r(m mVar) {
        this.a = mVar;
        this.b = new GestureDetector((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new a(), new Handler(Looper.getMainLooper()));
    }

    public void a() {
        this.i = true;
    }

    public void a(LynxBaseUI lynxBaseUI) {
        HashSet<Integer> hashSet = this.l;
        if (hashSet != null) {
            hashSet.add(Integer.valueOf(lynxBaseUI.getSign()));
        }
    }

    public boolean b() {
        com.lynx.tasm.behavior.a_.a aVar = this.c;
        if (aVar == null) {
            return false;
        }
        while (aVar != null && aVar.parent() != aVar) {
            if (aVar.blockNativeEvent()) {
                return true;
            }
            aVar = aVar.parent();
        }
        return false;
    }

    public void a(float f) {
        this.g = f;
    }

    private boolean a(com.lynx.tasm.behavior.a_.a aVar) {
        com.lynx.tasm.behavior.a_.a aVar2 = (com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return false;
        }
        HashSet<Integer> hashSet = this.l;
        if (hashSet == null || hashSet.isEmpty()) {
            return true;
        }
        Boolean bool = true;
        while (true) {
            if (aVar2 == null || aVar2.parent() == aVar2) {
                break;
            }
            if (this.l.contains(Integer.valueOf(aVar2.getSign()))) {
                bool = false;
                break;
            }
            aVar2 = aVar2.parent();
        }
        return bool.booleanValue();
    }

    private void a(MotionEvent motionEvent) {
        this.h = false;
        this.f = new PointF(motionEvent.getX(), motionEvent.getY());
        this.i = false;
        this.k = new PointF(motionEvent.getX(), motionEvent.getY());
        this.l.clear();
    }

    private void d() {
        this.e.clear();
        com.lynx.tasm.behavior.a_.a aVar = this.c;
        if (aVar == null) {
            return;
        }
        while (aVar != null) {
            this.e.push(aVar);
            aVar = aVar.parent();
        }
        while (!this.e.isEmpty() && (((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(this.e.getLast(), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEvents() == null || !((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(this.e.getLast(), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEvents().containsKey("click"))) {
            this.e.removeLast();
        }
        Iterator<com.lynx.tasm.behavior.a_.a> it = this.e.iterator();
        while (it.hasNext()) {
            ((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(it.next(), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onResponseChain();
        }
        if (this.e.isEmpty()) {
            this.j = true;
        } else {
            this.j = false;
        }
    }

    private boolean b(MotionEvent motionEvent) {
        PointF pointF = this.k;
        if (pointF == null) {
            this.k = new PointF(motionEvent.getX(), motionEvent.getY());
            return true;
        }
        if (pointF.x == motionEvent.getX() && this.k.y == motionEvent.getY()) {
            return false;
        }
        PointF pointF2 = this.f;
        if (pointF2 == null || Math.abs(pointF2.x - motionEvent.getX()) > this.g || Math.abs(this.f.y - motionEvent.getY()) > this.g) {
            this.h = true;
        }
        this.j = this.i || !(this.e.isEmpty() || a((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(this.e.getLast(), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) || this.j || e(motionEvent);
        this.k.x = motionEvent.getX();
        this.k.y = motionEvent.getY();
        return true;
    }

    private void c(MotionEvent motionEvent) {
        if (!this.j && !this.i && !this.e.isEmpty() && this.e.getLast() != null && a((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(this.e.getLast(), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            a((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(this.e.getLast(), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "click", motionEvent.getX(), motionEvent.getY());
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("not click:");
        sb.append(this.j);
        sb.append(this.i);
        LinkedList<com.lynx.tasm.behavior.a_.a> linkedList = this.e;
        sb.append(linkedList != null ? Boolean.valueOf(linkedList.isEmpty()) : "");
        LLog.c("Lynx", sb.toString());
    }

    private void d(MotionEvent motionEvent) {
        if (!this.i && !this.h && a(this.c)) {
            a(this.c, "tap", motionEvent.getX(), motionEvent.getY());
            return;
        }
        LLog.c("Lynx", "not tap:" + this.i + this.h);
    }

    private void e() {
        Iterator<com.lynx.tasm.behavior.a_.a> it = this.e.iterator();
        while (it.hasNext()) {
            ((com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(it.next(), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).offResponseChain();
        }
        this.e.clear();
        this.l.clear();
    }

    public boolean a(MotionEvent motionEvent, UIGroup uIGroup) {
        m mVar;
        if (motionEvent.getActionMasked() == 0) {
            this.c = b(motionEvent, uIGroup);
            a(motionEvent);
            d();
            a(this.c, "touchstart", motionEvent.getX(), motionEvent.getY());
            this.c.dispatchTouch("touchstart", motionEvent);
        } else if (this.c != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1) {
                if (!this.c.ignoreFocus() && !this.i && a(this.c)) {
                    com.lynx.tasm.behavior.a_.a aVar = this.d;
                    com.lynx.tasm.behavior.a_.a aVar2 = this.c;
                    this.d = aVar2;
                    if (aVar2 != aVar) {
                        if (aVar2 != null && aVar2.isFocusable()) {
                            this.c.onFocusChanged(true, aVar != null && aVar.isFocusable());
                        }
                        if (aVar != null && aVar.isFocusable()) {
                            com.lynx.tasm.behavior.a_.a aVar3 = this.c;
                            aVar.onFocusChanged(false, aVar3 != null && aVar3.isFocusable());
                        }
                    }
                }
                a(this.c, "touchend", motionEvent.getX(), motionEvent.getY());
                this.c.dispatchTouch("touchend", motionEvent);
                c(motionEvent);
                d(motionEvent);
                e();
            } else if (actionMasked == 2) {
                if (b(motionEvent)) {
                    a(this.c, "touchmove", motionEvent.getX(), motionEvent.getY());
                }
                this.c.dispatchTouch("touchmove", motionEvent);
            } else if (actionMasked == 3) {
                a(this.c, "touchcancel", motionEvent.getX(), motionEvent.getY());
                this.c.dispatchTouch("touchcancel", motionEvent);
                e();
            } else {
                this.c.dispatchTouch(Integer.toString(motionEvent.getAction()), motionEvent);
            }
        }
        this.b.onTouchEvent(motionEvent);
        com.lynx.tasm.behavior.a_.a aVar4 = this.c;
        return (aVar4 == null || (mVar = this.a) == null || aVar4 == mVar.i()) ? false : true;
    }

    public void b(LynxBaseUI lynxBaseUI) {
        this.d = lynxBaseUI;
    }

    private i.a a(com.lynx.tasm.behavior.a_.a aVar, i.a aVar2) {
        com.lynx.tasm.behavior.a_.a aVar3 = (com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(aVar3, LynxBaseUI.class)) {
            return aVar2;
        }
        return aVar2.a(this.a.i().getBoundingClientRect(), ((LynxBaseUI) ZeusTransformUtils.preCheckCast(aVar3, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBoundingClientRect());
    }

    private void a(com.lynx.tasm.behavior.a_.a aVar, String str, float f, float f2) {
        com.lynx.tasm.behavior.a_.a aVar2 = (com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f() != null) {
            i.a aVar3 = new i.a(f, f2);
            f().a(new com.lynx.tasm.b_.i(aVar2.getSign(), str, aVar3, aVar3, a(aVar2, aVar3)));
            return;
        }
        LLog.c("Lynx", "sendTouchEvent: eventEmitter null");
    }

    private com.lynx.tasm.c f() {
        return ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j();
    }

    private com.lynx.tasm.behavior.a_.a b(MotionEvent motionEvent, UIGroup uIGroup) {
        if (uIGroup == null) {
            uIGroup = this.a.i();
        }
        return uIGroup.hitTest(motionEvent.getX(), motionEvent.getY());
    }

    private boolean e(MotionEvent motionEvent) {
        m mVar = this.a;
        if (mVar == null || mVar.i() == null) {
            return true;
        }
        LinkedList linkedList = new LinkedList();
        for (com.lynx.tasm.behavior.a_.a b = b(motionEvent, this.a.i()); b != null; b = b.parent()) {
            linkedList.push(b);
        }
        if (linkedList.size() < this.e.size()) {
            return true;
        }
        for (int i = 0; i < this.e.size(); i++) {
            com.lynx.tasm.behavior.a_.a aVar = (com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(this.e.get(i), com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null || aVar != linkedList.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* compiled from: TouchEventDispatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a extends GestureDetector.SimpleOnGestureListener {
        private a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (r.this.c != null) {
                r rVar = r.this;
                if (r.a(rVar, rVar.c)) {
                    r rVar2 = r.this;
                    r.a(rVar2, rVar2.c, "longpress", motionEvent.getX(), motionEvent.getY());
                }
            }
            super.onLongPress(motionEvent);
        }
    }

    public void c() {
        this.c = null;
        this.d = null;
        this.e.clear();
    }
}
