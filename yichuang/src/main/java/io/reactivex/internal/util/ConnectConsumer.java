package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ConnectConsumer implements Consumer<Disposable> {
    public Disposable disposable;

    @Override // io.reactivex.functions.Consumer
    public /* synthetic */ void accept(Disposable disposable) throws Exception {
        accept2((Disposable) ZeusTransformUtils.preCheckCast(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: accept, reason: avoid collision after fix types in other method */
    public void accept2(Disposable disposable) throws Exception {
        this.disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }
}
