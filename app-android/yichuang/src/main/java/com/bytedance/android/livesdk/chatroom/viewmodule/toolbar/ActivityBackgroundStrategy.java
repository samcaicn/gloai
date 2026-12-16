package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ActivityBackgroundStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0014\u0010\u000e\u001a\u00020\u000f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0003J\u0014\u0010\u0011\u001a\u00020\u000f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ActivityBackgroundStrategy;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleStrategy;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "manager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager;", "canShowNextBubble", "", "info", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", "onLoad", "", "onStart", "onUnload", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ActivityBackgroundStrategy implements LifecycleObserver, IToolbarBubbleStrategy {
    private IToolbarBubbleManager<?> a;
    private final Lifecycle b;

    public ActivityBackgroundStrategy(Context context) {
        Lifecycle lifecycle;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        Lifecycle lifecycle2 = null;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(context2, LifecycleOwner.class) ? null : context2, LifecycleOwner.class, "com.byted.broadcast.lite");
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b(context2), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                lifecycle2 = fragmentActivity.getLifecycle();
            }
        } else {
            lifecycle2 = lifecycle;
        }
        this.b = lifecycle2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void b(IToolbarBubbleManager.a aVar) {
        IToolbarBubbleManager.a aVar2 = (IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "info");
        IToolbarBubbleStrategy.a.a(this, aVar2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void c(IToolbarBubbleManager.a aVar) {
        IToolbarBubbleManager.a aVar2 = (IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "info");
        IToolbarBubbleStrategy.a.b(this, aVar2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void a(IToolbarBubbleManager<?> iToolbarBubbleManager) {
        IToolbarBubbleManager<?> iToolbarBubbleManager2 = (IToolbarBubbleManager) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleManager, IToolbarBubbleManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iToolbarBubbleManager2, "manager");
        this.a = iToolbarBubbleManager2;
        Lifecycle lifecycle = this.b;
        if (lifecycle != null) {
            lifecycle.addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public void b(IToolbarBubbleManager<?> iToolbarBubbleManager) {
        kotlin.jvm.internal.l.d((IToolbarBubbleManager) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleManager, IToolbarBubbleManager.class, "com.byted.broadcast.lite"), "manager");
        this.a = (IToolbarBubbleManager) ZeusTransformUtils.preCheckCast((Object) null, IToolbarBubbleManager.class, "com.byted.broadcast.lite");
        Lifecycle lifecycle = this.b;
        if (lifecycle != null) {
            lifecycle.removeObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, "com.byted.broadcast.lite"));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        IToolbarBubbleManager<?> iToolbarBubbleManager = this.a;
        if (iToolbarBubbleManager != null) {
            iToolbarBubbleManager.a();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleStrategy
    public boolean a(IToolbarBubbleManager.a aVar) {
        Lifecycle.State state;
        kotlin.jvm.internal.l.d((IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"), "info");
        Lifecycle lifecycle = this.b;
        if (lifecycle == null || (state = lifecycle.getCurrentState()) == null) {
            state = Lifecycle.State.RESUMED;
        }
        return state.isAtLeast(Lifecycle.State.STARTED);
    }
}
