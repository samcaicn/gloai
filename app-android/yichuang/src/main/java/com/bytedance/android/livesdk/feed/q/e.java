package com.bytedance.android.livesdk.feed.q;

import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FragmentFeedViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends a {
    private boolean n;
    private boolean o;

    public e(IFeedRepository iFeedRepository, com.bytedance.android.livesdk.feed.g gVar, com.bytedance.android.livesdk.feed.g_.a aVar) {
        super((IFeedRepository) ZeusTransformUtils.wrapperContextForParams(iFeedRepository, IFeedRepository.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.livesdk.feed.g_.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.g_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.g_.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.feed.q.a
    public void l() {
        if (this.n) {
            y();
        }
    }

    private void y() {
        if (this.o) {
            return;
        }
        super.l();
        this.o = true;
    }

    public void a(boolean z) {
        this.o = z;
    }

    public void b(boolean z) {
        this.n = z;
        if (!z) {
            z();
        }
        l();
    }

    private void z() {
        if (!this.o || this.a == null) {
            return;
        }
        this.a.g();
    }
}
