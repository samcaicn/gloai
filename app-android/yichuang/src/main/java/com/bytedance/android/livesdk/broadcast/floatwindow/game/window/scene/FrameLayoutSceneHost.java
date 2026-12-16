package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FrameLayoutSceneHost.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nB1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096\u0001J\u001a\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u0097\u0001J\t\u0010\u0019\u001a\u00020\u000fH\u0096\u0001J\u0011\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096\u0001J\u0011\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096\u0001J\t\u0010\u001d\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u001e\u001a\u00020\u000fH\u0096\u0001¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/FrameLayoutSceneHost;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/ISceneHost;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "sceneHost", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/SceneHost;", "(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/SceneHost;)V", "add", "", "scene", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/IScene;", "create", "host", "container", "Landroid/view/ViewGroup;", "destroy", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "pop", "push", "remove", "", "start", "stop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FrameLayoutSceneHost extends FrameLayout implements ISceneHost {
    private final /* synthetic */ SceneHost a;

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void G_() {
        this.a.G_();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void H_() {
        this.a.H_();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void a() {
        this.a.a();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.ISceneHost
    public void a(IScene iScene) {
        IScene iScene2 = (IScene) ZeusTransformUtils.wrapperContextForParams(iScene, IScene.class, "com.byted.broadcast.lite");
        l.d(iScene2, "scene");
        this.a.a(iScene2);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.ISceneHost
    public void b() {
        this.a.b();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.ISceneHost
    public void b(IScene iScene) {
        IScene iScene2 = (IScene) ZeusTransformUtils.wrapperContextForParams(iScene, IScene.class, "com.byted.broadcast.lite");
        l.d(iScene2, "scene");
        this.a.b(iScene2);
    }

    public Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(this.a.getC(), Lifecycle.class, "com.byted.broadcast.lite");
    }

    private FrameLayoutSceneHost(Context context, AttributeSet attributeSet, int i, int i2, SceneHost sceneHost) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i, i2);
        this.a = sceneHost;
        sceneHost.a((ISceneHost) null, (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ FrameLayoutSceneHost(Context context, AttributeSet attributeSet, int i, int i2, int i3, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FrameLayoutSceneHost(android.content.Context r9, android.util.AttributeSet r10, int r11, int r12) {
        /*
            r8 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            r3 = r9
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r9 = android.util.AttributeSet.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r9, r1)
            r4 = r9
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r9 = "context"
            kotlin.jvm.internal.l.d(r3, r9)
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c.a$1 r9 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c.a$1
            r9.<init>(r3, r3)
            java.lang.Class<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c.e> r10 = com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.SceneHost.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r10, r1)
            r7 = r9
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c.e r7 = (com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.SceneHost) r7
            r2 = r8
            r5 = r11
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.FrameLayoutSceneHost.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene
    public void a(ISceneHost iSceneHost, ViewGroup viewGroup) {
        l.d(viewGroup, "container");
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("FrameLayoutSceneHost's create() should not be called"), Throwable.class, "com.byted.broadcast.lite"));
    }
}
