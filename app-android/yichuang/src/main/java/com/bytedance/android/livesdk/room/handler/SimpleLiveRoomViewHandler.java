package com.bytedance.android.livesdk.room.handler;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.b;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.g;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.f;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.room.iconmodel.ExternalIconModelWrapper;
import com.bytedance.android.livesdk.room.placeholder.behavior.AnchorCommerceWrapper;
import com.bytedance.android.livesdk.room.placeholder.behavior.AudienceCommerceWrapper;
import com.bytedance.android.livesdk.room.placeholder.behavior.ExternalButtonBehaviorWrapper;
import com.bytedance.android.livesdk.room.placeholder.widget.IExternalWidgetPlaceHolder;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalWidget;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ILayoutConstraint;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ToolbarMain;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ToolbarMore;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ViewGroupId;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermIconFramework;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.m;

/* compiled from: SimpleLiveRoomViewHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J \u0010\u001f\u001a\u00020\u0010\"\b\b\u0000\u0010 *\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H 0#H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\u0018\u0010%\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0004H\u0016J\u0018\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020\u0004H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0014H\u0016J\u0018\u0010,\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\u0018\u0010,\u001a\u00020\u00102\u0006\u00100\u001a\u0002012\u0006\u0010.\u001a\u00020/H\u0016J\u0018\u00102\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0004H\u0016J\u0018\u00103\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020\u0004H\u0016J\u0010\u00104\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u00104\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u00105\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u00105\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/bytedance/android/livesdk/room/handler/SimpleLiveRoomViewHandler;", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "placeHolderMap", "", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/constraint/ILayoutConstraint;", "Lcom/bytedance/android/livesdk/room/placeholder/widget/IExternalWidgetPlaceHolder;", "stiFramework", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTermIconFramework;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Ljava/util/Map;Lcom/bytedance/android/livesdkapi/sti/framework/IShortTermIconFramework;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getPlaceHolderMap", "()Ljava/util/Map;", "setPlaceHolderMap", "(Ljava/util/Map;)V", "addToolbarMoreViewProvider", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", "button", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;", "createBehaviorForButton", "Lcom/bytedance/android/livesdk/room/placeholder/behavior/ExternalButtonBehaviorWrapper;", "findViewGroupById", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalViewGroup;", "id", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/constraint/ViewGroupId;", "getButtonFromName", "targetButtonName", "", "getToolbarButtonNames", "loadIconModel", "M", "", "iconModel", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconModel;", "loadLegacyModel", "provideToolbarButton", "constraint", "provideWidget", "widget", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalWidget;", "registerToolbarButtonView", "viewProvider", "registerToolbarLoadFilter", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "loadFilter", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/ToolbarComponentCheckInterface;", "buttonId", "", "removeToolbarButton", "removeWidget", "requestDismiss", "requestShow", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SimpleLiveRoomViewHandler implements ILiveRoomViewHandler {
    private Map<ILayoutConstraint, ? extends IExternalWidgetPlaceHolder> a;
    private IShortTermIconFramework b;
    private final a c;

    private final void a(f fVar, IExternalButton iExternalButton) {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void loadLegacyModel() {
    }

    public SimpleLiveRoomViewHandler(Map<ILayoutConstraint, ? extends IExternalWidgetPlaceHolder> map, IShortTermIconFramework iShortTermIconFramework, a aVar) {
        Map<ILayoutConstraint, ? extends IExternalWidgetPlaceHolder> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IShortTermIconFramework iShortTermIconFramework2 = (IShortTermIconFramework) ZeusTransformUtils.wrapperContextForParams(iShortTermIconFramework, IShortTermIconFramework.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map2, "placeHolderMap");
        l.d(aVar, "dataCenter");
        this.a = map2;
        this.b = iShortTermIconFramework2;
        this.c = aVar;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public IExternalViewGroup findViewGroupById(ViewGroupId id) {
        l.d((ViewGroupId) ZeusTransformUtils.wrapperContextForParams(id, ViewGroupId.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "id");
        IService a = e.a(IHostContext.class);
        l.b(a, "ServiceManager.getServic…IHostContext::class.java)");
        l.a(AppConstants.CHANNEL_LOCAL_TEST, ((IHostContext) ZeusTransformUtils.preCheckCast(a, IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel());
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("An operation is not implemented: Not yet implemented"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void provideWidget(IExternalWidget widget, ILayoutConstraint constraint) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        l.d(iLayoutConstraint, "constraint");
        IExternalWidgetPlaceHolder iExternalWidgetPlaceHolder = (IExternalWidgetPlaceHolder) ZeusTransformUtils.preCheckCast(this.a.get(iLayoutConstraint), IExternalWidgetPlaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iExternalWidgetPlaceHolder != null) {
            iExternalWidgetPlaceHolder.a(iExternalWidget);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void removeWidget(IExternalWidget widget, ILayoutConstraint constraint) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        l.d(iLayoutConstraint, "constraint");
        IExternalWidgetPlaceHolder iExternalWidgetPlaceHolder = (IExternalWidgetPlaceHolder) ZeusTransformUtils.preCheckCast(this.a.get(iLayoutConstraint), IExternalWidgetPlaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iExternalWidgetPlaceHolder != null) {
            iExternalWidgetPlaceHolder.b(iExternalWidget);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestShow(IExternalWidget widget) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.values(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((IExternalWidgetPlaceHolder) ZeusTransformUtils.preCheckCast(it.next(), IExternalWidgetPlaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(iExternalWidget);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestDismiss(IExternalWidget widget) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.values(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((IExternalWidgetPlaceHolder) ZeusTransformUtils.preCheckCast(it.next(), IExternalWidgetPlaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(iExternalWidget);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void provideToolbarButton(IExternalButton button, ILayoutConstraint constraint) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        l.d(iLayoutConstraint, "constraint");
        f a = a(iExternalButton.getTargetButtonName());
        if (a != null) {
            ExternalButtonBehaviorWrapper a2 = a(iExternalButton);
            if (l.a(iLayoutConstraint, ToolbarMain.INSTANCE)) {
                al.a().a(a, (n.b) ZeusTransformUtils.preCheckCast(a2, n.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (l.a(iLayoutConstraint, ToolbarMore.INSTANCE)) {
                al.b().a(a, (n.b) ZeusTransformUtils.preCheckCast(a2, n.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            IService a3 = e.a(IHostContext.class);
            l.b(a3, "ServiceManager.getServic…IHostContext::class.java)");
            if (l.a(AppConstants.CHANNEL_LOCAL_TEST, ((IHostContext) ZeusTransformUtils.preCheckCast(a3, IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel())) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("An operation is not implemented: 现在不支持除了主按钮区/more按钮区域之外的其他按钮区域"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void registerToolbarLoadFilter(NewToolbarButtonConstants button, ToolbarComponentCheckInterface loadFilter) {
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = (ToolbarComponentCheckInterface) ZeusTransformUtils.wrapperContextForParams(loadFilter, ToolbarComponentCheckInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(button, "button");
        l.d(toolbarComponentCheckInterface, "loadFilter");
        g.a.a(button, toolbarComponentCheckInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void registerToolbarLoadFilter(int buttonId, ToolbarComponentCheckInterface loadFilter) {
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = (ToolbarComponentCheckInterface) ZeusTransformUtils.wrapperContextForParams(loadFilter, ToolbarComponentCheckInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(toolbarComponentCheckInterface, "loadFilter");
        g.a.a(buttonId, toolbarComponentCheckInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void registerToolbarButtonView(IExternalButton viewProvider) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(viewProvider, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "viewProvider");
        f a = a(iExternalButton.getTargetButtonName());
        if (a != null) {
            a(a, iExternalButton);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestShow(IExternalButton button) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        f a = a(iExternalButton.getTargetButtonName());
        if (a != null) {
            al.e().a(a);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestDismiss(IExternalButton button) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        f a = a(iExternalButton.getTargetButtonName());
        if (a != null) {
            al.e().b(a);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void removeToolbarButton(IExternalButton button, ILayoutConstraint constraint) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        l.d(iLayoutConstraint, "constraint");
        f a = a(iExternalButton.getTargetButtonName());
        if (a != null) {
            ExternalButtonBehaviorWrapper a2 = a(iExternalButton);
            if (l.a(iLayoutConstraint, ToolbarMain.INSTANCE)) {
                al.a().b(a, (n.b) ZeusTransformUtils.preCheckCast(a2, n.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (l.a(iLayoutConstraint, ToolbarMore.INSTANCE)) {
                al.b().b(a, (n.b) ZeusTransformUtils.preCheckCast(a2, n.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            IService a3 = e.a(IHostContext.class);
            l.b(a3, "ServiceManager.getServic…IHostContext::class.java)");
            if (l.a(AppConstants.CHANNEL_LOCAL_TEST, ((IHostContext) ZeusTransformUtils.preCheckCast(a3, IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel())) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("An operation is not implemented: 现在不支持除了主按钮区/more按钮区域之外的其他按钮区域"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    private final ExternalButtonBehaviorWrapper a(IExternalButton iExternalButton) {
        IExternalButton iExternalButton2 = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(iExternalButton, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (l.a(iExternalButton2.getTargetButtonName(), ToolbarButton.COMMERCE.name())) {
            if (!com.bytedance.android.live.core.utils.l.b(this.c, false, 1, (Object) null)) {
                return (ExternalButtonBehaviorWrapper) ZeusTransformUtils.preCheckCast(new AudienceCommerceWrapper(iExternalButton2), ExternalButtonBehaviorWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return (ExternalButtonBehaviorWrapper) ZeusTransformUtils.preCheckCast(new AnchorCommerceWrapper(iExternalButton2), ExternalButtonBehaviorWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return new ExternalButtonBehaviorWrapper(iExternalButton2);
    }

    private final f a(String str) {
        ToolbarButton fromName = ToolbarButton.fromName(str);
        if (fromName != null) {
            return fromName.extended();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public <M> void loadIconModel(IExternalIconModel<M> iconModel) {
        l.d(iconModel, "iconModel");
        ExternalIconModelWrapper externalIconModelWrapper = new ExternalIconModelWrapper(iconModel);
        IShortTermIconFramework iShortTermIconFramework = this.b;
        if (iShortTermIconFramework != null) {
            iShortTermIconFramework.load((IShortTermIconFramework) ZeusTransformUtils.preCheckCast(externalIconModelWrapper, IIconModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Object) Integer.valueOf(iconModel.getTypeId()));
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public String getToolbarButtonNames() {
        b bVar;
        ak a = al.a();
        if (!ZeusTransformUtils.instanceOf(a, ak.class)) {
            a = null;
        }
        if (a == null || (bVar = a.a) == null) {
            return null;
        }
        return bVar.a();
    }
}
