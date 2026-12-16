package com.lynx.tasm.behavior.ui.scroll;

import android.view.ViewGroup;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbsLynxUIScroll<T extends ViewGroup> extends UISimpleView<T> {
    public void a(double d) {
    }

    public void a(LynxBaseUI lynxBaseUI, boolean z, String str, String str2) {
    }

    public void a(LynxBaseUI lynxBaseUI, boolean z, String str, String str2, int i) {
    }

    public abstract void a(boolean z);

    public void b(double d) {
    }

    public abstract void b(boolean z);

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollable() {
        return true;
    }

    @LynxProp(defaultInt = 0, name = "scroll-to-index")
    public abstract void scrollToIndex(int i);

    @LynxProp(defaultBoolean = true, name = "enable-scroll")
    public void setEnableScroll(boolean z) {
    }

    @LynxProp(defaultBoolean = false, name = "forbid-fling-focus-change")
    public void setForbidFlingFocusChange(boolean z) {
    }

    @LynxProp(defaultInt = 0, name = "lower-threshold")
    public abstract void setLowerThreshole(int i);

    @LynxProp(defaultBoolean = false, name = "scroll-bar-enable")
    public abstract void setScrollBarEnable(boolean z);

    @LynxProp(defaultInt = 0, name = "scroll-left")
    public abstract void setScrollLeft(int i);

    @LynxProp(defaultBoolean = false, name = "scroll-tap")
    public abstract void setScrollTap(boolean z);

    @LynxProp(defaultInt = 0, name = "scroll-top")
    public abstract void setScrollTop(int i);

    @LynxProp(defaultInt = 0, name = "upper-threshold")
    public abstract void setUpperThreshole(int i);

    public AbsLynxUIScroll(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateAttributes(q qVar) {
        ReadableMap readableMap = qVar.a;
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            char c = 65535;
            try {
                switch (nextKey.hashCode()) {
                    case -1571036001:
                        if (nextKey.equals("lower-threshold")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -402166408:
                        if (nextKey.equals("scroll-x")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -402166407:
                        if (nextKey.equals("scroll-y")) {
                            c = 7;
                            break;
                        }
                        break;
                    case -169901481:
                        if (nextKey.equals("enable-scroll")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 65137827:
                        if (nextKey.equals("scroll-tap")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 65138261:
                        if (nextKey.equals("scroll-top")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 660290816:
                        if (nextKey.equals("upper-threshold")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 1751260029:
                        if (nextKey.equals("scroll-bar-enable")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 2019037959:
                        if (nextKey.equals("scroll-left")) {
                            c = 3;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        setEnableScroll(readableMap.getBoolean(nextKey, true));
                        break;
                    case 1:
                        setLowerThreshole(readableMap.getInt(nextKey, 0));
                        break;
                    case 2:
                        setScrollBarEnable(readableMap.getBoolean(nextKey, false));
                        break;
                    case 3:
                        setScrollLeft(readableMap.getInt(nextKey, 0));
                        break;
                    case 4:
                        setScrollTap(readableMap.getBoolean(nextKey, false));
                        break;
                    case 5:
                        setScrollTop(readableMap.getInt(nextKey, 0));
                        break;
                    case 6:
                        setScrollX(readableMap.getDynamic(nextKey));
                        break;
                    case 7:
                        setScrollY(readableMap.getDynamic(nextKey));
                        break;
                    case '\b':
                        setUpperThreshole(readableMap.getInt(nextKey, 0));
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("setProperty error: " + nextKey + "\n" + e.toString());
            }
        }
        super.updateAttributes(qVar);
    }

    @LynxProp(name = "scroll-y")
    public void setScrollY(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            b(true);
            return;
        }
        int i = AnonymousClass1.a[aVar2.getType().ordinal()];
        if (i == 1) {
            b(aVar2.b());
        } else {
            if (i != 2) {
                return;
            }
            b("true".equals(aVar2.f()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @LynxProp(name = "scroll-x")
    public void setScrollX(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            a(false);
            return;
        }
        int i = AnonymousClass1.a[aVar2.getType().ordinal()];
        if (i == 1) {
            a(aVar2.b());
        } else {
            if (i != 2) {
                return;
            }
            a("true".equals(aVar2.f()));
        }
    }
}
