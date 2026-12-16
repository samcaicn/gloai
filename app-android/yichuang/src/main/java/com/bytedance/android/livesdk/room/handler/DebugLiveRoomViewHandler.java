package com.bytedance.android.livesdk.room.handler;

import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalWidget;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ILayoutConstraint;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ViewGroupId;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DebugLiveRoomViewHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J \u0010\f\u001a\u00020\r\"\b\b\u0000\u0010\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0011H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010#\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010$\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010&\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010&\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/room/handler/DebugLiveRoomViewHandler;", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "realHandler", "(Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;)V", "getRealHandler", "()Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "findViewGroupById", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalViewGroup;", "id", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/constraint/ViewGroupId;", "getToolbarButtonNames", "", "loadIconModel", "", "M", "", "iconModel", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconModel;", "loadLegacyModel", "provideToolbarButton", "button", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;", "constraint", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/constraint/ILayoutConstraint;", "provideWidget", "widget", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalWidget;", "registerToolbarButtonView", "viewProvider", "registerToolbarLoadFilter", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "loadFilter", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/ToolbarComponentCheckInterface;", "buttonId", "", "removeToolbarButton", "removeWidget", "requestDismiss", "requestShow", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DebugLiveRoomViewHandler implements ILiveRoomViewHandler {
    private final ILiveRoomViewHandler a;

    public DebugLiveRoomViewHandler(ILiveRoomViewHandler iLiveRoomViewHandler) {
        ILiveRoomViewHandler iLiveRoomViewHandler2 = (ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(iLiveRoomViewHandler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomViewHandler2, "realHandler");
        this.a = iLiveRoomViewHandler2;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public IExternalViewGroup findViewGroupById(ViewGroupId id) {
        ViewGroupId viewGroupId = (ViewGroupId) ZeusTransformUtils.wrapperContextForParams(id, ViewGroupId.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(viewGroupId, "id");
        j.b().a("ttlive_room_controller", "call findViewGroupById" + viewGroupId);
        return this.a.findViewGroupById(viewGroupId);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void provideWidget(IExternalWidget widget, ILayoutConstraint constraint) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        l.d(iLayoutConstraint, "constraint");
        j.b().a("ttlive_room_controller", "call provideWidget " + iExternalWidget.getClass().getSimpleName() + ", " + iLayoutConstraint);
        this.a.provideWidget(iExternalWidget, iLayoutConstraint);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestShow(IExternalWidget widget) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        j.b().a("ttlive_room_controller", "call requestShow " + iExternalWidget.getClass().getSimpleName());
        this.a.requestShow(iExternalWidget);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestShow(IExternalButton button) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        j.b().a("ttlive_room_controller", "call requestShow " + iExternalButton.getClass().getSimpleName());
        this.a.requestShow(iExternalButton);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestDismiss(IExternalWidget widget) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        j.b().a("ttlive_room_controller", "call requestDismiss " + iExternalWidget.getClass().getSimpleName());
        this.a.requestDismiss(iExternalWidget);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void requestDismiss(IExternalButton button) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        j.b().a("ttlive_room_controller", "call requestDismiss " + iExternalButton.getClass().getSimpleName());
        this.a.requestDismiss(iExternalButton);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void removeWidget(IExternalWidget widget, ILayoutConstraint constraint) {
        IExternalWidget iExternalWidget = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(widget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget, "widget");
        l.d(iLayoutConstraint, "constraint");
        j.b().a("ttlive_room_controller", "call removeWidget " + iExternalWidget.getClass().getSimpleName() + ", " + iLayoutConstraint);
        this.a.removeWidget(iExternalWidget, iLayoutConstraint);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void provideToolbarButton(IExternalButton button, ILayoutConstraint constraint) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        l.d(iLayoutConstraint, "constraint");
        j.b().a("ttlive_room_controller", "call provideToolbarButton " + iExternalButton.getClass().getSimpleName() + ", " + iLayoutConstraint);
        this.a.provideToolbarButton(iExternalButton, iLayoutConstraint);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void registerToolbarLoadFilter(NewToolbarButtonConstants button, ToolbarComponentCheckInterface loadFilter) {
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = (ToolbarComponentCheckInterface) ZeusTransformUtils.wrapperContextForParams(loadFilter, ToolbarComponentCheckInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(button, "button");
        l.d(toolbarComponentCheckInterface, "loadFilter");
        j.b().a("ttlive_room_controller", "call registerToolbarLoadFilter " + button.getClass().getSimpleName() + ", " + toolbarComponentCheckInterface);
        this.a.registerToolbarLoadFilter(button, toolbarComponentCheckInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void registerToolbarLoadFilter(int buttonId, ToolbarComponentCheckInterface loadFilter) {
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = (ToolbarComponentCheckInterface) ZeusTransformUtils.wrapperContextForParams(loadFilter, ToolbarComponentCheckInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(toolbarComponentCheckInterface, "loadFilter");
        this.a.registerToolbarLoadFilter(buttonId, toolbarComponentCheckInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void registerToolbarButtonView(IExternalButton viewProvider) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(viewProvider, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "viewProvider");
        j.b().a("ttlive_room_controller", "call registerToolbarButtonView " + iExternalButton.getClass().getSimpleName());
        this.a.registerToolbarButtonView(iExternalButton);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void removeToolbarButton(IExternalButton button, ILayoutConstraint constraint) {
        IExternalButton iExternalButton = (IExternalButton) ZeusTransformUtils.wrapperContextForParams(button, IExternalButton.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILayoutConstraint iLayoutConstraint = (ILayoutConstraint) ZeusTransformUtils.wrapperContextForParams(constraint, ILayoutConstraint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalButton, "button");
        l.d(iLayoutConstraint, "constraint");
        j.b().a("ttlive_room_controller", "call removeToolbarButton " + iExternalButton.getClass().getSimpleName() + ", " + iLayoutConstraint);
        this.a.removeToolbarButton(iExternalButton, iLayoutConstraint);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public <M> void loadIconModel(IExternalIconModel<M> iconModel) {
        l.d(iconModel, "iconModel");
        j.b().a("ttlive_room_controller", "call loadIconModel " + iconModel.getClass().getSimpleName());
        this.a.loadIconModel(iconModel);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public void loadLegacyModel() {
        j.b().a("ttlive_room_controller", "call loadLegacyModel");
        this.a.loadLegacyModel();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler
    public String getToolbarButtonNames() {
        return this.a.getToolbarButtonNames();
    }
}
