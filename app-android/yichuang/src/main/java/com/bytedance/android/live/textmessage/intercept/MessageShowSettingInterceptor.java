package com.bytedance.android.live.textmessage.intercept;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.textmessage.model.w;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: MessageShowSettingInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/textmessage/intercept/MessageShowSettingInterceptor;", "Lcom/bytedance/android/live/textmessage/intercept/IMessageShowInterceptor;", "()V", "onIntercepted", "", "textMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Companion", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MessageShowSettingInterceptor implements IMessageShowInterceptor {
    public static final a a = new a(null);

    /* compiled from: MessageShowSettingInterceptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/textmessage/intercept/MessageShowSettingInterceptor$Companion;", "", "()V", "TAG", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.d.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.textmessage.intercept.IMessageShowInterceptor
    public boolean a(b<?> bVar) {
        String str;
        String str2;
        String dyVar;
        CommonMessageData commonMessageData;
        CommonMessageData commonMessageData2;
        l.d(bVar, "textMessage");
        if (!ZeusTransformUtils.instanceOf(bVar, w.class)) {
            return false;
        }
        dy dyVar2 = (dy) ZeusTransformUtils.preCheckCast(((w) ZeusTransformUtils.preCheckCast(bVar, w.class, "com.byted.broadcast.lite")).t(), dy.class, "com.byted.broadcast.lite");
        String str3 = "";
        if (dyVar2 == null || (commonMessageData2 = dyVar2.baseMessage) == null || (str = commonMessageData2.msgProcessFilterK) == null) {
            str = "";
        }
        dy dyVar3 = (dy) ZeusTransformUtils.preCheckCast(((w) ZeusTransformUtils.preCheckCast(bVar, w.class, "com.byted.broadcast.lite")).t(), dy.class, "com.byted.broadcast.lite");
        if (dyVar3 == null || (commonMessageData = dyVar3.baseMessage) == null || (str2 = commonMessageData.msgProcessFilterV) == null) {
            str2 = "";
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        String str4 = (String) ZeusTransformUtils.preCheckCast(n.a("key_ttlive_sdk_setting", str, (Type) ZeusTransformUtils.preCheckCast(String.class, Type.class, "com.byted.broadcast.lite"), ""), String.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("msg_filter_key", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("msg_filter_value", str2);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        dy dyVar4 = (dy) ZeusTransformUtils.preCheckCast(((w) ZeusTransformUtils.preCheckCast(bVar, w.class, "com.byted.broadcast.lite")).t(), dy.class, "com.byted.broadcast.lite");
        String valueOf = String.valueOf(dyVar4 != null ? Long.valueOf(dyVar4.getMessageId()) : null);
        if (valueOf == null) {
            valueOf = "";
        }
        map.put("message_id", valueOf);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        dy dyVar5 = (dy) ZeusTransformUtils.preCheckCast(((w) ZeusTransformUtils.preCheckCast(bVar, w.class, "com.byted.broadcast.lite")).t(), dy.class, "com.byted.broadcast.lite");
        if (dyVar5 != null && (dyVar = dyVar5.toString()) != null) {
            str3 = dyVar;
        }
        map2.put("message", str3);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event", "intercept message due to ab setting.");
        j.b().b("ttlive_msg", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        StringBuilder sb = new StringBuilder();
        sb.append("intercept message due to ab setting, message_id=");
        dy dyVar6 = (dy) ZeusTransformUtils.preCheckCast(((w) ZeusTransformUtils.preCheckCast(bVar, w.class, "com.byted.broadcast.lite")).t(), dy.class, "com.byted.broadcast.lite");
        sb.append(String.valueOf(dyVar6 != null ? Long.valueOf(dyVar6.getMessageId()) : null));
        sb.append(", key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        Logger.d("MessageShowSettingInterceptor", sb.toString());
        return true;
    }
}
