package com.bytedance.android.livesdk.chatroom.h_.ablity;

import com.bytedance.android.live.base.api.callback_.CommonCallbackWrapper;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.live.model.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.livestate.LiveStateRequest;
import com.bytedance.android.livesdkapi.model.UserLiveStatusModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SaasCheckLiveRoomMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u001f\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/SaasCheckLiveRoomMethod;", "", "()V", "convertToRoomModel", "Lcom/bytedance/android/livesdk/live/model/ToBeCheckedRoomModel;", "jsonArray", "Lorg/json/JSONArray;", "invoke", "", "args", "", "([Ljava/lang/Object;)Z", "parseJSONObject", "", "roomModel", "jsonObject", "Lorg/json/JSONObject;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SaasCheckLiveRoomMethod {
    public static final a a = new a(null);
    private static final String b = b;
    private static final String b = b;
    private static final String c = c;
    private static final String c = c;
    private static final String d = d;
    private static final String d = d;
    private static final String e = e;
    private static final String e = e;
    private static final String f = "room_id";
    private static final String g = g;
    private static final String g = g;

    /* compiled from: SaasCheckLiveRoomMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "map", "", "", "", "Lcom/bytedance/android/livesdkapi/model/UserLiveStatusModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<Map<Long, ? extends Map<String, ? extends UserLiveStatusModel>>, ab> {
        final /* synthetic */ f a;
        final /* synthetic */ CommonCallbackWrapper b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, CommonCallbackWrapper commonCallbackWrapper) {
            super(1);
            CommonCallbackWrapper commonCallbackWrapper2 = (CommonCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(commonCallbackWrapper, CommonCallbackWrapper.class, "com.byted.broadcast.lite");
            this.a = fVar;
            this.b = commonCallbackWrapper2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Map<Long, ? extends Map<String, ? extends UserLiveStatusModel>> map) {
            UserLiveStatusModel userLiveStatusModel;
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(map2, "map");
            JSONArray jSONArray = new JSONArray();
            List<String> list = this.a.a;
            l.b(list, "bean.openUserIds");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
            List<Long> list2 = this.a.b;
            l.b(list2, "bean.distributionScenes");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(s.b(iterable, (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                n nVar = (n) ZeusTransformUtils.preCheckCast(it.next(), n.class, "com.byted.broadcast.lite");
                String str = (String) ZeusTransformUtils.preCheckCast(nVar.a(), String.class, "com.byted.broadcast.lite");
                Long l = (Long) ZeusTransformUtils.preCheckCast(nVar.b(), Long.class, "com.byted.broadcast.lite");
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(map2.get(l), Map.class, "com.byted.broadcast.lite");
                if (map3 != null && (userLiveStatusModel = (UserLiveStatusModel) ZeusTransformUtils.preCheckCast(map3.get(str), UserLiveStatusModel.class, "com.byted.broadcast.lite")) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(SaasCheckLiveRoomMethod.a.a(), str);
                    String b = SaasCheckLiveRoomMethod.a.b();
                    l.b(l, "scene");
                    jSONObject.put(b, l.longValue());
                    jSONObject.put(SaasCheckLiveRoomMethod.a.c(), userLiveStatusModel.roomId);
                    jSONObject.put(SaasCheckLiveRoomMethod.a.d(), g.a(Integer.valueOf(userLiveStatusModel.liveStatus)));
                    jSONArray.put(jSONObject);
                }
            }
            this.b.onSuccess(jSONArray);
        }
    }

    /* compiled from: SaasCheckLiveRoomMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<Throwable, ab> {
        final /* synthetic */ CommonCallbackWrapper a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CommonCallbackWrapper commonCallbackWrapper) {
            super(1);
            this.a = (CommonCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(commonCallbackWrapper, CommonCallbackWrapper.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Throwable th) {
            l.d(th, "it");
            if (ZeusTransformUtils.instanceOf(th, TimeoutException.class)) {
                com.bytedance.android.live.core.b_.a.b("SaasCheckLiveRoomMethod", "timeout");
                this.a.onFail("timeout");
            } else {
                com.bytedance.android.live.core.b_.a.e("SaasCheckLiveRoomMethod", th.getMessage());
                this.a.onFail(th.getMessage());
            }
        }
    }

    /* compiled from: SaasCheckLiveRoomMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/SaasCheckLiveRoomMethod$Companion;", "", "()V", "DISTRIBUTION_SCENE", "", "getDISTRIBUTION_SCENE", "()Ljava/lang/String;", "IS_LIVING", "getIS_LIVING", "LIVE_ROOM_ID", "getLIVE_ROOM_ID", "OPEN_LIVE_ROOM_STATUS", "getOPEN_LIVE_ROOM_STATUS", "OPEN_USER_ID", "getOPEN_USER_ID", "RELATIVE_LOG_ID", "getRELATIVE_LOG_ID", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a() {
            return SaasCheckLiveRoomMethod.b;
        }

        public final String b() {
            return SaasCheckLiveRoomMethod.c;
        }

        public final String c() {
            return SaasCheckLiveRoomMethod.f;
        }

        public final String d() {
            return SaasCheckLiveRoomMethod.g;
        }
    }

    public final boolean a(Object... objArr) {
        l.d(objArr, "args");
        if (!ZeusTransformUtils.instanceOf(objArr[1], CommonCallbackWrapper.class)) {
            return false;
        }
        try {
            Object obj = objArr[1];
            if (obj == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.live.base.api.callback_.CommonCallbackWrapper<org.json.JSONArray, kotlin.String>");
            }
            CommonCallbackWrapper commonCallbackWrapper = (CommonCallbackWrapper) ZeusTransformUtils.preCheckCast(obj, CommonCallbackWrapper.class, "com.byted.broadcast.lite");
            try {
                if (ZeusTransformUtils.instanceOf(objArr[0], JSONArray.class)) {
                    Object obj2 = objArr[0];
                    if (obj2 == null) {
                        throw new u("null cannot be cast to non-null type org.json.JSONArray");
                    }
                    f a2 = a((JSONArray) ZeusTransformUtils.preCheckCast(obj2, JSONArray.class, "com.byted.broadcast.lite"));
                    if (a2.a.size() == 0 || a2.a.size() != a2.b.size()) {
                        commonCallbackWrapper.onFail("open_user_id为空 或 open_user_id与distribution_scene个数不对应");
                        return false;
                    }
                    if (a2.c.size() != a2.a.size()) {
                        a2.c.clear();
                    }
                    if (a2.d.size() != a2.a.size()) {
                        a2.d.clear();
                    }
                    long j = 2000;
                    if (objArr.length >= 3 && ZeusTransformUtils.instanceOf(objArr[2], Long.class)) {
                        Object obj3 = objArr[2];
                        if (obj3 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Long");
                        }
                        if (((Long) ZeusTransformUtils.preCheckCast(obj3, Long.class, "com.byted.broadcast.lite")).longValue() > 0) {
                            Object obj4 = objArr[2];
                            if (obj4 == null) {
                                throw new u("null cannot be cast to non-null type kotlin.Long");
                            }
                            j = ((Long) ZeusTransformUtils.preCheckCast(obj4, Long.class, "com.byted.broadcast.lite")).longValue();
                        }
                    }
                    LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
                    List<String> list = a2.a;
                    l.b(list, "bean.openUserIds");
                    LiveStateRequest.Builder eagerUserIds = builder.eagerUserIds(list);
                    List<Long> list2 = a2.b;
                    l.b(list2, "bean.distributionScenes");
                    LiveStateRequest.Builder eagerSceneIds = eagerUserIds.eagerSceneIds(list2);
                    List<String> list3 = a2.c;
                    l.b(list3, "bean.relativeLogIds");
                    LiveStateRequest.Builder requestIds = eagerSceneIds.requestIds(list3);
                    List<Integer> list4 = a2.d;
                    l.b(list4, "bean.isLivings");
                    ((ILiveStateService) ZeusTransformUtils.preCheckCast(e.a(ILiveStateService.class), ILiveStateService.class, "com.byted.broadcast.lite")).checkRoomStatus(requestIds.isLiving(list4).requestNetWorkTimeOut(j).callback((Function1) ZeusTransformUtils.preCheckCast(new b(a2, commonCallbackWrapper), Function1.class, "com.byted.broadcast.lite")).errorCallback((Function1) ZeusTransformUtils.preCheckCast(new c(commonCallbackWrapper), Function1.class, "com.byted.broadcast.lite")).build());
                    return true;
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("参数解析异常，第一个参数需要是JSONArray"), Throwable.class, "com.byted.broadcast.lite"));
            } catch (Exception e2) {
                com.bytedance.android.live.core.b_.a.e("SaasCheckLiveRoomMethod", "解析房间参数异常 exception=" + e2);
                commonCallbackWrapper.onFail("解析房间参数异常 exception=" + e2);
                return false;
            }
        } catch (Exception e3) {
            com.bytedance.android.live.core.b_.a.e("SaasCheckLiveRoomMethod", "解析Callback参数异常 exception=" + e3);
            return false;
        }
    }

    private final f a(JSONArray jSONArray) {
        f fVar = new f();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (obj == null) {
                throw new u("null cannot be cast to non-null type org.json.JSONObject");
            }
            a(fVar, (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }
        return fVar;
    }

    private final void a(f fVar, JSONObject jSONObject) {
        String str = b;
        if (jSONObject.has(str)) {
            String str2 = c;
            if (jSONObject.has(str2)) {
                fVar.a.add(jSONObject.optString(str));
                fVar.b.add(Long.valueOf(jSONObject.optLong(str2)));
                String optString = jSONObject.optString(d);
                l.b(optString, "logId");
                if (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite"))) {
                    fVar.c.add(optString);
                }
                int optInt = jSONObject.optInt(e, -1);
                if (optInt != -1) {
                    fVar.d.add(Integer.valueOf(optInt));
                }
            }
        }
    }
}
