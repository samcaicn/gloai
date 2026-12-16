package com.bytedance.android.livesdk.room.placeholder.widget;

import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalWidget;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RightCardPlaceHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/room/placeholder/widget/RightCardPlaceHolder;", "Lcom/bytedance/android/livesdk/room/placeholder/widget/SingleViewPlaceHolder;", "()V", "cache", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalWidget;", "Lcom/bytedance/android/livesdk/room/placeholder/widget/RightCardWidgetWrapper;", "Lkotlin/collections/HashMap;", "attachWidget", "", "widget", "detachWidget", "onUnload", "requestDismiss", "requestShow", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RightCardPlaceHolder extends SingleViewPlaceHolder {
    private final HashMap<IExternalWidget, RightCardWidgetWrapper> a = new HashMap<>();

    @Override // com.bytedance.android.livesdk.room.placeholder.widget.SingleViewPlaceHolder, com.bytedance.android.livesdk.room.placeholder.widget.IExternalWidgetPlaceHolder
    public void a(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget2, "widget");
        if (t()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj = map.get(iExternalWidget2);
            if (obj == null) {
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                l.b(aVar, "dataCenter");
                obj = new RightCardWidgetWrapper(iExternalWidget2, aVar);
                map.put(iExternalWidget2, obj);
            }
            super.a((IExternalWidget) ZeusTransformUtils.preCheckCast((RightCardWidgetWrapper) ZeusTransformUtils.preCheckCast(obj, RightCardWidgetWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.widget.SingleViewPlaceHolder, com.bytedance.android.livesdk.room.placeholder.widget.IExternalWidgetPlaceHolder
    public void b(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget2, "widget");
        if (t()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj = map.get(iExternalWidget2);
            if (obj == null) {
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                l.b(aVar, "dataCenter");
                obj = new RightCardWidgetWrapper(iExternalWidget2, aVar);
                map.put(iExternalWidget2, obj);
            }
            super.b((IExternalWidget) ZeusTransformUtils.preCheckCast((RightCardWidgetWrapper) ZeusTransformUtils.preCheckCast(obj, RightCardWidgetWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a.remove(iExternalWidget2);
        }
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.widget.SingleViewPlaceHolder, com.bytedance.android.livesdk.room.placeholder.widget.IExternalWidgetPlaceHolder
    public void c(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget2, "widget");
        if (t()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj = map.get(iExternalWidget2);
            if (obj == null) {
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                l.b(aVar, "dataCenter");
                obj = new RightCardWidgetWrapper(iExternalWidget2, aVar);
                map.put(iExternalWidget2, obj);
            }
            super.c((IExternalWidget) ZeusTransformUtils.preCheckCast((RightCardWidgetWrapper) ZeusTransformUtils.preCheckCast(obj, RightCardWidgetWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.widget.SingleViewPlaceHolder, com.bytedance.android.livesdk.room.placeholder.widget.IExternalWidgetPlaceHolder
    public void d(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget2, "widget");
        if (t()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj = map.get(iExternalWidget2);
            if (obj == null) {
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                l.b(aVar, "dataCenter");
                obj = new RightCardWidgetWrapper(iExternalWidget2, aVar);
                map.put(iExternalWidget2, obj);
            }
            super.d((IExternalWidget) ZeusTransformUtils.preCheckCast((RightCardWidgetWrapper) ZeusTransformUtils.preCheckCast(obj, RightCardWidgetWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdk.room.placeholder.widget.SingleViewPlaceHolder, com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        Collection<RightCardWidgetWrapper> values = this.a.values();
        l.b(values, "cache.values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            RightCardWidgetWrapper rightCardWidgetWrapper = (RightCardWidgetWrapper) ZeusTransformUtils.preCheckCast(it.next(), RightCardWidgetWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(rightCardWidgetWrapper, "it");
            super.b((IExternalWidget) ZeusTransformUtils.preCheckCast(rightCardWidgetWrapper, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.a.clear();
        super.a_();
    }
}
