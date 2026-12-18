package com.bytedance.android.livesdk.d.mvvm;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DataBindings.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\f\u0010\t\u001a\u00020\u0003*\u00020\u0005H\u0016J\f\u0010\n\u001a\u00020\u0003*\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/arch/mvvm/ISubscriberHelper;", "", "addLifetimeTasks", "", "d", "Lio/reactivex/disposables/Disposable;", "addStateTasks", "clearLifetimeTasks", "clearStateTasks", "bindLifetime", "bindState", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.d.a_.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ISubscriberHelper {
    void a(Disposable disposable);

    /* compiled from: DataBindings.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.d.a_.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static void a(ISubscriberHelper iSubscriberHelper, Disposable disposable) {
            ISubscriberHelper iSubscriberHelper2 = (ISubscriberHelper) ZeusTransformUtils.wrapperContextForParams(iSubscriberHelper, ISubscriberHelper.class, "com.byted.broadcast.lite");
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            l.d(disposable2, "$this$bindLifetime");
            iSubscriberHelper2.a(disposable2);
        }
    }
}
