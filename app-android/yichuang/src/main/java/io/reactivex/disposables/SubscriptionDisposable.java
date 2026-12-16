package io.reactivex.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class SubscriptionDisposable extends ReferenceDisposable<d> {
    private static final long serialVersionUID = -707001650852963139L;

    @Override // io.reactivex.disposables.ReferenceDisposable
    public /* synthetic */ void onDisposed(d dVar) {
        onDisposed2((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SubscriptionDisposable(d dVar) {
        super((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: onDisposed, reason: avoid collision after fix types in other method */
    public void onDisposed2(d dVar) {
        ((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite")).cancel();
    }
}
