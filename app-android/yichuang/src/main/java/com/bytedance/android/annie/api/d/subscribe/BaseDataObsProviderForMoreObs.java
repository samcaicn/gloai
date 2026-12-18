package com.bytedance.android.annie.api.d.subscribe;

import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: IDataSubscribe.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/api/data/subscribe/BaseDataObsProviderForMoreObs;", "T", "Lcom/bytedance/android/annie/api/data/subscribe/BaseDataObsProvider;", "skipFilter", "", "(Z)V", "getSkipFilter", "()Z", "observe", "", "path", "", "observeWithKey", "Lkotlin/Pair;", "Lio/reactivex/Observable;", "Lcom/google/gson/JsonElement;", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.d.a_.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseDataObsProviderForMoreObs<T> extends BaseDataObsProvider<T> {

    /* renamed from: b, reason: collision with root package name */
    private final boolean f959b;

    public BaseDataObsProviderForMoreObs() {
        this(false, 1, null);
    }

    public /* synthetic */ BaseDataObsProviderForMoreObs(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    /* renamed from: d_, reason: from getter */
    public final boolean getF959b() {
        return this.f959b;
    }

    public BaseDataObsProviderForMoreObs(boolean z) {
        this.f959b = z;
    }
}
