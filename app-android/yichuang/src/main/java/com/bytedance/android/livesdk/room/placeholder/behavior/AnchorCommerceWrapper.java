package com.bytedance.android.livesdk.room.placeholder.behavior;

import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.aa;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnchorCommerceWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/room/placeholder/behavior/AnchorCommerceWrapper;", "Lcom/bytedance/android/livesdk/room/placeholder/behavior/ExternalButtonBehaviorWrapper;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "ext", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;", "(Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;)V", "onChanged", "", "kvData", "onLoad", "view", "Landroid/view/View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onUnload", "showCommerceToolbarButton", "status", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBroadcastStatus;", "show", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.placeholder.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AnchorCommerceWrapper extends ExternalButtonBehaviorWrapper implements Observer<d> {
    private final IExternalButton a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnchorCommerceWrapper(com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton> r0 = com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton r3 = (com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton) r3
            java.lang.String r0 = "ext"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.room.placeholder.behavior.AnchorCommerceWrapper.<init>(com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton):void");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.behavior.ExternalButtonBehaviorWrapper
    public void a(View view, a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        super.a(view, aVar);
        aVar.a("data_live_mini_app_commerce_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
    }

    public void a(d dVar) {
        String a = dVar != null ? dVar.a() : null;
        if (a != null && a.hashCode() == 919040494 && a.equals("data_live_mini_app_commerce_status")) {
            Object b = dVar.b();
            if (ZeusTransformUtils.instanceOf(b, aa.class)) {
                a((aa) ZeusTransformUtils.preCheckCast(b, aa.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.behavior.ExternalButtonBehaviorWrapper
    public void b(View view, a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        super.b(view, aVar);
        aVar.a((Observer<d>) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void a(aa aaVar) {
        if (aaVar.f() == 0) {
            a(false);
        } else if (aaVar.f() == 1) {
            a(true);
        }
    }

    private final void a(boolean z) {
        if (z) {
            al.a().a(ToolbarButton.COMMERCE.extended());
        } else {
            al.a().b(ToolbarButton.COMMERCE.extended());
        }
    }
}
