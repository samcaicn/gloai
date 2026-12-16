package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.view.LivePlaceHolderView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: InteractGameToolbarWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u001e\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001f\u0010\u001b\u001a\u00020\u00152\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00152\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010!\u001a\u00020\u0015H\u0016J\u001e\u0010\"\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0002R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameToolbarWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "cachedViewMap", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "Landroid/view/View;", "leftActionContainer", "Landroid/view/ViewGroup;", "leftIconList", "", "rightActionContainer", "rightIconList", "toolbarManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarManager;", "configToView", "layoutInflater", "Landroid/view/LayoutInflater;", "config", "root", "configToolbarViews", "", "iconList", "", "container", "getLayoutId", "", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "removeButtonsFromContainer", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractGameToolbarWidget extends LiveRecyclableWidget {
    private ViewGroup a;
    private ViewGroup b;
    private ak c;
    private final List<ToolbarButton> d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final List<ToolbarButton> e = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private Map<ToolbarButton, View> f = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_toolbar_interact_game, "layout", "ttlive_view_live_toolbar_interact_game");
    }

    public void a(Object[] objArr) {
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.action_left_container, "id", "action_left_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "contentView.action_left_container");
        this.a = (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite");
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout2, "contentView.action_container");
        this.b = (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout2, ViewGroup.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        n d = al.d();
        if (d == null) {
            throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        }
        ak akVar = (ak) ZeusTransformUtils.preCheckCast(d, ak.class, "com.byted.broadcast.lite");
        this.c = akVar;
        if (akVar == null) {
            kotlin.jvm.internal.l.c("toolbarManager");
        }
        akVar.a(this.dataCenter);
        ak akVar2 = this.c;
        if (akVar2 == null) {
            kotlin.jvm.internal.l.c("toolbarManager");
        }
        akVar2.c();
        IInteractGameToolbarConfig g = com.bytedance.android.livesdk.al.h.k().g();
        g.a(this.d);
        g.b(this.e);
        List<ToolbarButton> list = this.d;
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.c("leftActionContainer");
        }
        a(list, viewGroup);
        List<ToolbarButton> list2 = this.e;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.l.c("rightActionContainer");
        }
        a(list2, viewGroup2);
        IInteractGameToolbarConfig g2 = com.bytedance.android.livesdk.al.h.k().g();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        g2.a(aVar, context);
    }

    public void a_() {
        List<ToolbarButton> list = this.d;
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.c("leftActionContainer");
        }
        b(list, viewGroup);
        List<ToolbarButton> list2 = this.e;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.l.c("rightActionContainer");
        }
        b(list2, viewGroup2);
        this.d.clear();
        this.e.clear();
        this.f.clear();
    }

    private final void a(List<? extends ToolbarButton> list, ViewGroup viewGroup) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        LayoutInflater a = LivePlaceHolderView.a(LayoutInflater.from(this.context));
        if (a != null) {
            kotlin.jvm.internal.l.b(a, "LivePlaceHolderView.with….from(context)) ?: return");
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
                ExtendedToolbarButton.LocalIcon localIcon = new ExtendedToolbarButton.LocalIcon(toolbarButton);
                View a2 = a(a, toolbarButton, viewGroup);
                ak akVar = this.c;
                if (akVar == null) {
                    kotlin.jvm.internal.l.c("toolbarManager");
                }
                Map<ExtendedToolbarButton, View> c = akVar.c();
                kotlin.jvm.internal.l.b(c, "toolbarManager.viewMap");
                c.put(localIcon, a2);
                ViewParent parent = a2.getParent();
                if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(a2);
                }
                viewGroup.addView(a2);
                ak akVar2 = this.c;
                if (akVar2 == null) {
                    kotlin.jvm.internal.l.c("toolbarManager");
                }
                akVar2.a((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(localIcon, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), a2);
            }
        }
    }

    private final View a(LayoutInflater layoutInflater, ToolbarButton toolbarButton, ViewGroup viewGroup) {
        View view = (View) ZeusTransformUtils.preCheckCast(this.f.get(toolbarButton), View.class, "com.byted.broadcast.lite");
        if (view == null) {
            view = ZeusTransformUtils.inflate(layoutInflater, toolbarButton.getLayoutId(), viewGroup, false, "com.byted.broadcast.lite");
        }
        if (toolbarButton.getLayoutId() == LiveToolbarWidget.a) {
            this.f.put(toolbarButton, view);
            view.setBackgroundResource(toolbarButton.getDrawableUnfolded());
        }
        kotlin.jvm.internal.l.b(view, "view");
        view.setTag(toolbarButton);
        view.setVisibility(8);
        UIUtils.updateLayoutMargin(view, ay.b(14.0f), -3, -3, -3);
        return view;
    }

    private final void b(List<? extends ToolbarButton> list, ViewGroup viewGroup) {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
            ak akVar = this.c;
            if (akVar == null) {
                kotlin.jvm.internal.l.c("toolbarManager");
            }
            View view = (View) ZeusTransformUtils.preCheckCast(akVar.c().get(new ExtendedToolbarButton.LocalIcon(toolbarButton)), View.class, "com.byted.broadcast.lite");
            if (view != null) {
                viewGroup.removeView(view);
                ak akVar2 = this.c;
                if (akVar2 == null) {
                    kotlin.jvm.internal.l.c("toolbarManager");
                }
                akVar2.b(toolbarButton, view);
            }
        }
    }
}
