package com.bytedance.android.livesdk.room.placeholder.behavior;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AudienceCommerceWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0018B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0012\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/room/placeholder/behavior/AudienceCommerceWrapper;", "Lcom/bytedance/android/livesdk/room/placeholder/behavior/ExternalButtonBehaviorWrapper;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "ext", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;", "(Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "itemView", "Landroid/view/View;", "skinDisposable", "Lio/reactivex/disposables/Disposable;", "attachView", "", "detachView", "onChanged", "kvData", "onLoad", "view", "onUnload", "showCommerceToolbarButton", "shouldShow", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.placeholder.behavior.AudienceCommerceWrapper, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AudienceCommerceWrapper extends ExternalButtonBehaviorWrapper implements Observer<d> {
    public static final a a = new a(null);
    private View b;
    private com.bytedance.ies.sdk.widgets.a c;
    private Disposable d;
    private final IExternalButton e;

    public void a(d dVar) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AudienceCommerceWrapper(com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton> r0 = com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton r3 = (com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton) r3
            java.lang.String r0 = "ext"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.room.placeholder.behavior.AudienceCommerceWrapper.<init>(com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton):void");
    }

    public static final /* synthetic */ com.bytedance.ies.sdk.widgets.a b(AudienceCommerceWrapper audienceCommerceWrapper) {
        com.bytedance.ies.sdk.widgets.a aVar = audienceCommerceWrapper.c;
        if (aVar == null) {
            l.c("dataCenter");
        }
        return aVar;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: AudienceCommerceWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/room/placeholder/behavior/AudienceCommerceWrapper$Companion;", "", "()V", "SKIN_ANIMATION_VIEW_TAG", "", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.placeholder.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.behavior.ExternalButtonBehaviorWrapper
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.b = view;
        this.c = aVar;
        this.e.onLoad();
        a(true);
        View view2 = this.b;
        if (view2 == null) {
            l.c("itemView");
        }
        glide.a(view2, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_toolbar_commerce_more, "string", "ttlive_toolbar_commerce_more")), true);
    }

    private final void a() {
        View view = this.b;
        if (view == null) {
            l.c("itemView");
        }
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setClipChildren(false);
            if (((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildCount() > 0) {
                b();
            }
            View view2 = this.e.getView();
            this.e.onViewWillAttach(a(view));
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(view2);
            view.post((Runnable) ZeusTransformUtils.preCheckCast(new b(view), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceCommerceWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.placeholder.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ View b;

        b(View view) {
            this.b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudienceCommerceWrapper.this.e.onViewAttached(AudienceCommerceWrapper.this.a(this.b));
            AudienceCommerceWrapper.b(AudienceCommerceWrapper.this).c("cmd_specific_view_loaded", (Object) AudienceCommerceWrapper.this.e.getClass().getName());
        }
    }

    private final void b() {
        View view = this.b;
        if (view == null) {
            l.c("itemView");
        }
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            this.e.onViewWillDetach();
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllViews();
            view.post((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceCommerceWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.placeholder.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudienceCommerceWrapper.this.e.onViewDetached();
        }
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.behavior.ExternalButtonBehaviorWrapper
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        super.b(view, aVar);
        aVar.a((Observer<d>) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void a(boolean z) {
        if (z) {
            a();
            al.a().a(ToolbarButton.COMMERCE.extended());
        } else {
            b();
            al.a().b(ToolbarButton.COMMERCE.extended());
            com.bytedance.android.live.core.b_.a.c("AudienceCommerceWrapper", "dismiss commerce icon");
        }
    }
}
