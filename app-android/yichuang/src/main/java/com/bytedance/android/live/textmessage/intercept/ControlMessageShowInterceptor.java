package com.bytedance.android.live.textmessage.intercept;

import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.aa;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ControlMessageShowInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/textmessage/intercept/ControlMessageShowInterceptor;", "Lcom/bytedance/android/live/textmessage/intercept/IMessageShowInterceptor;", "()V", "onIntercepted", "", "textMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ControlMessageShowInterceptor implements IMessageShowInterceptor {
    @Override // com.bytedance.android.live.textmessage.intercept.IMessageShowInterceptor
    public boolean a(b<?> bVar) {
        l.d(bVar, "textMessage");
        Object t = bVar.t();
        if (!ZeusTransformUtils.instanceOf(t, aa.class) || ((aa) ZeusTransformUtils.preCheckCast(t, aa.class, "com.byted.broadcast.lite")).d() == null) {
            return false;
        }
        aa.a d = ((aa) ZeusTransformUtils.preCheckCast(t, aa.class, "com.byted.broadcast.lite")).d();
        l.b(d, "message.extraInfo");
        if (d.a() == null) {
            return false;
        }
        aa.a d2 = ((aa) ZeusTransformUtils.preCheckCast(t, aa.class, "com.byted.broadcast.lite")).d();
        l.b(d2, "message.extraInfo");
        String a = d2.a();
        l.b(a, "message.extraInfo.source");
        return ((aa) ZeusTransformUtils.preCheckCast(t, aa.class, "com.byted.broadcast.lite")).a() == 1 && l.a("anchor_pause", a);
    }
}
