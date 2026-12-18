package com.bytedance.android.live.textmessage.api;

import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.eg;
import kotlin.Metadata;

/* compiled from: ITextMessageView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H&J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H&J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0007H&J\b\u0010\u0017\u001a\u00020\u0007H&J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0019H&¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/textmessage/api/ITextMessageView;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/IWidget;", "getTextMsgWidgetWidthInPx", "", "isShow", "", "onAudioMessagePlayEnd", "", "urlOrPath", "", "onAudioMessagePlayStart", "onMessageChanged", "position", "notify", "onMessageInserted", "onMessageRemoved", "scrollToLatest", "onOfficialChannelTopMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onOldMessageRemoved", "count", "onRoomMessageShowEnd", "onRoomMessageShowStart", "onScreenMessage", "Lcom/bytedance/android/livesdk/message/model/ScreenMessage;", "livetextmessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.api.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ITextMessageView extends j {
    void a(int i);

    void a(int i, boolean z);

    void a(eg egVar);

    void a(com.ss.ugc.live.b.a.a_.b bVar);

    void a(String str);

    int b();

    void b(int i, boolean z);

    void b(String str);

    void c();

    void c(int i, boolean z);

    void d();

    boolean e();
}
