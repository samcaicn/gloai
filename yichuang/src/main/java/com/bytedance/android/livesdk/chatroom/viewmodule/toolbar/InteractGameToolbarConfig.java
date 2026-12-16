package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.InteractGameExitBehavior;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: InteractGameToolbarConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameToolbarConfig;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IInteractGameToolbarConfig;", "()V", "configLeft", "", "configList", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "configRight", "loadIndependentBehaviors", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "Provider", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.u, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractGameToolbarConfig implements IInteractGameToolbarConfig {
    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IInteractGameToolbarConfig
    public void a(List<ToolbarButton> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "configList");
        list2.add(ToolbarButton.MORE);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IInteractGameToolbarConfig
    public void b(List<ToolbarButton> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "configList");
        list2.add(ToolbarButton.INTERACT_GAME_EXIT);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IInteractGameToolbarConfig
    public void a(com.bytedance.ies.sdk.widgets.a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        kotlin.jvm.internal.l.d(context2, "context");
        n d = al.d();
        d.a(ToolbarButton.MORE, (n.b) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.e(context2, aVar), n.b.class, "com.byted.broadcast.lite"));
        d.a(ToolbarButton.INTERACT_GAME_EXIT, (n.b) ZeusTransformUtils.preCheckCast(new InteractGameExitBehavior(), n.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InteractGameToolbarConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameToolbarConfig$Provider;", "Lcom/bytedance/android/livesdk/service/LiveImplProvider$Provider;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IInteractGameToolbarConfig;", "()V", "setup", "Lcom/bytedance/android/livesdk/service/LiveImplProvider$Provider$Config;", "config", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.u$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<IInteractGameToolbarConfig> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<IInteractGameToolbarConfig> setup(g.b.a<IInteractGameToolbarConfig> aVar) {
            kotlin.jvm.internal.l.d(aVar, "config");
            g.b.a<IInteractGameToolbarConfig> a = aVar.a(new InteractGameToolbarConfig()).a();
            kotlin.jvm.internal.l.b(a, "config.provideWith(Inter…arConfig()).asSingleton()");
            return a;
        }
    }
}
