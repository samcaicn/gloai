package com.bytedance.android.annie.api.d.subscribe;

import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.google.gson.JsonElement;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IDataSubscribe.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00018\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/api/data/subscribe/FrozenState;", "T", "Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "delegate", "value", "jsonElement", "Lcom/google/gson/JsonElement;", "(Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;Ljava/lang/Object;Lcom/google/gson/JsonElement;)V", "Ljava/lang/Object;", "currentValue", "()Ljava/lang/Object;", "getValueByKey", "key", "", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.d.a_.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FrozenState<T> implements IDataProvider<T> {

    /* renamed from: b, reason: collision with root package name */
    private final IDataProvider<T> f960b;

    /* renamed from: c, reason: collision with root package name */
    private final T f961c;
    private final JsonElement d;

    public FrozenState(IDataProvider<T> iDataProvider, T t, JsonElement jsonElement) {
        IDataProvider<T> iDataProvider2 = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
        l.d(iDataProvider2, "delegate");
        l.d(jsonElement, "jsonElement");
        this.f960b = iDataProvider2;
        this.f961c = t;
        this.d = jsonElement;
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(String str, JsonElement jsonElement) {
        l.d(str, "keyParam");
        l.d(jsonElement, "element");
        return IDataProvider.b.a(this, str, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(List<String> list, JsonElement jsonElement) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "paths");
        l.d(jsonElement, "element");
        return IDataProvider.b.a(this, (List<String>) list2, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public char b() {
        return IDataProvider.b.a(this);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public IDataProvider<T> c() {
        return IDataProvider.b.b(this);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public String c_() {
        return this.f960b.c_();
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public T d() {
        return this.f961c;
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement b(String str) {
        l.d(str, "key");
        if (!this.d.isJsonObject()) {
            return this.d;
        }
        return a(str, this.d);
    }
}
