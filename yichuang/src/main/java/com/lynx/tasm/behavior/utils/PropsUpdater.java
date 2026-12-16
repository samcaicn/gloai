package com.lynx.tasm.behavior.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.utils.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PropsUpdater {
    private static final Map<Class<?>, LynxUISetter<?>> a = new ConcurrentHashMap();
    private static final Map<Class<?>, ShadowNodeSetter<?>> b = new ConcurrentHashMap();
    private static final Map<String, Settable> c = new HashMap();

    public static void a(LynxBaseUI lynxBaseUI, q qVar) {
        LynxUISetter a2 = a(lynxBaseUI.getClass());
        ReadableMapKeySetIterator keySetIterator = qVar.a.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            try {
                a2.a(lynxBaseUI, nextKey, qVar);
            } catch (Throwable th) {
                RuntimeException runtimeException = new RuntimeException("Error while updating property '" + nextKey + "' in ui " + lynxBaseUI.getTagName() + ": " + th.getMessage(), th);
                runtimeException.setStackTrace(th.getStackTrace());
                ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxBaseUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(runtimeException, 1301, lynxBaseUI.getPlatformCustomInfo());
            }
        }
    }

    public static <T extends ShadowNode> void a(T t, q qVar) {
        ShadowNodeSetter b2 = b(t.getClass());
        ReadableMapKeySetIterator keySetIterator = qVar.a.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            b2.a(t, keySetIterator.nextKey(), qVar);
        }
    }

    static <T extends LynxBaseUI> LynxUISetter<T> a(Class<? extends LynxBaseUI> cls) {
        Map<Class<?>, LynxUISetter<?>> map = a;
        LynxUISetter<T> lynxUISetter = (LynxUISetter) ZeusTransformUtils.preCheckCast(map.get(cls), LynxUISetter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxUISetter == null) {
            lynxUISetter = (LynxUISetter) ZeusTransformUtils.preCheckCast(c(cls), LynxUISetter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxUISetter == null) {
                String str = "PropsSetter not generated for class: " + cls.getName() + ". You should add module lynxProcessor";
                if (LynxEnv.e().B() && LynxEnv.e().l()) {
                    throw new IllegalStateException(str);
                }
                LLog.e("PropsUpdater", str);
                lynxUISetter = new FallbackLynxUISetter<>(cls);
            }
            map.put(cls, lynxUISetter);
        }
        return lynxUISetter;
    }

    static <T extends ShadowNode> ShadowNodeSetter<T> b(Class<? extends ShadowNode> cls) {
        Map<Class<?>, ShadowNodeSetter<?>> map = b;
        ShadowNodeSetter<T> shadowNodeSetter = (ShadowNodeSetter) ZeusTransformUtils.preCheckCast(map.get(cls), ShadowNodeSetter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (shadowNodeSetter == null) {
            shadowNodeSetter = (ShadowNodeSetter) ZeusTransformUtils.preCheckCast(c(cls), ShadowNodeSetter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (shadowNodeSetter == null) {
                shadowNodeSetter = new FallbackShadowNodeSetter<>(cls);
            }
            map.put(cls, shadowNodeSetter);
        }
        return shadowNodeSetter;
    }

    private static <T> T c(Class<?> cls) {
        String str = cls.getName() + "$$PropsSetter";
        T t = (T) ((Settable) ZeusTransformUtils.preCheckCast(c.get(str), Settable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (t != null) {
            return t;
        }
        try {
            return (T) ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance();
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            throw new RuntimeException("Unable to instantiate methods getter for " + str, e);
        } catch (InstantiationException e2) {
            e = e2;
            throw new RuntimeException("Unable to instantiate methods getter for " + str, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FallbackLynxUISetter<T extends LynxBaseUI> implements LynxUISetter<T> {
        private final Map<String, e.j> a;

        private FallbackLynxUISetter(Class<? extends LynxBaseUI> cls) {
            this.a = e.a(cls);
        }

        @Override // com.lynx.tasm.behavior.utils.LynxUISetter
        public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
            e.j jVar = (e.j) ZeusTransformUtils.preCheckCast(this.a.get(str), e.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar != null) {
                jVar.a(lynxBaseUI, qVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class FallbackShadowNodeSetter<T extends ShadowNode> implements ShadowNodeSetter<T> {
        private final Map<String, e.j> a;

        private FallbackShadowNodeSetter(Class<? extends ShadowNode> cls) {
            this.a = e.b(cls);
        }

        @Override // com.lynx.tasm.behavior.utils.ShadowNodeSetter
        public void a(ShadowNode shadowNode, String str, q qVar) {
            e.j jVar = (e.j) ZeusTransformUtils.preCheckCast(this.a.get(str), e.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar != null) {
                jVar.a(shadowNode, qVar);
            }
        }
    }
}
