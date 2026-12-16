package com.bytedance.android.live.browser.jsbridge;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: StateObservering.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eR\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService;", "", "states", "", "", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IState;", "getStates", "()Ljava/util/Map;", "IObservableState", "IState", "IStateObserver", "NewIStateObserver", "ObservableState", "StateType", "StaticState", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IStateObservingService {

    /* compiled from: StateObservering.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H'¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IObservableState;", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IState;", "observe", "Lio/reactivex/Observable;", "Lcom/google/gson/JsonElement;", "jsonObject", "Lcom/google/gson/JsonObject;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends b {
        Observable<JsonElement> a(JsonObject jsonObject);
    }

    /* compiled from: StateObservering.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IState;", "", "key", "", "getKey", "()Ljava/lang/String;", "value", "Lcom/google/gson/JsonElement;", "jsonElement", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        JsonElement a(JsonElement jsonElement);

        String a();
    }

    /* compiled from: StateObservering.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\rj\u0002`\u000eH&J\b\u0010\u000f\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;", "", "currentStates", "Lcom/google/gson/JsonObject;", "getCurrentStates", "()Lcom/google/gson/JsonObject;", "observeWith", "", "url", "", "jsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "stateSubscriber", "Lkotlin/Function1;", "Lcom/bytedance/android/live/browser/jsbridge/StateSubscriber;", "release", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        JsonObject a();

        void a(String str, IJsBridgeManager iJsBridgeManager, Function1<? super String, ab> function1);

        void b();
    }

    /* compiled from: StateObservering.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StateType;", "", "keyString", "", "getKeyString", "()Ljava/lang/String;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface e {
        /* renamed from: a */
        String getI();
    }

    /* compiled from: StateObservering.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$ObservableState;", "", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StateType;", "keyString", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKeyString", "()Ljava/lang/String;", "CURRENT_ROOM", "CURRENT_USER", "FOLLOW_STATE", "WGAMEX_INVITE_STATE", "TARGET_USER", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum d implements e {
        CURRENT_ROOM("current_room"),
        CURRENT_USER("current_user"),
        FOLLOW_STATE("follow_state"),
        WGAMEX_INVITE_STATE("wgamex_invite_state"),
        TARGET_USER("target_user");

        private final String g;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }

        d(String str) {
            this.g = str;
        }

        @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.e
        /* renamed from: a, reason: from getter */
        public String getI() {
            return this.g;
        }
    }

    /* compiled from: StateObservering.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StateType;", "keyString", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKeyString", "()Ljava/lang/String;", "LINKMIC", "NETWORK", "LOG", "ADLOG", "GAME", "DOU_PLUS", "SETTING", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum f implements e {
        LINKMIC("linkmic"),
        NETWORK("network"),
        LOG("log"),
        ADLOG("adlog"),
        GAME("game"),
        DOU_PLUS("dou_plus"),
        SETTING("setting");

        private final String i;

        public static f valueOf(String str) {
            return (f) ZeusTransformUtils.preCheckCast(Enum.valueOf(f.class, str), f.class, "com.byted.broadcast.lite");
        }

        f(String str) {
            this.i = str;
        }

        @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.e
        /* renamed from: a, reason: from getter */
        public String getI() {
            return this.i;
        }
    }
}
