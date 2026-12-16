package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarInteractMoreBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarInteractMoreBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "parentBehavior", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;)V", "onClick", "", "v", "Landroid/view/View;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ToolbarInteractMoreBehavior implements n.b {

    /* renamed from: a, reason: collision with root package name */
    private final n.b f4773a;

    public /* synthetic */ void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        n.b.-CC.$default$a(this, view, aVar);
    }

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.-CC.$default$a(this, aVar);
    }

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d dVar) {
        n.b.-CC.$default$a(this, dVar);
    }

    public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        n.b.-CC.$default$b(this, view, aVar);
    }

    public /* synthetic */ void b(boolean z) {
        n.b.-CC.$default$b(this, z);
    }

    public ToolbarInteractMoreBehavior(n.b bVar) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "parentBehavior");
        this.f4773a = bVar2;
    }

    public void onClick(View v) {
        l.d(v, "v");
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.fp;
        l.b(cVar, "LivePluginProperties.LIVE_LAST_CLICK_APPLY_ICON");
        cVar.setValue(Long.valueOf(System.currentTimeMillis()));
        this.f4773a.onClick(v);
        com.bytedance.android.live.linkpk.d.h().r = "more_panel_show";
    }
}
