package com.bytedance.android.live.textmessage;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.api.ITextMessageService;
import com.bytedance.android.live.textmessage.api.TextWidgetType;
import com.bytedance.android.live.textmessage.messagefilter.widget.HiboardWidget;
import com.bytedance.android.live.textmessage.model.z;
import com.bytedance.android.live.textmessage.widget.BCTextMessageWidget;
import com.bytedance.android.live.textmessage.widget.LandscapeServiceWidget;
import com.bytedance.android.live.textmessage.widget.MiniBCTextMessageWidget;
import com.bytedance.android.live.textmessage.widget.TextMessageWidget;
import com.bytedance.android.live.textmessage.widget.TransBCTextMessageWidget;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TextMessageService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004H\u0016J\u001e\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/textmessage/TextMessageService;", "Lcom/bytedance/android/live/textmessage/api/ITextMessageService;", "()V", "getLandscapePublicScreenService", "Ljava/lang/Class;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "getTextMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "liveMessage", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "sceneType", "Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "getTextWidget", "textWidgetType", "Lcom/bytedance/android/live/textmessage/api/TextWidgetType;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextMessageService implements ITextMessageService {
    public TextMessageService() {
        e.a((Class<IService>) ITextMessageService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageService
    public Class<? extends LiveRecyclableWidget> getTextWidget(TextWidgetType textWidgetType, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(textWidgetType, "textWidgetType");
        int i = a.a[textWidgetType.ordinal()];
        if (i == 1) {
            return TextMessageWidget.class;
        }
        if (i == 2) {
            return BCTextMessageWidget.class;
        }
        if (i == 3) {
            return TransBCTextMessageWidget.class;
        }
        if (i == 4) {
            return MiniBCTextMessageWidget.class;
        }
        if (i == 5) {
            return HiboardWidget.class;
        }
        return TextMessageWidget.class;
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageService
    public b<?> getTextMessage(i iVar, MessageSceneType messageSceneType) {
        l.d(iVar, "liveMessage");
        l.d(messageSceneType, "sceneType");
        return z.a(iVar, messageSceneType);
    }

    @Override // com.bytedance.android.live.textmessage.api.ITextMessageService
    public Class<? extends LiveRecyclableWidget> getLandscapePublicScreenService() {
        return LandscapeServiceWidget.class;
    }
}
