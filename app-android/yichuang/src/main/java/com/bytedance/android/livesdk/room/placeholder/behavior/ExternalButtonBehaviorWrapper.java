package com.bytedance.android.livesdk.room.placeholder.behavior;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ExternalButtonBehaviorWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/room/placeholder/behavior/ExternalButtonBehaviorWrapper;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "ext", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;", "(Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;)V", "getViewRect", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/Rect;", "view", "Landroid/view/View;", "onClick", "", "v", "onLoad", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.placeholder.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ExternalButtonBehaviorWrapper implements n.b {
    private final IExternalButton a;

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.-CC.$default$a(this, aVar);
    }

    public /* synthetic */ void a(d dVar) {
        n.b.-CC.$default$a(this, dVar);
    }

    public /* synthetic */ void b(boolean z) {
        n.b.-CC.$default$b(this, z);
    }

    public ExternalButtonBehaviorWrapper(IExternalButton iExternalButton) {
        IExternalButton iExternalButton2 = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(iExternalButton, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton2, "ext");
        this.a = iExternalButton2;
    }

    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.a.onLoad();
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setClipChildren(false);
            View view2 = this.a.getView();
            this.a.onViewWillAttach(a(view));
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(view2);
            view.post((Runnable) ZeusTransformUtils.preCheckCast(new a(view), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: ExternalButtonBehaviorWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.placeholder.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Runnable {
        final /* synthetic */ View b;

        a(View view) {
            this.b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExternalButtonBehaviorWrapper.this.a.onViewAttached(ExternalButtonBehaviorWrapper.this.a(this.b));
        }
    }

    public final Rect a(View view) {
        l.d(view, "view");
        return new Rect(kotlin.b.a.a(view.getX()), kotlin.b.a.a(view.getY()), view.getWidth(), view.getHeight());
    }

    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            this.a.onViewWillDetach();
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(this.a.getView());
            this.a.onViewDetached();
        }
        this.a.onUnload();
    }

    public void onClick(View v) {
        if (!l.a(v, this.a.getView())) {
            this.a.getView().callOnClick();
        }
    }
}
