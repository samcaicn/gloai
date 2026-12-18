package com.bytedance.android.livesdk.d.mvvm;

import com.bytedance.android.livesdk.d.mvvm.ISubscriberHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DataBindings.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/arch/mvvm/SubscriberHelper;", "Lcom/bytedance/android/livesdk/arch/mvvm/ISubscriberHelper;", "()V", "lifetimeTasks", "Lio/reactivex/disposables/CompositeDisposable;", "stateTasks", "addLifetimeTasks", "", "d", "Lio/reactivex/disposables/Disposable;", "addStateTasks", "clearLifetimeTasks", "clearStateTasks", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.d.a_.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SubscriberHelper implements ISubscriberHelper {
    private final CompositeDisposable a = new CompositeDisposable();
    private final CompositeDisposable b = new CompositeDisposable();

    public void b(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "$this$bindLifetime");
        ISubscriberHelper.a.a(this, disposable2);
    }

    @Override // com.bytedance.android.livesdk.d.mvvm.ISubscriberHelper
    public void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "d");
        this.a.add(disposable2);
    }

    public void a() {
        this.a.clear();
    }

    public void b() {
        this.b.clear();
    }
}
