package com.bytedance.android.live.liveinteract.multianchor.presenter;

import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f.c;
import com.bytedance.android.live.liveinteract.multianchor.a.b;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.chatroom.g.a.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: AnchorLinkUserListPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends b.AbstractC0125b {
    public b(b.c cVar) {
        super(cVar);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.b.AbstractC0125b
    public void a(int i, boolean z) {
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).rivalsList(i, this.mDataHolder.as.a(System.currentTimeMillis(), z)).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.h.-$$Lambda$b$v8cL6wc1mm_HZWtQMf2ITTtFA2c
            public final void accept(Object obj) {
                b.this.a((com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.h.-$$Lambda$b$7BZqTmnQK0ksUJGux0jwwAV5ZZc
            public final void accept(Object obj) {
                b.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        if (this.mView == 0) {
            return;
        }
        ((b.c) ZeusTransformUtils.preCheckCast(this.mView, b.c.class, "com.byted.broadcast.lite")).a((x) ZeusTransformUtils.preCheckCast(bVar.data, x.class, "com.byted.broadcast.lite"), (c) ZeusTransformUtils.preCheckCast(bVar.extra, c.class, "com.byted.broadcast.lite"));
        if (bVar.extra == null || ((c) ZeusTransformUtils.preCheckCast(bVar.extra, c.class, "com.byted.broadcast.lite")).f5038a == null) {
            return;
        }
        this.mDataHolder.a(((c) ZeusTransformUtils.preCheckCast(bVar.extra, c.class, "com.byted.broadcast.lite")).f5038a.f5037b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        logThrowable(th);
        if (this.mView == 0) {
            return;
        }
        ((b.c) ZeusTransformUtils.preCheckCast(this.mView, b.c.class, "com.byted.broadcast.lite")).a(th);
    }
}
