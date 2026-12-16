package com.lynx.tasm.behavior.ui.list;

import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbsLynxList<T extends ViewGroup> extends UISimpleView<T> {
    private int[] a;
    private int[] b;
    private com.lynx.tasm.g c;
    private LynxBaseUI d;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollable() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
    }

    @LynxProp(customType = "1", name = "cache-queue-ratio")
    public abstract void setCacheQueueRatio(com.lynx.react.bridge.a aVar);

    @LynxProp(defaultInt = 1, name = "column-count")
    public abstract void setColumnCount(int i);

    @LynxProp(customType = Room.USER_FROM_TIMELINE, name = "list-cross-axis-gap")
    public abstract void setCrossAxisGap(float f);

    @LynxProp(customType = "false", name = "paging-enabled")
    public abstract void setEnablePagerSnap(com.lynx.react.bridge.a aVar);

    @LynxProp(name = "sticky")
    public abstract void setEnableSticky(com.lynx.react.bridge.a aVar);

    @LynxProp(customType = Room.USER_FROM_TIMELINE, name = "initial-scroll-index")
    public abstract void setInitialScrollIndex(com.lynx.react.bridge.a aVar);

    @LynxProp(customType = "single", name = "list-type")
    public abstract void setListType(String str);

    @LynxProp(defaultInt = Constants.EventMessageType.SubType.BLOCK_DOWNLOAD_ERROR, name = "lower-threshold")
    public abstract void setLowerThreshold(com.lynx.react.bridge.a aVar);

    @LynxProp(defaultInt = 0, name = "lower-threshold-item-count")
    public void setLowerThresholdItemCount(com.lynx.react.bridge.a aVar) {
    }

    @LynxProp(customType = Room.USER_FROM_TIMELINE, name = "list-main-axis-gap")
    public abstract void setMainAxisGap(float f);

    @LynxProp(defaultBoolean = false, name = "needs-visible-cells")
    public abstract void setNeedVisibleCells(boolean z);

    @LynxProp(defaultBoolean = false, name = "no-invalidate")
    public abstract void setNoInvalidate(boolean z);

    @LynxProp(customType = "true", name = "enable-scroll")
    public abstract void setScrollEnable(com.lynx.react.bridge.a aVar);

    @LynxProp(customType = "200", name = "scroll-event-throttle")
    public abstract void setScrollEventThrottle(com.lynx.react.bridge.a aVar);

    @LynxProp(customType = "10", name = "scroll-state-change-event-throttle")
    public abstract void setScrollStateChangeEventThrottle(String str);

    @LynxProp(customType = "false", name = "scroll-x")
    public abstract void setScrollX(com.lynx.react.bridge.a aVar);

    @LynxProp(customType = "true", name = "scroll-y")
    public abstract void setScrollY(com.lynx.react.bridge.a aVar);

    @LynxProp(defaultInt = 0, name = "sticky-offset")
    public abstract void setStickyOffset(com.lynx.react.bridge.a aVar);

    @LynxProp(customType = "true", name = "touch-scroll")
    public abstract void setTouchScroll(com.lynx.react.bridge.a aVar);

    @LynxProp(customType = "none", name = "update-animation")
    public abstract void setUpdateAnimation(String str);

    @LynxProp(defaultInt = Constants.EventMessageType.SubType.BLOCK_DOWNLOAD_ERROR, name = "upper-threshold")
    public abstract void setUpperThreshold(com.lynx.react.bridge.a aVar);

    @LynxProp(defaultInt = 0, name = "upper-threshold-item-count")
    public void setUpperThresholdItemCount(com.lynx.react.bridge.a aVar) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbsLynxList(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            r2.<init>(r3)
            r0 = 2
            int[] r1 = new int[r0]
            r2.a = r1
            int[] r0 = new int[r0]
            r2.b = r0
            com.lynx.tasm.g r3 = r3.k()
            r2.c = r3
            r3 = 0
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.AbsLynxList.<init>(com.lynx.tasm.behavior.j):void");
    }

    public final JavaOnlyMap a() {
        return this.c.a(getSign());
    }

    public final LynxUI a(int i, long j) {
        this.c.a(getSign(), i, j);
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.d, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = null;
        return lynxUI;
    }

    public final void a(LynxUI lynxUI, int i, long j) {
        this.c.a(getSign(), lynxUI.getSign(), i, j);
    }

    public final void a(LynxUI lynxUI) {
        this.c.a(getSign(), lynxUI.getSign());
    }

    public final LynxUI b(int i, long j) {
        LynxBaseUI a;
        int b = this.c.b(getSign(), i, j);
        if (b <= 0 || (a = this.mContext.a(b)) == null || !ZeusTransformUtils.instanceOf(a, UIComponent.class)) {
            return null;
        }
        return (UIComponent) ZeusTransformUtils.preCheckCast(a, UIComponent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b(LynxUI lynxUI) {
        this.c.b(getSign(), lynxUI.getSign());
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void insertChild(LynxBaseUI lynxBaseUI, int i) {
        this.d = lynxBaseUI;
        lynxBaseUI.setParent(this);
        this.mChildren.add(this.mChildren.size(), lynxBaseUI);
        onInsertChild(lynxBaseUI, i);
    }

    @LynxProp(customType = "true", name = "over-scroll")
    public void setOverScroll(com.lynx.react.bridge.a aVar) {
        boolean b;
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableType type = aVar2.getType();
        if (type == ReadableType.String) {
            b = "true".equals(aVar2.f());
        } else {
            b = type == ReadableType.Boolean ? aVar2.b() : true;
        }
        if (b) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOverScrollMode(0);
        } else {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.mView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOverScrollMode(2);
        }
    }
}
