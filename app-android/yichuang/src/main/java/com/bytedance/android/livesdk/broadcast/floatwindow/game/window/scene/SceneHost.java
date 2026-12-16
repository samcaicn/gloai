package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: SceneHost.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\fH\u0016R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/SceneHost;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/Scene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/ISceneHost;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "container", "Landroid/view/ViewGroup;", "getContainer", "()Landroid/view/ViewGroup;", "scenes", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/IScene;", "add", "", "scene", "onDestroy", "onStart", "onStop", "pop", "push", "remove", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class SceneHost extends Scene implements ISceneHost {
    private final List<List<IScene>> a;

    public abstract ViewGroup E_();

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SceneHost(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            java.util.List r3 = (java.util.List) r3
            r2.a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.SceneHost.<init>(android.content.Context):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void h() {
        List list = (List) ZeusTransformUtils.preCheckCast(s.j(this.a), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IScene) ZeusTransformUtils.preCheckCast(it.next(), IScene.class, "com.byted.broadcast.lite")).G_();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void i() {
        List list = (List) ZeusTransformUtils.preCheckCast(s.j(this.a), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IScene) ZeusTransformUtils.preCheckCast(it.next(), IScene.class, "com.byted.broadcast.lite")).H_();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void F_() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            List list = (List) ZeusTransformUtils.preCheckCast(it.next(), List.class, "com.byted.broadcast.lite");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                ((IScene) ZeusTransformUtils.preCheckCast(it2.next(), IScene.class, "com.byted.broadcast.lite")).a();
            }
            list.clear();
        }
        this.a.clear();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.ISceneHost
    public void b(IScene iScene) {
        IScene iScene2 = (IScene) ZeusTransformUtils.wrapperContextForParams(iScene, IScene.class, "com.byted.broadcast.lite");
        l.d(iScene2, "scene");
        List list = (List) ZeusTransformUtils.preCheckCast(s.j(this.a), List.class, "com.byted.broadcast.lite");
        this.a.add(s.d(new IScene[]{iScene2}));
        iScene2.a((ISceneHost) ZeusTransformUtils.preCheckCast(this, ISceneHost.class, "com.byted.broadcast.lite"), E_());
        if (getC().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            iScene2.G_();
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((IScene) ZeusTransformUtils.preCheckCast(it.next(), IScene.class, "com.byted.broadcast.lite")).H_();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.ISceneHost
    public void a(IScene iScene) {
        IScene iScene2 = (IScene) ZeusTransformUtils.wrapperContextForParams(iScene, IScene.class, "com.byted.broadcast.lite");
        l.d(iScene2, "scene");
        if (this.a.isEmpty()) {
            this.a.add(s.d(new IScene[]{iScene2}));
        } else {
            ((List) ZeusTransformUtils.preCheckCast(s.i(this.a), List.class, "com.byted.broadcast.lite")).add(iScene2);
        }
        iScene2.a((ISceneHost) ZeusTransformUtils.preCheckCast(this, ISceneHost.class, "com.byted.broadcast.lite"), E_());
        if (getC().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            iScene2.G_();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.ISceneHost
    public void b() {
        if (this.a.isEmpty()) {
            return;
        }
        List<List<IScene>> list = this.a;
        List list2 = (List) ZeusTransformUtils.preCheckCast(list.remove(s.a(list)), List.class, "com.byted.broadcast.lite");
        if (getC().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IScene) ZeusTransformUtils.preCheckCast(it.next(), IScene.class, "com.byted.broadcast.lite")).H_();
            }
            List list3 = (List) ZeusTransformUtils.preCheckCast(s.j(this.a), List.class, "com.byted.broadcast.lite");
            if (list3 != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    ((IScene) ZeusTransformUtils.preCheckCast(it2.next(), IScene.class, "com.byted.broadcast.lite")).G_();
                }
            }
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((IScene) ZeusTransformUtils.preCheckCast(it3.next(), IScene.class, "com.byted.broadcast.lite")).a();
        }
    }
}
