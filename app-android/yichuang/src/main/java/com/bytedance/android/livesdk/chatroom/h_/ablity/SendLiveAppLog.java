package com.bytedance.android.livesdk.chatroom.h_.ablity;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: SendLiveAppLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/SendLiveAppLog;", "", "()V", "invoke", "", "args", "", "([Ljava/lang/Object;)Z", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SendLiveAppLog {
    public static final a a = new a(null);

    public final boolean a(Object... objArr) {
        l.d(objArr, "args");
        if (ZeusTransformUtils.instanceOf(objArr[0], String.class) && ZeusTransformUtils.instanceOf(objArr[1], Map.class)) {
            try {
                Object obj = objArr[1];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                }
                h a2 = h.a();
                Object obj2 = objArr[0];
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type kotlin.String");
                }
                String str = (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite");
                Object obj3 = objArr[1];
                if (obj3 == null) {
                    throw new u("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                }
                a2.a(str, (Map) ZeusTransformUtils.preCheckCast(obj3, Map.class, "com.byted.broadcast.lite"), new Object[0]);
                return true;
            } catch (Exception unused) {
                com.bytedance.android.live.core.b_.a.e("SendLiveAppLog", "解析埋点参数失败");
            }
        }
        return false;
    }

    /* compiled from: SendLiveAppLog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/SendLiveAppLog$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
