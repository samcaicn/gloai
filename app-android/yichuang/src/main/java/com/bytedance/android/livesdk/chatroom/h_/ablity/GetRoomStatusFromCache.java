package com.bytedance.android.livesdk.chatroom.h_.ablity;

import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.model.UserLiveStatusModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: GetRoomStatusFromCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/GetRoomStatusFromCache;", "", "()V", "invoke", "Lorg/json/JSONObject;", "args", "", "([Ljava/lang/Object;)Lorg/json/JSONObject;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GetRoomStatusFromCache {
    public static final a a = new a(null);

    public final JSONObject a(Object... objArr) {
        l.d(objArr, "args");
        if (!ZeusTransformUtils.instanceOf(objArr[0], Long.class) || !ZeusTransformUtils.instanceOf(objArr[1], String.class)) {
            return null;
        }
        ILiveStateService iLiveStateService = (ILiveStateService) ZeusTransformUtils.preCheckCast(e.a(ILiveStateService.class), ILiveStateService.class, "com.byted.broadcast.lite");
        Object obj = objArr[0];
        if (obj == null) {
            throw new u("null cannot be cast to non-null type kotlin.Long");
        }
        long longValue = ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")).longValue();
        Object obj2 = objArr[1];
        if (obj2 == null) {
            throw new u("null cannot be cast to non-null type kotlin.String");
        }
        UserLiveStatusModel userLiveStatusFromCache = iLiveStateService.getUserLiveStatusFromCache(longValue, (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
        if (userLiveStatusFromCache == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SaasCheckLiveRoomMethod.a.a(), userLiveStatusFromCache.openUserId);
        String b = SaasCheckLiveRoomMethod.a.b();
        Object obj3 = objArr[0];
        if (obj3 == null) {
            throw new u("null cannot be cast to non-null type kotlin.Long");
        }
        jSONObject.put(b, ((Long) ZeusTransformUtils.preCheckCast(obj3, Long.class, "com.byted.broadcast.lite")).longValue());
        jSONObject.put(SaasCheckLiveRoomMethod.a.c(), userLiveStatusFromCache.roomId);
        jSONObject.put(SaasCheckLiveRoomMethod.a.d(), g.a(Integer.valueOf(userLiveStatusFromCache.liveStatus)));
        return jSONObject;
    }

    /* compiled from: GetRoomStatusFromCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/GetRoomStatusFromCache$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
