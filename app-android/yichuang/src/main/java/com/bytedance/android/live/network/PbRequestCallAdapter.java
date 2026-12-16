package com.bytedance.android.live.network;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.client.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: PbRequestCallAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0002:\u0001\u000eB\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J#\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0001\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0016¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/network/PbRequestCallAdapter;", "T", "Lcom/bytedance/retrofit2/CallAdapter;", "originAdapter", "switchType", "Lcom/bytedance/android/live/network/annotation/PbRequest$SwitchType;", "(Lcom/bytedance/retrofit2/CallAdapter;Lcom/bytedance/android/live/network/annotation/PbRequest$SwitchType;)V", "adapt", "R", "call", "Lcom/bytedance/retrofit2/Call;", "(Lcom/bytedance/retrofit2/Call;)Ljava/lang/Object;", "responseType", "Ljava/lang/reflect/Type;", "Companion", "livenetwork_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.network.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PbRequestCallAdapter<T> implements CallAdapter<T> {
    public static final a a = new a(null);
    private static final Map<String, PbRequest.SwitchType> d = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite");
    private static final g e = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
    private final CallAdapter<T> b;
    private final PbRequest.SwitchType c;

    @JvmStatic
    public static final boolean a(Request request) {
        return a.a(request);
    }

    public PbRequestCallAdapter(CallAdapter<T> callAdapter, PbRequest.SwitchType switchType) {
        CallAdapter<T> callAdapter2 = (CallAdapter) ZeusTransformUtils.wrapperContextForParams(callAdapter, CallAdapter.class, "com.byted.broadcast.lite");
        l.d(callAdapter2, "originAdapter");
        l.d(switchType, "switchType");
        this.b = callAdapter2;
        this.c = switchType;
    }

    public Type responseType() {
        Type responseType = this.b.responseType();
        l.b(responseType, "originAdapter.responseType()");
        return responseType;
    }

    public <R> T adapt(Call<R> call) {
        Call call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite");
        l.d(call2, "call");
        Request request = call2.request();
        Map<String, PbRequest.SwitchType> map = d;
        a aVar = a;
        l.b(request, "request");
        map.put(aVar.b(request), this.c);
        return (T) this.b.adapt(call2);
    }

    /* compiled from: PbRequestCallAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R(\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\tR!\u0010\n\u001a\u00020\u000b8BX\u0083\u0084\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/network/PbRequestCallAdapter$Companion;", "", "()V", "collectedMap", "", "", "Lcom/bytedance/android/live/network/annotation/PbRequest$SwitchType;", "collectedMap$annotations", "getCollectedMap", "()Ljava/util/Map;", "switches", "Lorg/json/JSONObject;", "switches$annotations", "getSwitches", "()Lorg/json/JSONObject;", "switches$delegate", "Lkotlin/Lazy;", "createKey", "request", "Lcom/bytedance/retrofit2/client/Request;", "isPbRequestEnabled", "", "livenetwork_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.network.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private final JSONObject b() {
            g gVar = PbRequestCallAdapter.e;
            a aVar = PbRequestCallAdapter.a;
            return (JSONObject) ZeusTransformUtils.preCheckCast(gVar.a(), JSONObject.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Map<String, PbRequest.SwitchType> a() {
            return PbRequestCallAdapter.d;
        }

        @JvmStatic
        public final boolean a(Request request) {
            l.d(request, "request");
            PbRequest.SwitchType switchType = (PbRequest.SwitchType) ZeusTransformUtils.preCheckCast(((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a().get(((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b(request)), PbRequest.SwitchType.class, "com.byted.broadcast.lite");
            if (switchType != null) {
                return ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b().optBoolean(switchType.key, false);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final String b(Request request) {
            return request.getUrl() + ", " + request.getMethod();
        }
    }

    /* compiled from: PbRequestCallAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "T", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.network.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<JSONObject> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JSONObject invoke() {
            Object f;
            try {
                o.a aVar = o.a;
                SettingKey<String> settingKey = NetworkSettingKeys.PB_REQUEST_SWITCHES;
                l.b(settingKey, "NetworkSettingKeys.PB_REQUEST_SWITCHES");
                f = o.f(new JSONObject((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite")));
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            JSONObject jSONObject = new JSONObject();
            if (o.b(f)) {
                f = jSONObject;
            }
            return (JSONObject) ZeusTransformUtils.preCheckCast(f, JSONObject.class, "com.byted.broadcast.lite");
        }
    }
}
