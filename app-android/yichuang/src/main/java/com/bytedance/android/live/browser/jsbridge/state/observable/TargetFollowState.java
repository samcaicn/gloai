package com.bytedance.android.live.browser.jsbridge.state.observable;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseObservableState;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.b;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: TargetFollowState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/observable/TargetFollowState;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseObservableState;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IObservableState;", "()V", "stateType", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$ObservableState;", "getStateType", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$ObservableState;", "currentValue", "params", "Lcom/google/gson/JsonElement;", "observe", "Lio/reactivex/Observable;", "jsonObject", "Lcom/google/gson/JsonObject;", "onRelease", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TargetFollowState extends BaseObservableState<FollowPair> implements IStateObservingService.a {
    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState
    public void b() {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public FollowPair b(JsonElement jsonElement) {
        return null;
    }

    /* compiled from: TargetFollowState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonElement;", "it", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T, R> implements Function<T, R> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2680b;

        a(String str) {
            this.f2680b = str;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public final JsonElement a(FollowPair followPair) {
            l.d(followPair, "it");
            TargetFollowState targetFollowState = TargetFollowState.this;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("user_id", this.f2680b.toString());
            jsonObject.addProperty("follow_status", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(followPair.followStatus), Number.class, "com.byted.broadcast.lite"));
            return targetFollowState.b(jsonObject);
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    public /* synthetic */ IStateObservingService.e d() {
        return (IStateObservingService.e) ZeusTransformUtils.preCheckCast(e(), IStateObservingService.e.class, "com.byted.broadcast.lite");
    }

    public IStateObservingService.d e() {
        return IStateObservingService.d.FOLLOW_STATE;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState, com.bytedance.android.live.browser.jsbridge.IStateObservingService.a
    public Observable<JsonElement> a(JsonObject jsonObject) {
        Object f;
        if (jsonObject == null) {
            Observable<JsonElement> empty = Observable.empty();
            l.b(empty, "Observable.empty()");
            return empty;
        }
        try {
            o.a aVar = o.a;
            f = o.f(jsonObject.get("user_id").toString());
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(f, String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "";
        }
        l.b(str, "kotlin.runCatching {\n   …      }.getOrNull() ?: \"\"");
        Observable<JsonElement> map = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().c(str).map((Function) ZeusTransformUtils.preCheckCast(new a(str), Function.class, "com.byted.broadcast.lite"));
        l.b(map, "ServiceManager.getServic…     })\n                }");
        return map;
    }
}
