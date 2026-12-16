package io.reactivex.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Action;
import io.reactivex.internal.util.ExceptionHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class ActionDisposable extends ReferenceDisposable<Action> {
    private static final long serialVersionUID = -8219729196779211169L;

    @Override // io.reactivex.disposables.ReferenceDisposable
    public /* synthetic */ void onDisposed(Action action) {
        onDisposed2((Action) ZeusTransformUtils.preCheckCast(action, Action.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionDisposable(Action action) {
        super((Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: onDisposed, reason: avoid collision after fix types in other method */
    public void onDisposed2(Action action) {
        try {
            ((Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite")).run();
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }
}
