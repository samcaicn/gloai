package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import android.content.Context;
import android.util.SparseArray;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.config.CommerceCartConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ComponentConfigManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ&\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0007J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ \u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ \u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ \u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u001e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ComponentConfigManager;", "", "()V", "configMap", "Landroid/util/SparseArray;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarComponentConfig;", "afterBehaviorLoad", "", "toolbarButton", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "behavior", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "isInMore", "", "isAnchor", "afterBehaviorUnLoaded", "clear", "getBehaviorMappingName", "", "getExistedBehavior", "model", "getOrCreateBehavior", "getToolbarButtonMapping", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "getToolbarManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarManager;", "isFold", "initCommonComponents", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "needCheckWhenAdd2MorePanel", "registerComponentConfig", "config", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ComponentConfigManager {
    private final SparseArray<ToolbarComponentConfig> a = new SparseArray<>();

    public final void a(ToolbarComponentConfig toolbarComponentConfig) {
        l.d(toolbarComponentConfig, "config");
        this.a.put(toolbarComponentConfig.a().getId(), toolbarComponentConfig);
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar, Context context, CompositeDisposable compositeDisposable) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        l.d(context2, "context");
        l.d(compositeDisposable, "cd");
        a((ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(new CommerceCartConfig(context2, aVar), ToolbarComponentConfig.class, "com.byted.broadcast.lite"));
    }

    public final ToolbarButton a(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        l.d(newToolbarModel, "model");
        ToolbarComponentConfig toolbarComponentConfig = (ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(this.a.get(newToolbarModel.getB()), ToolbarComponentConfig.class, "com.byted.broadcast.lite");
        if (toolbarComponentConfig != null) {
            return toolbarComponentConfig.a(z2, z);
        }
        return null;
    }

    public final n.b b(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        ToolbarButton a;
        ak a2;
        l.d(newToolbarModel, "model");
        if (((ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(this.a.get(newToolbarModel.getB()), ToolbarComponentConfig.class, "com.byted.broadcast.lite")) == null || (a = a(newToolbarModel, z, z2)) == null || (a2 = a(z)) == null) {
            return null;
        }
        return a2.c(a);
    }

    public final n.b c(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        ToolbarButton a;
        l.d(newToolbarModel, "toolbarButton");
        ToolbarComponentConfig toolbarComponentConfig = (ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(this.a.get(newToolbarModel.getB()), ToolbarComponentConfig.class, "com.byted.broadcast.lite");
        if (toolbarComponentConfig == null || (a = toolbarComponentConfig.a(z2, z)) == null) {
            return null;
        }
        ak a2 = a(z);
        n.b d = a2 != null ? a2.d(a) : null;
        return d == null ? toolbarComponentConfig.a(newToolbarModel, z, Boolean.valueOf(z2)) : d;
    }

    public final String d(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        String b;
        l.d(newToolbarModel, "toolbarButton");
        ToolbarComponentConfig toolbarComponentConfig = (ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(this.a.get(newToolbarModel.getB()), ToolbarComponentConfig.class, "com.byted.broadcast.lite");
        return (toolbarComponentConfig == null || (b = toolbarComponentConfig.b(z, z2)) == null) ? "null" : b;
    }

    private final ak a(boolean z) {
        ak a;
        if (z) {
            a = al.b();
            if (!ZeusTransformUtils.instanceOf(a, ak.class)) {
                return null;
            }
        } else {
            a = al.a();
            if (!ZeusTransformUtils.instanceOf(a, ak.class)) {
                return null;
            }
        }
        return a;
    }

    public final boolean a(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "toolbarButton");
        ToolbarComponentConfig toolbarComponentConfig = (ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(this.a.get(newToolbarModel.getB()), ToolbarComponentConfig.class, "com.byted.broadcast.lite");
        if (toolbarComponentConfig != null) {
            return toolbarComponentConfig.d();
        }
        return false;
    }

    public final void a(NewToolbarModel newToolbarModel, n.b bVar, boolean z, boolean z2) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        l.d(newToolbarModel, "toolbarButton");
        l.d(bVar2, "behavior");
        ToolbarComponentConfig toolbarComponentConfig = (ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(this.a.get(newToolbarModel.getB()), ToolbarComponentConfig.class, "com.byted.broadcast.lite");
        if (toolbarComponentConfig != null) {
            toolbarComponentConfig.b(a(newToolbarModel, z, z2), bVar2);
        }
    }

    public final void b(NewToolbarModel newToolbarModel, n.b bVar, boolean z, boolean z2) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        l.d(newToolbarModel, "toolbarButton");
        l.d(bVar2, "behavior");
        ToolbarComponentConfig toolbarComponentConfig = (ToolbarComponentConfig) ZeusTransformUtils.preCheckCast(this.a.get(newToolbarModel.getB()), ToolbarComponentConfig.class, "com.byted.broadcast.lite");
        if (toolbarComponentConfig != null) {
            toolbarComponentConfig.a(a(newToolbarModel, z, z2), bVar2);
        }
    }
}
