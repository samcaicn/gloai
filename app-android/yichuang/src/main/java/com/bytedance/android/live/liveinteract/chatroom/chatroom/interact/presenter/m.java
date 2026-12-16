package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.l;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.b;
import com.bytedance.android.live.network.response.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: InteractDialogSettingPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class m extends l.a {
    public m(l.b bVar) {
        super(bVar);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.l.a
    public void a(boolean z) {
        y yVar = (y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).settings(z ? 1 : 0).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite");
        Consumer consumer = new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$m$JW5czUYdYyyjlzlZkNFF8llvH_A
            public final void accept(Object obj) {
                m.this.b((d) obj);
            }
        };
        final l.b bVar = (l.b) ZeusTransformUtils.preCheckCast(this.mView, l.b.class, "com.byted.broadcast.lite");
        bVar.getClass();
        yVar.a(consumer, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$kr37kscyTejYrYANpnL4x3FfAXA
            public final void accept(Object obj) {
                l.b.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar) throws Exception {
        ((l.b) ZeusTransformUtils.preCheckCast(this.mView, l.b.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.l.a
    public void b(boolean z) {
        y yVar = (y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).settings(z ? 2 : 1).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite");
        Consumer consumer = new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$m$2_lzOHqYaO5C0B_BRX4jk0dqZc0
            public final void accept(Object obj) {
                m.this.a((d) obj);
            }
        };
        final l.b bVar = (l.b) ZeusTransformUtils.preCheckCast(this.mView, l.b.class, "com.byted.broadcast.lite");
        bVar.getClass();
        yVar.a(consumer, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$xrgt2ItoMFhOWjhynu6Ns3uZIYY
            public final void accept(Object obj) {
                l.b.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) throws Exception {
        ((l.b) ZeusTransformUtils.preCheckCast(this.mView, l.b.class, "com.byted.broadcast.lite")).b();
    }
}
