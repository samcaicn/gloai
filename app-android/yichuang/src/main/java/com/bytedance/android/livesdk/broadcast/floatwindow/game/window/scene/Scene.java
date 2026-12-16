package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Scene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001J\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001J\u001a\u0010\u0016\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u001f\u0010\u001a\u001a\u0002H\u001b\"\b\b\u0000\u0010\u001b*\u00020\u000e2\b\b\u0001\u0010\u001c\u001a\u00020\u001d¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0013J\b\u0010 \u001a\u00020\rH\u0016J\u001a\u0010!\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010$\u001a\u00020\u0013H\u0016J\b\u0010%\u001a\u00020\u0013H\u0016J\b\u0010&\u001a\u00020\u0013H\u0016J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010(\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001J\u000e\u0010)\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001J\u000e\u0010*\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020\u0001J\b\u0010,\u001a\u00020\u0013H\u0016J\b\u0010-\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/Scene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/IScene;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "<set-?>", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/ISceneHost;", "host", "getHost", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/ISceneHost;", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "Landroid/view/View;", "view", "getView", "()Landroid/view/View;", "addScene", "", "scene", "addSceneAndRemoveSelf", "create", "container", "Landroid/view/ViewGroup;", "destroy", "findViewById", "T", "id", "", "(I)Landroid/view/View;", "finish", "getLifecycle", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "onDestroy", "onStart", "onStop", "onViewCreated", "pushScene", "pushSceneAndFinish", "removeScene", "", "start", "stop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class Scene implements IScene {
    private View a;
    private ISceneHost b;
    private final LifecycleRegistry c;
    private final Context d;

    public void F_() {
    }

    public abstract View a(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public void a(View view) {
        l.d(view, "view");
    }

    public void h() {
    }

    public void i() {
    }

    public Scene(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = new LifecycleRegistry((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getD() {
        return this.d;
    }

    public /* synthetic */ Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(getC(), Lifecycle.class, "com.byted.broadcast.lite");
    }

    /* renamed from: f, reason: from getter */
    public final View getA() {
        return this.a;
    }

    /* renamed from: g, reason: from getter */
    public LifecycleRegistry getC() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void a(ISceneHost iSceneHost, ViewGroup viewGroup) {
        ISceneHost iSceneHost2 = (ISceneHost) ZeusTransformUtils.wrapperContextForParams(iSceneHost, ISceneHost.class, "com.byted.broadcast.lite");
        l.d(viewGroup, "container");
        this.b = iSceneHost2;
        LayoutInflater from = LayoutInflater.from(this.d);
        l.b(from, "LayoutInflater.from(context)");
        View a = a(from, viewGroup);
        if (a != null) {
            viewGroup.addView(a);
            this.a = a;
            a(a);
        }
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void G_() {
        h();
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void H_() {
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        i();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void a() {
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        F_();
        View view = this.a;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            this.a = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        }
        this.b = (ISceneHost) ZeusTransformUtils.preCheckCast((Object) null, ISceneHost.class, "com.byted.broadcast.lite");
    }

    public final <T extends View> T a(int i) {
        View view = this.a;
        if (view == null) {
            l.a();
        }
        T t = (T) view.findViewById(i);
        l.b(t, "view!!.findViewById(id)");
        return t;
    }

    public final void c(IScene iScene) {
        IScene iScene2 = (IScene) ZeusTransformUtils.wrapperContextForParams(iScene, IScene.class, "com.byted.broadcast.lite");
        l.d(iScene2, "scene");
        ISceneHost iSceneHost = this.b;
        if (iSceneHost != null) {
            iSceneHost.a(iScene2);
        }
    }

    public final void d(IScene iScene) {
        IScene iScene2 = (IScene) ZeusTransformUtils.wrapperContextForParams(iScene, IScene.class, "com.byted.broadcast.lite");
        l.d(iScene2, "scene");
        ISceneHost iSceneHost = this.b;
        if (iSceneHost != null) {
            iSceneHost.b();
            iSceneHost.b(iScene2);
        }
    }
}
