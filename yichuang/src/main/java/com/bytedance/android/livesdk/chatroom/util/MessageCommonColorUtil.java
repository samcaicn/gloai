package com.bytedance.android.livesdk.chatroom.util;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MessageCommonColorUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/util/MessageCommonColorUtil;", "", "()V", "getHightLevelColor", "", "type", "Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "getLowLevelColor", "getNormalColor", "getSpecialColor", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.m.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MessageCommonColorUtil {
    public static final MessageCommonColorUtil a = new MessageCommonColorUtil();

    private MessageCommonColorUtil() {
    }

    public final int a(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        return an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_low_color, "color", "ttlive_text_message_low_color"));
    }

    public final int b(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        return an.b(ZeusTransformUtils.mapRes(R.color.ttlive_chat_text_name_color, "color", "ttlive_chat_text_name_color"));
    }

    public final int c(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        return an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_height_color, "color", "ttlive_text_message_height_color"));
    }

    public final int d(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        return an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_message_special_color, "color", "ttlive_text_message_special_color"));
    }
}
