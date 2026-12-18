package com.lynx.jsbridge;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.n;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxModuleManager {
    Map<String, LynxModuleWrapper> a;
    Context b;
    private final Map<String, d> c;
    private long d;
    private boolean e;
    private boolean f;

    private native boolean nativeRetainJniObject(long j);

    public LynxModuleManager(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new HashMap();
        this.d = 0L;
        this.e = false;
        this.f = false;
        this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(String str, Class<? extends LynxModule> cls, Object obj) {
        d dVar = new d();
        dVar.a(str);
        dVar.a(cls);
        dVar.a(obj);
        d dVar2 = (d) ZeusTransformUtils.preCheckCast(this.c.get(str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar2 != null) {
            LLog.e("LynxModuleManager", "Duplicated LynxModule For Name: " + str + ", " + dVar2 + " will be override");
        }
        this.c.put(str, dVar);
        LLog.a("LynxModuleManager", "registered module with name: " + str + " class" + cls);
    }

    public void a(List<d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.size() == 0) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String a = dVar.a();
            d dVar2 = (d) ZeusTransformUtils.preCheckCast(this.c.get(a), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar2 != null) {
                LLog.e("LynxModuleManager", "Duplicated LynxModule For Name: " + a + ", " + dVar2 + " will be override");
            }
            this.c.put(a, dVar);
        }
    }

    private void a(Exception exc) {
        LLog.e("LynxModuleManager", "get Module failed" + exc);
    }

    public LynxModuleWrapper a(String str) {
        LynxModule lynxModule;
        if (str == null) {
            LLog.e("LynxModuleManager", "getModule failed, name is null");
            return null;
        }
        if (this.a == null) {
            this.a = new ArrayMap();
        }
        if (this.a.get(str) != null) {
            return (LynxModuleWrapper) ZeusTransformUtils.preCheckCast(this.a.get(str), LynxModuleWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(this.c.get(str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar == null) {
            return null;
        }
        Class<? extends LynxModule> b = dVar.b();
        try {
        } catch (IllegalAccessException e) {
            a(e);
        } catch (InstantiationException e2) {
            a(e2);
        } catch (NoSuchMethodException e3) {
            a(e3);
        } catch (InvocationTargetException e4) {
            a(e4);
        } catch (Exception e5) {
            a(e5);
        }
        if (LynxContextModule.class.isAssignableFrom(b)) {
            if (!ZeusTransformUtils.instanceOf(this.b, j.class)) {
                throw new Exception(b.getCanonicalName() + " must be created with LynxContext");
            }
            if (dVar.c() == null) {
                for (Constructor<?> constructor : b.getConstructors()) {
                    Class<?>[] parameterTypes = constructor.getParameterTypes();
                    if (parameterTypes.length == 1 && j.class.equals(parameterTypes[0])) {
                        lynxModule = (LynxModule) ZeusTransformUtils.preCheckCast(constructor.newInstance((j) ZeusTransformUtils.preCheckCast(this.b, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), LynxModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        break;
                    }
                    if (parameterTypes.length == 2 && j.class.equals(parameterTypes[0]) && Object.class.equals(parameterTypes[1])) {
                        lynxModule = (LynxModule) ZeusTransformUtils.preCheckCast(constructor.newInstance((j) ZeusTransformUtils.preCheckCast(this.b, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null), LynxModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        break;
                    }
                }
                lynxModule = null;
            } else {
                lynxModule = (LynxModule) ZeusTransformUtils.preCheckCast(b.getConstructor(j.class, Object.class).newInstance((j) ZeusTransformUtils.preCheckCast(this.b, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dVar.c()), LynxModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        } else if (dVar.c() == null) {
            for (Constructor<?> constructor2 : b.getConstructors()) {
                Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
                if (parameterTypes2.length == 1 && Context.class.equals(parameterTypes2[0])) {
                    lynxModule = (LynxModule) ZeusTransformUtils.preCheckCast(constructor2.newInstance(this.b), LynxModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    break;
                }
                if (parameterTypes2.length == 2 && Context.class.equals(parameterTypes2[0]) && Object.class.equals(parameterTypes2[1])) {
                    lynxModule = (LynxModule) ZeusTransformUtils.preCheckCast(constructor2.newInstance(this.b, null), LynxModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    break;
                }
            }
            lynxModule = null;
        } else {
            lynxModule = (LynxModule) ZeusTransformUtils.preCheckCast(b.getConstructor(Context.class, Object.class).newInstance(this.b, dVar.c()), LynxModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (lynxModule == null) {
            LLog.a("LynxModuleManager", "getModule" + str + "failed");
            return null;
        }
        LynxModuleWrapper lynxModuleWrapper = new LynxModuleWrapper(str, lynxModule);
        this.a.put(str, lynxModuleWrapper);
        return lynxModuleWrapper;
    }

    public void a() {
        this.e = true;
    }

    public void b() {
        if (nativeRetainJniObject(this.d)) {
            return;
        }
        LLog.e("LynxModuleManager", "LynxModuleManager try to retainJniObject failed");
        destroy();
    }

    private LynxModuleWrapper moduleWrapperForName(String str) {
        LynxModuleWrapper a = a(str);
        return a == null ? LynxEnv.e().c().a(str) : a;
    }

    private void setNativePtr(long j) {
        this.d = j;
    }

    public void destroy() {
        if (this.f) {
            return;
        }
        this.f = true;
        Map<String, LynxModuleWrapper> map = this.a;
        if (map != null) {
            Iterator<LynxModuleWrapper> it = map.values().iterator();
            while (it.hasNext()) {
                ((LynxModuleWrapper) ZeusTransformUtils.preCheckCast(it.next(), LynxModuleWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
        }
        if (this.e) {
            k.a(new Runnable() { // from class: com.lynx.jsbridge.LynxModuleManager.1
                @Override // java.lang.Runnable
                public void run() {
                    n f;
                    if (LynxModuleManager.this.b != null && ZeusTransformUtils.instanceOf(LynxModuleManager.this.b, j.class) && (f = ((j) ZeusTransformUtils.preCheckCast(LynxModuleManager.this.b, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f()) != null) {
                        LLog.c("LynxModuleManager", "lynx invoke onLynxViewAndJSRuntimeDestroy");
                        glide.h();
                    }
                    LynxModuleManager.this.b = ZeusTransformUtils.wrapperContext((Object) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
            });
        }
        this.d = 0L;
        this.a = null;
        this.c.clear();
    }
}
