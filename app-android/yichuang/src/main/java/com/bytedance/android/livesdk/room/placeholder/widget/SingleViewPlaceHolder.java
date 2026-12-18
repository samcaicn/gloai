package com.bytedance.android.livesdk.room.placeholder.widget;

import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalWidget;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SingleViewPlaceHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002J\u001f\u0010\r\u001a\u00020\u00072\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0011J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/room/placeholder/widget/SingleViewPlaceHolder;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/room/placeholder/widget/IExternalWidgetPlaceHolder;", "()V", "attachedWidget", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalWidget;", "attachWidget", "", "widget", "detachWidget", "getContainerRect", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/Rect;", "internalDetachWidget", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "requestDismiss", "requestShow", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SingleViewPlaceHolder extends LiveRecyclableWidget implements IExternalWidgetPlaceHolder {
    private IExternalWidget a;

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
    }

    public void a(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2;
        IExternalWidget iExternalWidget3 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget3, "widget");
        if (t()) {
            IExternalWidget iExternalWidget4 = this.a;
            if (iExternalWidget4 != null) {
                if (k.a()) {
                    au.a(iExternalWidget3 + "将被加入到一个已经存在" + iExternalWidget4 + "的位置");
                }
                e(iExternalWidget4);
            }
            this.a = iExternalWidget3;
            if (!u() || (iExternalWidget2 = this.a) == null) {
                return;
            }
            iExternalWidget2.onLoad();
        }
    }

    private final void e(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (t() && l.a(iExternalWidget2, this.a)) {
            iExternalWidget2.onViewWillDetach();
            this.containerView.removeAllViews();
            IExternalWidget iExternalWidget3 = this.a;
            if (iExternalWidget3 != null) {
                iExternalWidget3.onUnload();
            }
            this.a = (IExternalWidget) ZeusTransformUtils.preCheckCast((Object) null, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            iExternalWidget2.onViewDetached();
        }
    }

    public void b(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget2, "widget");
        e(iExternalWidget2);
    }

    public void c(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget2, "widget");
        if (t() && l.a(iExternalWidget2, this.a)) {
            iExternalWidget2.onViewWillAttach(b());
            this.a = iExternalWidget2;
            this.containerView.addView(iExternalWidget2.getView());
            this.containerView.post((Runnable) ZeusTransformUtils.preCheckCast(new a(this, iExternalWidget2), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            ViewGroup viewGroup = this.containerView;
            l.b(viewGroup, "containerView");
            if (viewGroup.getVisibility() != 0) {
                ViewGroup viewGroup2 = this.containerView;
                l.b(viewGroup2, "containerView");
                viewGroup2.setVisibility(0);
            }
        }
    }

    /* compiled from: SingleViewPlaceHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Runnable {
        final /* synthetic */ SingleViewPlaceHolder a;
        final /* synthetic */ IExternalWidget b;

        a(SingleViewPlaceHolder singleViewPlaceHolder, IExternalWidget iExternalWidget) {
            IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = singleViewPlaceHolder;
            this.b = iExternalWidget2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.onViewAttached(this.a.b());
        }
    }

    public void d(IExternalWidget iExternalWidget) {
        IExternalWidget iExternalWidget2 = (IExternalWidget) ZeusTransformUtils.wrapperContextForParams(iExternalWidget, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalWidget2, "widget");
        if (t() && l.a(iExternalWidget2, this.a)) {
            iExternalWidget2.onViewWillDetach();
            this.containerView.removeAllViews();
            iExternalWidget2.onViewDetached();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect b() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            return new Rect(kotlin.b_.a.a(viewGroup.getX()), kotlin.b_.a.a(viewGroup.getY()), viewGroup.getWidth(), viewGroup.getHeight());
        }
        return new Rect(0, 0, 0, 0);
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
        IExternalWidget iExternalWidget = this.a;
        if (iExternalWidget != null) {
            iExternalWidget.onLoad();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        IExternalWidget iExternalWidget = this.a;
        if (iExternalWidget != null) {
            e(iExternalWidget);
            IExternalWidget iExternalWidget2 = this.a;
            if (iExternalWidget2 != null) {
                iExternalWidget2.onUnload();
            }
            this.a = (IExternalWidget) ZeusTransformUtils.preCheckCast((Object) null, IExternalWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
