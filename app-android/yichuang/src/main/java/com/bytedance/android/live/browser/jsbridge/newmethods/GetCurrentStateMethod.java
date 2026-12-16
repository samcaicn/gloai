package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;

/* compiled from: GetCurrentStateMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0096\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/GetCurrentStateMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/GetCurrentStateMethod$Param;", "", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "stateObservingService", "Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "getStateObservingService", "()Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "setStateObservingService", "(Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;)V", "invoke", "param", "callContext", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "Param", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ad, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GetCurrentStateMethod extends com.bytedance.ies.web.jsbridge2.f<a, String> {

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public Gson f2877a;

    /* renamed from: b, reason: collision with root package name */
    @Inject
    public StateObservingService f2878b;

    public GetCurrentStateMethod() {
        BrowserServiceImpl.INSTANCE.a().d().a(this);
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public String a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(aVar, "param");
        kotlin.jvm.internal.l.d(gVar, "callContext");
        JsonObject jsonObject = new JsonObject();
        List<String> a2 = aVar.a();
        if (a2 == null) {
            kotlin.jvm.internal.l.a();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            List b2 = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"), new String[]{":"}, false, 0, 6, (Object) null);
            int i = 0;
            String str = ((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true ? (String) ZeusTransformUtils.preCheckCast(b2.get(0), String.class, "com.byted.broadcast.lite") : "";
            JsonArray jsonArray = new JsonArray();
            if (b2.size() > 1) {
                for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(b2, Iterable.class, "com.byted.broadcast.lite")) {
                    int i2 = i + 1;
                    if (i < 0) {
                        kotlin.collections.s.b();
                    }
                    String str2 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
                    if (i != 0) {
                        jsonArray.add(str2);
                    }
                    i = i2;
                }
            }
            StateObservingService stateObservingService = this.f2878b;
            if (stateObservingService == null) {
                kotlin.jvm.internal.l.c("stateObservingService");
            }
            IStateObservingService.b bVar = (IStateObservingService.b) ZeusTransformUtils.preCheckCast(stateObservingService.a().get(str), IStateObservingService.b.class, "com.byted.broadcast.lite");
            jsonObject.add(str, bVar != null ? bVar.a((JsonElement) ZeusTransformUtils.preCheckCast(jsonArray, JsonElement.class, "com.byted.broadcast.lite")) : null);
        }
        return com.bytedance.android.live.browser.aa.a((JsonElement) ZeusTransformUtils.preCheckCast(jsonObject, JsonElement.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GetCurrentStateMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/GetCurrentStateMethod$Param;", "", "()V", "keys", "", "", "getKeys", "()Ljava/util/List;", "setKeys", "(Ljava/util/List;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ad$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("keys")
        private List<String> f2879a;

        public final List<String> a() {
            return this.f2879a;
        }
    }
}
