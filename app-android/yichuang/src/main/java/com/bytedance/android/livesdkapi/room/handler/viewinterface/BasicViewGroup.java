package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.SetsKt;
import kotlin.collections.s;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.l;

/* compiled from: BasicViewGroup.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u0016J,\u0010\u000e\u001a\u00020\n2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u0016J,\u0010\u0015\u001a\u00020\n2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\u0006\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/BasicViewGroup;", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalViewGroup;", "()V", "children", "", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalView;", "listeners", "", "Lkotlin/Function3;", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/ExternalViewGroupAction;", "", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/ExternalViewGroupListener;", "add", "view", "addListener", "listener", "childAt", "idx", "", "childCount", "remove", "removeListener", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BasicViewGroup implements IExternalViewGroup {
    private List<? extends IExternalView> children = s.a();
    private Set<? extends Function3<? super IExternalViewGroup, ? super IExternalView, ? super ExternalViewGroupAction, ab>> listeners = SetsKt.emptySet();

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public void add(IExternalView view) {
        IExternalView iExternalView = (IExternalView) ZeusTransformUtils.wrapperContextForParams(view, IExternalView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalView, "view");
        if (this.children.contains(iExternalView)) {
            return;
        }
        this.children = s.a((Collection) ZeusTransformUtils.preCheckCast(this.children, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iExternalView);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.listeners, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((Function3) ZeusTransformUtils.preCheckCast(it.next(), Function3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invoke(this, iExternalView, ExternalViewGroupAction.Add);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public void remove(IExternalView view) {
        IExternalView iExternalView = (IExternalView) ZeusTransformUtils.wrapperContextForParams(view, IExternalView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalView, "view");
        int childCount = childCount();
        this.children = s.c((Iterable) ZeusTransformUtils.preCheckCast(this.children, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iExternalView);
        if (childCount != childCount()) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.listeners, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                ((Function3) ZeusTransformUtils.preCheckCast(it.next(), Function3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invoke(this, iExternalView, ExternalViewGroupAction.Remove);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public void addListener(Function3<? super IExternalViewGroup, ? super IExternalView, ? super ExternalViewGroupAction, ab> listener) {
        Function3 function3 = (Function3) ZeusTransformUtils.wrapperContextForParams(listener, Function3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function3, "listener");
        this.listeners = SetsKt.plus(this.listeners, function3);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public void removeListener(Function3<? super IExternalViewGroup, ? super IExternalView, ? super ExternalViewGroupAction, ab> listener) {
        Function3 function3 = (Function3) ZeusTransformUtils.wrapperContextForParams(listener, Function3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function3, "listener");
        this.listeners = SetsKt.minus(this.listeners, function3);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public int childCount() {
        return this.children.size();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public IExternalView childAt(int idx) {
        return (IExternalView) ZeusTransformUtils.preCheckCast(this.children.get(idx), IExternalView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
