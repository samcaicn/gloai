package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: IToolbarBubbleManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016J5\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH&J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0002H&J\b\u0010\u0014\u001a\u00020\nH&J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0002H&¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager;", "CMD", "", "addBubble", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", IHostShare.ShareType.COMMAND, "bubble", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubble;", "onClickButtonArea", "Lkotlin/Function0;", "", "(Ljava/lang/Object;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubble;Lkotlin/jvm/functions/Function0;)Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", "addStrategy", "strategy", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleStrategy;", "dismissBubble", "", "info", "lock", "holder", "tryStartNextBubble", "unlock", "IBubbleInfo", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IToolbarBubbleManager<CMD> {

    /* compiled from: IToolbarBubbleManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
    }

    a a(CMD cmd, IToolbarBubble<CMD> iToolbarBubble, Function0<kotlin.ab> function0);

    void a();
}
