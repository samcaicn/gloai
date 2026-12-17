package com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController;
import com.bytedance.android.livesdk.chatroom.service.BarrageInternalService;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggCountFlipperLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DiggCountFlipperLayoutControllerImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u001c\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/DiggCountFlipperLayoutControllerImpl;", "Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController$Initializer;", "(Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController$Initializer;)V", "added", "", "countFlipperLayout", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggCountFlipperLayout;", "countView", "Landroid/view/View;", "descriptionFlipperLayout", "descriptionView", "isAnchor", "normalFlipperLayout", "normalView", "ensureStarted", "", "load", "provideViewToHide", "replaceView", "originView", "newView", "unload", "updateCount", "count", "", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggCountFlipperLayoutControllerImpl extends DiggCountFlipperLayoutController {

    @Deprecated
    public static final a a = new a(null);
    private View b;
    private DiggCountFlipperLayout c;
    private View d;
    private DiggCountFlipperLayout e;
    private View f;
    private DiggCountFlipperLayout g;
    private boolean h;
    private boolean i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DiggCountFlipperLayoutControllerImpl(com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a r4) {
        /*
            r3 = this;
            java.lang.Class<com.bytedance.android.livesdk.barrage.c$a> r0 = com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdk.barrage.c$a r4 = (com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a) r4
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4)
            java.lang.Class<com.bytedance.android.live.room.m> r4 = com.bytedance.android.live.room.m.class
            com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.m.e.a(r4)
            java.lang.String r0 = "ServiceManager.getServic…Service::class.java\n    )"
            kotlin.jvm.internal.l.b(r4, r0)
            java.lang.Class<com.bytedance.android.live.room.m> r0 = com.bytedance.android.live.room.m.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            com.bytedance.android.live.room.m r4 = (com.bytedance.android.live.room.m) r4
            com.bytedance.android.livesdkapi.depend.model.live.Room r4 = r4.getCurrentRoom()
            if (r4 == 0) goto L36
            com.bytedance.android.live.base.model.user.User r4 = r4.getOwner()
            if (r4 == 0) goto L36
            java.lang.String r4 = r4.getId()
            goto L37
        L36:
            r4 = 0
        L37:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.m.e.a(r0)
            java.lang.Class<com.bytedance.android.live.user.IUserService> r2 = com.bytedance.android.live.user.IUserService.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            com.bytedance.android.livesdk.user.f r0 = r0.user()
            java.lang.String r0 = r0.b()
            boolean r4 = kotlin.jvm.internal.l.a(r4, r0)
            r3.i = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.DiggCountFlipperLayoutControllerImpl.<init>(com.bytedance.android.livesdk.barrage.c$a):void");
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void b() {
        BarrageInternalService.a.a((DiggCountFlipperLayoutControllerImpl) ZeusTransformUtils.preCheckCast(this, DiggCountFlipperLayoutControllerImpl.class, "com.byted.broadcast.lite"));
        f();
        DiggWidget a2 = BarrageInternalService.a.a();
        if (a2 != null) {
            a(a2.getW());
        }
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void c() {
        BarrageInternalService.a.a((DiggCountFlipperLayoutControllerImpl) ZeusTransformUtils.preCheckCast((Object) null, DiggCountFlipperLayoutControllerImpl.class, "com.byted.broadcast.lite"));
        this.h = false;
        a((View) ZeusTransformUtils.preCheckCast(this.c, View.class, "com.byted.broadcast.lite"), this.b);
        a((View) ZeusTransformUtils.preCheckCast(this.e, View.class, "com.byted.broadcast.lite"), this.d);
        a((View) ZeusTransformUtils.preCheckCast(this.g, View.class, "com.byted.broadcast.lite"), this.f);
        this.b = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        this.c = (DiggCountFlipperLayout) ZeusTransformUtils.preCheckCast((Object) null, DiggCountFlipperLayout.class, "com.byted.broadcast.lite");
        this.d = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        this.e = (DiggCountFlipperLayout) ZeusTransformUtils.preCheckCast((Object) null, DiggCountFlipperLayout.class, "com.byted.broadcast.lite");
        this.f = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        this.g = (DiggCountFlipperLayout) ZeusTransformUtils.preCheckCast((Object) null, DiggCountFlipperLayout.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController
    public View a() {
        View view;
        if (this.h) {
            DiggCountFlipperLayout diggCountFlipperLayout = this.g;
            if (diggCountFlipperLayout == null) {
                diggCountFlipperLayout = this.c;
            }
            view = (View) ZeusTransformUtils.preCheckCast(diggCountFlipperLayout, View.class, "com.byted.broadcast.lite");
        } else {
            view = this.f;
            if (view == null) {
                view = this.b;
            }
        }
        if (view == null) {
            l.a();
        }
        return view;
    }

    public final void a(int i) {
        f();
        DiggCountFlipperLayout diggCountFlipperLayout = this.c;
        if (diggCountFlipperLayout != null) {
            diggCountFlipperLayout.a(i);
        }
        DiggCountFlipperLayout diggCountFlipperLayout2 = this.e;
        if (diggCountFlipperLayout2 != null) {
            diggCountFlipperLayout2.a(i);
        }
    }

    private final void f() {
        IService a2 = e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        View view = null;
        Integer valueOf = currentRoom != null ? Integer.valueOf(currentRoom.anchorTabType) : null;
        if (valueOf != null && valueOf.intValue() == 4 && !this.i) {
            DiggCountFlipperLayout diggCountFlipperLayout = this.c;
            if (diggCountFlipperLayout != null) {
                diggCountFlipperLayout.setVisibility(8);
            }
            DiggCountFlipperLayout diggCountFlipperLayout2 = this.e;
            if (diggCountFlipperLayout2 != null) {
                diggCountFlipperLayout2.setVisibility(8);
            }
            DiggCountFlipperLayout diggCountFlipperLayout3 = this.g;
            if (diggCountFlipperLayout3 != null) {
                diggCountFlipperLayout3.setVisibility(8);
            }
        }
        if (this.h) {
            return;
        }
        if (getA().c() != null && getA().d() != null) {
            View c = getA().c();
            if (c != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "it.context");
                DiggCountFlipperLayout diggCountFlipperLayout4 = new DiggCountFlipperLayout(context, null, c, null, getA().getB(), 10, null);
                this.e = diggCountFlipperLayout4;
                a(c, (View) ZeusTransformUtils.preCheckCast(diggCountFlipperLayout4, View.class, "com.byted.broadcast.lite"));
            } else {
                c = null;
            }
            this.d = c;
            View d = getA().d();
            if (d != null) {
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context2, "it.context");
                DiggCountFlipperLayout diggCountFlipperLayout5 = new DiggCountFlipperLayout(context2, null, null, d, getA().getB(), 6, null);
                this.g = diggCountFlipperLayout5;
                a(d, (View) ZeusTransformUtils.preCheckCast(diggCountFlipperLayout5, View.class, "com.byted.broadcast.lite"));
                view = d;
            }
            this.f = view;
        } else {
            View b = getA().b();
            if (b != null) {
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context3, "it.context");
                DiggCountFlipperLayout diggCountFlipperLayout6 = new DiggCountFlipperLayout(context3, b, null, null, getA().getB(), 12, null);
                this.c = diggCountFlipperLayout6;
                a(b, (View) ZeusTransformUtils.preCheckCast(diggCountFlipperLayout6, View.class, "com.byted.broadcast.lite"));
                view = b;
            }
            this.b = view;
        }
        this.h = true;
    }

    private final void a(View view, View view2) {
        if (view == null || view2 == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
        int indexOfChild = viewGroup.indexOfChild(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        viewGroup.removeView(view);
        ViewParent parent2 = view2.getParent();
        if (!ZeusTransformUtils.instanceOf(parent2, ViewGroup.class)) {
            parent2 = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup2 != null) {
            viewGroup2.removeView(view2);
        }
        viewGroup.addView(view2, indexOfChild, layoutParams);
    }

    /* compiled from: DiggCountFlipperLayoutControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/DiggCountFlipperLayoutControllerImpl$Companion;", "", "()V", "ROOM_ANCHOR_TAB_TYPE_EMPTY", "", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
