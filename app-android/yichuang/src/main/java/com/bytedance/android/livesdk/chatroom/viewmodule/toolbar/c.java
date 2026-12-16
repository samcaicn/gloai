package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BothToolbarManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements n {
    private n a;
    private n b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(n nVar, n nVar2) {
        n nVar3 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        n nVar4 = (n) ZeusTransformUtils.wrapperContextForParams(nVar2, n.class, "com.byted.broadcast.lite");
        this.a = nVar3;
        this.b = nVar4;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ToolbarButton toolbarButton, n.b bVar) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        this.a.a(toolbarButton, bVar2);
        this.b.a(toolbarButton, bVar2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ExtendedToolbarButton extendedToolbarButton, n.b bVar) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        this.a.a(extendedToolbarButton, bVar2);
        this.b.a(extendedToolbarButton, bVar2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void b(ToolbarButton toolbarButton, n.b bVar) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        this.a.b(toolbarButton, bVar2);
        this.b.b(toolbarButton, bVar2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ToolbarButton toolbarButton, a aVar) {
        this.a.a(toolbarButton, aVar);
        this.b.a(toolbarButton, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public boolean a(ToolbarButton toolbarButton) {
        return this.a.a(toolbarButton) || this.b.a(toolbarButton);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ToolbarButton toolbarButton, int i) {
        this.a.a(toolbarButton, i);
        this.b.a(toolbarButton, i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ExtendedToolbarButton extendedToolbarButton, int i) {
        this.a.a(extendedToolbarButton, i);
        this.b.a(extendedToolbarButton, i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ExtendedToolbarButton extendedToolbarButton) {
        this.a.a(extendedToolbarButton);
        this.b.a(extendedToolbarButton);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void b(ExtendedToolbarButton extendedToolbarButton) {
        this.a.b(extendedToolbarButton);
        this.b.b(extendedToolbarButton);
    }
}
