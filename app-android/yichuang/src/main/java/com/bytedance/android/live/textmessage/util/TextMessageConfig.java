package com.bytedance.android.live.textmessage.util;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TextMessageConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/textmessage/util/TextMessageConfig;", "", "()V", "getGiftContentColorId", "", "getLowLevelContentColorId", "getMemberOperateContentColorId", "getNormalColorId", "getNormalContentColorId", "type", "Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "getNormalNameColorId", "getNormalSocialColorId", "getSpecialContentColorId", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.k.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextMessageConfig {
    public static final TextMessageConfig a = new TextMessageConfig();

    private TextMessageConfig() {
    }

    public final int a() {
        return ZeusTransformUtils.mapRes(R.color.ttlive_hs_s38, "color", "ttlive_hs_s38");
    }

    public final int a(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        if (MessageSceneType.ANCHOR_COMMENT_SECTION == messageSceneType) {
            return ZeusTransformUtils.mapRes(R.color.ttlive_anchor_normal_name_color, "color", "ttlive_anchor_normal_name_color");
        }
        if (MessageSceneType.AUDIENCE_COMMENT_SECTION == messageSceneType) {
            return ZeusTransformUtils.mapRes(R.color.ttlive_chat_text_name_color, "color", "ttlive_chat_text_name_color");
        }
        return ZeusTransformUtils.mapRes(R.color.ttlive_chat_text_name_color, "color", "ttlive_chat_text_name_color");
    }

    public final int b(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        if (MessageSceneType.ANCHOR_COMMENT_SECTION == messageSceneType) {
            return ZeusTransformUtils.mapRes(R.color.ttlive_anchor_normal_content_color, "color", "ttlive_anchor_normal_content_color");
        }
        if (MessageSceneType.AUDIENCE_COMMENT_SECTION == messageSceneType) {
            return ZeusTransformUtils.mapRes(R.color.ttlive_hs_s39, "color", "ttlive_hs_s39");
        }
        return ZeusTransformUtils.mapRes(R.color.ttlive_hs_s39, "color", "ttlive_hs_s39");
    }

    public final int b() {
        return ZeusTransformUtils.mapRes(R.color.ttlive_member_operate_color, "color", "ttlive_member_operate_color");
    }

    public final int c() {
        return ZeusTransformUtils.mapRes(R.color.ttlive_hs_s40, "color", "ttlive_hs_s40");
    }

    public final int d() {
        return ZeusTransformUtils.mapRes(R.color.ttlive_hs_s41, "color", "ttlive_hs_s41");
    }
}
