package com.lynx.tasm.behavior.utils;

import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxPropGroup;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PropsSetterCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static final Map<Class, Map<String, j>> a = new ConcurrentHashMap();
    private static final Map<String, j> b = new ArrayMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class j {
        private static final Object[] e = new Object[1];
        private static final Object[] f = new Object[2];
        private static final Object[] g = new Object[1];
        private static final Object[] h = new Object[2];
        protected final String a;
        protected final String b;
        protected final Method c;
        protected final Integer d;

        public abstract Object a(q qVar);

        private j(LynxProp lynxProp, String str, Method method) {
            LynxProp lynxProp2 = (LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxProp2.name();
            this.b = "__default_type__".equals(lynxProp2.customType()) ? str : lynxProp2.customType();
            this.c = method;
            this.d = null;
        }

        private j(LynxPropGroup lynxPropGroup, String str, Method method, int i) {
            LynxPropGroup lynxPropGroup2 = (LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = lynxPropGroup2.names()[i];
            this.b = "__default_type__".equals(lynxPropGroup2.customType()) ? str : lynxPropGroup2.customType();
            this.c = method;
            this.d = Integer.valueOf(i);
        }

        public void a(ShadowNode shadowNode, q qVar) {
            try {
                Integer num = this.d;
                if (num == null) {
                    Object[] objArr = g;
                    objArr[0] = a(qVar);
                    this.c.invoke(shadowNode, objArr);
                    Arrays.fill(objArr, (Object) null);
                    return;
                }
                Object[] objArr2 = h;
                objArr2[0] = num;
                objArr2[1] = a(qVar);
                this.c.invoke(shadowNode, objArr2);
                Arrays.fill(objArr2, (Object) null);
            } catch (Throwable th) {
                throw new RuntimeException("Error while updating property '" + this.a + "' in shadow node of type: " + shadowNode.m() + ":" + th.getMessage(), th);
            }
        }

        public void a(LynxBaseUI lynxBaseUI, q qVar) {
            try {
                Integer num = this.d;
                if (num == null) {
                    Object[] objArr = e;
                    objArr[0] = a(qVar);
                    this.c.invoke(lynxBaseUI, objArr);
                    Arrays.fill(objArr, (Object) null);
                    return;
                }
                Object[] objArr2 = f;
                objArr2[0] = num;
                objArr2[1] = a(qVar);
                this.c.invoke(lynxBaseUI, objArr2);
                Arrays.fill(objArr2, (Object) null);
            } catch (Throwable th) {
                throw new RuntimeException("Error while updating property '" + this.a + "' in shadow node of type: " + lynxBaseUI.getClass() + ":" + th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class f extends j {
        public f(LynxProp lynxProp, Method method) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "mixed", method);
        }

        public f(LynxPropGroup lynxPropGroup, Method method, int i) {
            super((LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "mixed", method, i);
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return qVar.f(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class h extends j {
        private final int e;

        public h(LynxProp lynxProp, Method method, int i) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method);
            this.e = i;
        }

        public h(LynxPropGroup lynxPropGroup, Method method, int i, int i2) {
            super((LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method, i);
            this.e = i2;
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return Integer.valueOf(qVar.a(this.a, this.e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* renamed from: com.lynx.tasm.behavior.utils.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0163e extends j {
        private final double e;

        public C0163e(LynxProp lynxProp, Method method, double d) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method);
            this.e = d;
        }

        public C0163e(LynxPropGroup lynxPropGroup, Method method, int i, double d) {
            super((LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method, i);
            this.e = d;
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return Double.valueOf(qVar.a(this.a, this.e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends j {
        private final boolean e;

        public b(LynxProp lynxProp, Method method, boolean z) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "boolean", method);
            this.e = z;
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return qVar.a(this.a, this.e) ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class g extends j {
        private final float e;

        public g(LynxProp lynxProp, Method method, float f) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method);
            this.e = f;
        }

        public g(LynxPropGroup lynxPropGroup, Method method, int i, float f) {
            super((LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method, i);
            this.e = f;
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return Float.valueOf(qVar.a(this.a, this.e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends j {
        public a(LynxProp lynxProp, Method method) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "Array", method);
        }

        public a(LynxPropGroup lynxPropGroup, Method method, int i) {
            super((LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "Array", method, i);
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return qVar.d(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class i extends j {
        public i(LynxProp lynxProp, Method method) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "Map", method);
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return qVar.e(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class k extends j {
        public k(LynxProp lynxProp, Method method) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "String", method);
        }

        public k(LynxPropGroup lynxPropGroup, Method method, int i) {
            super((LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "String", method, i);
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            return qVar.c(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c extends j {
        public c(LynxProp lynxProp, Method method) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "boolean", method);
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            if (qVar.b(this.a)) {
                return null;
            }
            return qVar.a(this.a, false) ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PropsSetterCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d extends j {
        public d(LynxProp lynxProp, Method method) {
            super((LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method);
        }

        public d(LynxPropGroup lynxPropGroup, Method method, int i) {
            super((LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "number", method, i);
        }

        @Override // com.lynx.tasm.behavior.utils.e.j
        public Object a(q qVar) {
            if (qVar.b(this.a)) {
                return null;
            }
            return Integer.valueOf(qVar.a(this.a, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, j> a(Class<? extends LynxBaseUI> cls) {
        if (cls == null) {
            return b;
        }
        Map<Class, Map<String, j>> map = a;
        Map<String, j> map2 = (Map) ZeusTransformUtils.preCheckCast(map.get(cls), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 != null) {
            return map2;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.putAll(a(cls == LynxBaseUI.class ? null : cls.getSuperclass()));
        a(cls, arrayMap);
        map.put(cls, arrayMap);
        return arrayMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, j> b(Class<? extends ShadowNode> cls) {
        if (cls == null) {
            return b;
        }
        Map<Class, Map<String, j>> map = a;
        Map<String, j> map2 = (Map) ZeusTransformUtils.preCheckCast(map.get(cls), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 != null) {
            return map2;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.putAll(b(cls == ShadowNode.class ? null : cls.getSuperclass()));
        b(cls, arrayMap);
        map.put(cls, arrayMap);
        return arrayMap;
    }

    private static j a(LynxProp lynxProp, Method method, Class<?> cls) {
        LynxProp lynxProp2 = (LynxProp) ZeusTransformUtils.wrapperContextForParams(lynxProp, LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cls == com.lynx.react.bridge.a.class) {
            return new f(lynxProp2, method);
        }
        if (cls == Boolean.TYPE) {
            return new b(lynxProp2, method, lynxProp2.defaultBoolean());
        }
        if (cls == Integer.TYPE) {
            return new h(lynxProp2, method, lynxProp2.defaultInt());
        }
        if (cls == Float.TYPE) {
            return new g(lynxProp2, method, lynxProp2.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new C0163e(lynxProp2, method, lynxProp2.defaultDouble());
        }
        if (cls == String.class) {
            return new k(lynxProp2, method);
        }
        if (cls == Boolean.class) {
            return new c(lynxProp2, method);
        }
        if (cls == Integer.class) {
            return new d(lynxProp2, method);
        }
        if (cls == ReadableArray.class) {
            return new a(lynxProp2, method);
        }
        if (cls == ReadableMap.class) {
            return new i(lynxProp2, method);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    private static void a(LynxPropGroup lynxPropGroup, Method method, Class<?> cls, Map<String, j> map) {
        LynxPropGroup lynxPropGroup2 = (LynxPropGroup) ZeusTransformUtils.wrapperContextForParams(lynxPropGroup, LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String[] names = lynxPropGroup2.names();
        int i2 = 0;
        if (cls == com.lynx.react.bridge.a.class) {
            while (i2 < names.length) {
                map2.put(names[i2], new f(lynxPropGroup2, method, i2));
                i2++;
            }
            return;
        }
        if (cls == Integer.TYPE) {
            while (i2 < names.length) {
                map2.put(names[i2], new h(lynxPropGroup2, method, i2, lynxPropGroup2.defaultInt()));
                i2++;
            }
            return;
        }
        if (cls == Float.TYPE) {
            while (i2 < names.length) {
                map2.put(names[i2], new g(lynxPropGroup2, method, i2, lynxPropGroup2.defaultFloat()));
                i2++;
            }
            return;
        }
        if (cls == Double.TYPE) {
            for (int i3 = 0; i3 < names.length; i3++) {
                map2.put(names[i3], new C0163e(lynxPropGroup2, method, i3, lynxPropGroup2.defaultDouble()));
            }
            return;
        }
        if (cls == Integer.class) {
            while (i2 < names.length) {
                map2.put(names[i2], new d(lynxPropGroup2, method, i2));
                i2++;
            }
            return;
        }
        if (cls == String.class) {
            while (i2 < names.length) {
                map2.put(names[i2], new k(lynxPropGroup2, method, i2));
                i2++;
            }
        } else {
            if (cls == ReadableArray.class) {
                while (i2 < names.length) {
                    map2.put(names[i2], new a(lynxPropGroup2, method, i2));
                    i2++;
                }
                return;
            }
            throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
        }
    }

    private static void a(Class<? extends LynxBaseUI> cls, Map<String, j> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (Method method : cls.getDeclaredMethods()) {
            LynxProp lynxProp = (LynxProp) ZeusTransformUtils.preCheckCast(method.getAnnotation(LynxProp.class), LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxProp != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                map2.put(lynxProp.name(), a(lynxProp, method, parameterTypes[0]));
            }
            LynxPropGroup lynxPropGroup = (LynxPropGroup) ZeusTransformUtils.preCheckCast(method.getAnnotation(LynxPropGroup.class), LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxPropGroup != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 2) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[0] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                a(lynxPropGroup, method, parameterTypes2[1], map2);
            }
        }
    }

    private static void b(Class<? extends ShadowNode> cls, Map<String, j> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (Method method : cls.getDeclaredMethods()) {
            LynxProp lynxProp = (LynxProp) ZeusTransformUtils.preCheckCast(method.getAnnotation(LynxProp.class), LynxProp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxProp != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                map2.put(lynxProp.name(), a(lynxProp, method, parameterTypes[0]));
            }
            LynxPropGroup lynxPropGroup = (LynxPropGroup) ZeusTransformUtils.preCheckCast(method.getAnnotation(LynxPropGroup.class), LynxPropGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxPropGroup != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 2) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[0] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                a(lynxPropGroup, method, parameterTypes2[1], map2);
            }
        }
    }
}
