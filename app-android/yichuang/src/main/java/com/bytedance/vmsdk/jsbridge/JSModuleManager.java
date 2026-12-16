package com.bytedance.vmsdk.jsbridge;

import android.content.Context;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JSModuleManager {
    Context mContext;
    Map<String, JSModuleWrapper> mModulesByName;
    private final Map<String, b> wrappers;

    public JSModuleManager(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.wrappers = new HashMap();
        this.mContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void registerModule(String str, Class<? extends JSModule> cls, Object obj) {
        b bVar = new b();
        bVar.a(str);
        bVar.a(cls);
        bVar.a(obj);
        b bVar2 = (b) ZeusTransformUtils.preCheckCast(this.wrappers.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar2 != null) {
            Log.e("VmsdkModuleManager", "Duplicated VmsdkModule For Name: " + str + ", " + bVar2 + " will be override");
        }
        this.wrappers.put(str, bVar);
        Log.v("VmsdkModuleManager", "registered module with name: " + str + " class" + cls);
    }

    public void addModuleParamWrapper(List<b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.size() == 0) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String a = bVar.a();
            b bVar2 = (b) ZeusTransformUtils.preCheckCast(this.wrappers.get(a), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar2 != null) {
                Log.e("VmsdkModuleManager", "Duplicated VmsdkModule For Name: " + a + ", " + bVar2 + " will be override");
            }
            this.wrappers.put(a, bVar);
        }
    }

    private void getModuleExceptionReport(Exception exc) {
        Log.e("VmsdkModuleManager", "get Module failed" + exc);
    }

    public JSModuleWrapper getModule(String str) {
        JSModule jSModule;
        if (str == null) {
            Log.e("VmsdkModuleManager", "getModule failed, name is null");
            return null;
        }
        if (this.mModulesByName == null) {
            this.mModulesByName = new ArrayMap();
        }
        if (this.mModulesByName.get(str) != null) {
            return (JSModuleWrapper) ZeusTransformUtils.preCheckCast(this.mModulesByName.get(str), JSModuleWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.wrappers.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar == null) {
            return null;
        }
        Class<? extends JSModule> b = bVar.b();
        try {
        } catch (IllegalAccessException e) {
            getModuleExceptionReport(e);
        } catch (InstantiationException e2) {
            getModuleExceptionReport(e2);
        } catch (NoSuchMethodException e3) {
            getModuleExceptionReport(e3);
        } catch (InvocationTargetException e4) {
            getModuleExceptionReport(e4);
        } catch (Exception e5) {
            getModuleExceptionReport(e5);
        }
        if (bVar.c() == null) {
            for (Constructor<?> constructor : b.getConstructors()) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (parameterTypes.length == 1 && Context.class.equals(parameterTypes[0])) {
                    jSModule = (JSModule) ZeusTransformUtils.preCheckCast(constructor.newInstance(this.mContext), JSModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    break;
                }
                if (parameterTypes.length == 2 && Context.class.equals(parameterTypes[0]) && Object.class.equals(parameterTypes[1])) {
                    jSModule = (JSModule) ZeusTransformUtils.preCheckCast(constructor.newInstance(this.mContext, null), JSModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    break;
                }
            }
            jSModule = null;
        } else {
            jSModule = (JSModule) ZeusTransformUtils.preCheckCast(b.getConstructor(Context.class, Object.class).newInstance(this.mContext, bVar.c()), JSModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (jSModule == null) {
            Log.v("VmsdkModuleManager", "getModule" + str + "failed");
            return null;
        }
        JSModuleWrapper jSModuleWrapper = new JSModuleWrapper(str, jSModule);
        this.mModulesByName.put(str, jSModuleWrapper);
        return jSModuleWrapper;
    }

    private JSModuleWrapper moduleWrapperForName(String str) {
        return getModule(str);
    }
}
