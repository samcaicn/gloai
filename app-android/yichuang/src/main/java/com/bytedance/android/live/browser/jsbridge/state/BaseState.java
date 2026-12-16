package com.bytedance.android.live.browser.jsbridge.state;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: BaseState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0019\u0010\u0012\u001a\u0004\u0018\u00018\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/BaseState;", "T", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IState;", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "key", "", "getKey", "()Ljava/lang/String;", "stateType", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StateType;", "getStateType", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StateType;", "currentValue", "params", "Lcom/google/gson/JsonElement;", "(Lcom/google/gson/JsonElement;)Ljava/lang/Object;", "value", "jsonElement", "NullableData", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseObservableState;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseStaticState;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseState<T> implements IStateObservingService.b {

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public Gson f2681a;

    public abstract T b(JsonElement jsonElement);

    public abstract IStateObservingService.e d();

    private BaseState() {
        BrowserServiceImpl.INSTANCE.a().d().a((BaseState<Object>) ZeusTransformUtils.preCheckCast(this, BaseState.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ BaseState(g gVar) {
        this();
    }

    public final Gson c() {
        Gson gson = this.f2681a;
        if (gson == null) {
            l.c("gson");
        }
        return gson;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.b
    public final String a() {
        return d().getI();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.b
    public final JsonElement a(JsonElement jsonElement) {
        l.d(jsonElement, "jsonElement");
        Gson gson = this.f2681a;
        if (gson == null) {
            l.c("gson");
        }
        JsonElement jsonTree = gson.toJsonTree(b(jsonElement));
        l.b(jsonTree, "gson.toJsonTree(currentValue(jsonElement))");
        return jsonTree;
    }

    /* compiled from: BaseState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0084\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u0006J \u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/BaseState$NullableData;", "T", "", "data", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/bytedance/android/live/browser/jsbridge/state/BaseState$NullableData;", "equals", "", "other", "hashCode", "", "toString", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.b$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    protected static final /* data */ class NullableData<T> {

        /* renamed from: a, reason: collision with root package name and from toString */
        private final T data;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, NullableData.class)) {
                return l.a(this.data, ((NullableData) ZeusTransformUtils.preCheckCast(other, NullableData.class, "com.byted.broadcast.lite")).data);
            }
            return false;
        }

        public int hashCode() {
            T t = this.data;
            if (t != null) {
                return t.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "NullableData(data=" + this.data + ")";
        }

        public NullableData(T t) {
            this.data = t;
        }

        public final T a() {
            return this.data;
        }
    }
}
