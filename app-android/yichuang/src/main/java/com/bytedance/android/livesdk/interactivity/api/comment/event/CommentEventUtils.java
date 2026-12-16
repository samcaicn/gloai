package com.bytedance.android.livesdk.interactivity.api.comment.event;

import com.bytedance.android.live.browser.jsbridge.event.u;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommentEventUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/api/comment/event/CommentEventUtils;", "", "()V", "getQuickCommentType", "Lcom/bytedance/android/livesdk/interactivity/api/comment/event/QuickCommentTypeEnum;", "event", "Lcom/bytedance/android/live/browser/jsbridge/event/SendTextEvent;", "isFromVoicePanel", "", "isHotMsgQuickComment", "isQuickComment", "isSendQuickComment", "interactivity-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.api.comment.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentEventUtils {
    public static final CommentEventUtils a = new CommentEventUtils();

    private CommentEventUtils() {
    }

    public final boolean a(u uVar) {
        l.d(uVar, "event");
        Object obj = uVar.c().get("from_voice_panel");
        if (!ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            obj = null;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
