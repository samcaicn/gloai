package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IToolbarBubbleManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0014\u0010\t\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016J\u0014\u0010\f\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleStrategy;", "", "canShowNextBubble", "", "info", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager$IBubbleInfo;", "onBubbleDismiss", "", "onBubbleShow", "onLoad", "manager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleManager;", "onUnload", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IToolbarBubbleStrategy {

    /* compiled from: IToolbarBubbleManager.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static void a(IToolbarBubbleStrategy iToolbarBubbleStrategy, IToolbarBubbleManager.a aVar) {
            kotlin.jvm.internal.l.d((IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"), "info");
        }

        public static void b(IToolbarBubbleStrategy iToolbarBubbleStrategy, IToolbarBubbleManager.a aVar) {
            kotlin.jvm.internal.l.d((IToolbarBubbleManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IToolbarBubbleManager.a.class, "com.byted.broadcast.lite"), "info");
        }
    }

    void a(IToolbarBubbleManager<?> iToolbarBubbleManager);

    boolean a(IToolbarBubbleManager.a aVar);

    void b(IToolbarBubbleManager.a aVar);

    void b(IToolbarBubbleManager<?> iToolbarBubbleManager);

    void c(IToolbarBubbleManager.a aVar);
}
