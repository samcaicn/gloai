package com.bytedance.android.live.textmessage.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import kotlin.Metadata;

/* compiled from: ITextMessageService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003H&J\u001e\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J$\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/textmessage/api/ITextMessageService;", "Lcom/bytedance/android/live/base/IService;", "getLandscapePublicScreenService", "Ljava/lang/Class;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "getTextMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "liveMessage", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "sceneType", "Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "getTextWidget", "textWidgetType", "Lcom/bytedance/android/live/textmessage/api/TextWidgetType;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livetextmessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.api.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ITextMessageService extends IService {
    Class<? extends LiveRecyclableWidget> getLandscapePublicScreenService();

    com.bytedance.android.livesdk.chatroom.textmessage.b<?> getTextMessage(i iVar, MessageSceneType messageSceneType);

    Class<? extends LiveRecyclableWidget> getTextWidget(TextWidgetType textWidgetType, com.bytedance.ies.sdk.widgets.a aVar);
}
