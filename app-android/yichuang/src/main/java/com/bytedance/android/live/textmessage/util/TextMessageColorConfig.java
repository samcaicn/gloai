package com.bytedance.android.live.textmessage.util;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TextMessageColorConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/textmessage/util/TextMessageColorConfig;", "", "()V", "getGiftContentColorId", "", "getLowLevelContentColorId", "getMemberOperateContentColorId", "getNormalColorId", "getNormalContentColorId", "type", "Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "getNormalNameColorId", "getNormalSocialColorId", "getSpecialContentColorId", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.k.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextMessageColorConfig {
    public static final TextMessageColorConfig a = new TextMessageColorConfig();

    private TextMessageColorConfig() {
    }

    public final int a(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        return ZeusTransformUtils.mapRes(R.color.ttlive_hs_s38, "color", "ttlive_hs_s38");
    }

    public final int b(MessageSceneType messageSceneType) {
        l.d(messageSceneType, "type");
        return ZeusTransformUtils.mapRes(R.color.ttlive_hs_s39, "color", "ttlive_hs_s39");
    }
}
