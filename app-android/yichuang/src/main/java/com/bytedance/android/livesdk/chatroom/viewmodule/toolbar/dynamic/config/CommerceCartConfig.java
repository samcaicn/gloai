package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.config;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarButtonMappingRule;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.room.placeholder.behavior.AudienceCommerceWrapper;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommerceCartConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0014J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/config/CommerceCartConfig;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarComponentConfig;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getContext", "()Landroid/content/Context;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "afterBehaviorLoad", "", "toolbarButton", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "behavior", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "afterBehaviorUnLoaded", "createBehavior", "button", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "isInMore", "", "isAnchor", "getBehaviorTypeString", "", "getButtonMappingRule", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarButtonMappingRule;", "getNewToolbarConstants", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommerceCartConfig extends ToolbarComponentConfig {
    private final Context b;
    private final a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceCartConfig(Context context, a aVar) {
        super(null, 1, null);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "dataCenter");
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = aVar;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig
    public ToolbarButtonMappingRule b() {
        return new ToolbarButtonMappingRule(ToolbarButton.COMMERCE, null, ToolbarButton.COMMERCE, ToolbarButton.COMMERCE_MORE);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig
    public NewToolbarButtonConstants c() {
        return (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(NewToolbarButtonConstants.CommerceCart.INSTANCE, NewToolbarButtonConstants.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig
    public n.b a(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        n.b bVar;
        l.d(newToolbarModel, "button");
        if (z) {
            return null;
        }
        Object c = newToolbarModel.getI().getC();
        if (!ZeusTransformUtils.instanceOf(c, IExternalButton.class)) {
            c = null;
        }
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.preCheckCast(c, IExternalButton.class, "com.byted.broadcast.lite");
        if (iExternalButton == null) {
            return null;
        }
        if (z2) {
            bVar = (n.b) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.room.placeholder.a.a(iExternalButton), n.b.class, "com.byted.broadcast.lite");
        } else {
            bVar = (n.b) ZeusTransformUtils.preCheckCast(new b(iExternalButton), n.b.class, "com.byted.broadcast.lite");
        }
        return bVar;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig
    public void b(ToolbarButton toolbarButton, n.b bVar) {
        l.d((n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite"), "behavior");
        if (toolbarButton == ToolbarButton.COMMERCE) {
            com.bytedance.android.live.core.utils.l.b(this.c, false, 1, (Object) null);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig
    public void a(ToolbarButton toolbarButton, n.b bVar) {
        l.d((n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite"), "behavior");
        if (toolbarButton == ToolbarButton.COMMERCE) {
            com.bytedance.android.live.core.utils.l.b(this.c, false, 1, (Object) null);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentConfig
    public String b(boolean z, boolean z2) {
        String name = c().getName();
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append(z ? "_More" : "_Toolbar");
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        sb3.append(z2 ? "_Anchor" : "_Audience");
        return sb3.toString();
    }
}
