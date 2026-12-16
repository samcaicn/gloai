package com.lynx.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.jsbridge.LynxModule;
import com.lynx.jsbridge.LynxModuleWrapper;
import com.lynx.jsbridge.MethodDescriptor;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.lepus.LepusApiActor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* compiled from: LynxLepusModule.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static void a(String str, Object obj, final LepusApiActor lepusApiActor) {
        LynxModuleWrapper a;
        if (ZeusTransformUtils.instanceOf(obj, ReadableMap.class)) {
            ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.preCheckCast(obj, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ReadableMap map = readableMap.getMap("methodDetail", new JavaOnlyMap());
            String string = map.getString("module", null);
            String string2 = map.getString("method", null);
            final String string3 = readableMap.getString("tasmEntryName", null);
            final int i = readableMap.getInt("callbackId", -1);
            if (string == null || (a = LynxEnv.e().c().a(string)) == null) {
                return;
            }
            char c = 1;
            boolean z = str.equals("call") || !(string2 == null || string2.length() == 0);
            Iterator<MethodDescriptor> it = a.getMethodDescriptors().iterator();
            while (it.hasNext()) {
                MethodDescriptor methodDescriptor = (MethodDescriptor) ZeusTransformUtils.preCheckCast(it.next(), MethodDescriptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String name = methodDescriptor.getName();
                if (name != null && !name.isEmpty()) {
                    if (name.equals(str)) {
                        if (z) {
                            try {
                                Method method = methodDescriptor.getMethod();
                                LynxModule module = a.getModule();
                                Object[] objArr = new Object[3];
                                objArr[0] = string2;
                                objArr[c] = map;
                                objArr[2] = new Callback() { // from class: com.lynx.c.a.1
                                    @Override // com.lynx.react.bridge.Callback
                                    public void invoke(Object... objArr2) {
                                        if (objArr2.length > 0) {
                                            ByteBuffer a2 = com.lynx.tasm.a.a.a.a(objArr2[0]);
                                            LepusApiActor lepusApiActor2 = lepusApiActor;
                                            lepusApiActor2.nativeInvokeLepusApiCallback(lepusApiActor2.a, i, string3, a2);
                                        }
                                    }
                                };
                                method.invoke(module, objArr);
                            } catch (Exception e) {
                                e = e;
                            }
                        } else {
                            Method method2 = methodDescriptor.getMethod();
                            LynxModule module2 = a.getModule();
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = map;
                            try {
                                objArr2[1] = new Callback() { // from class: com.lynx.c.a.2
                                    @Override // com.lynx.react.bridge.Callback
                                    public void invoke(Object... objArr3) {
                                        if (objArr3.length > 0) {
                                            ByteBuffer a2 = com.lynx.tasm.a.a.a.a(objArr3[0]);
                                            LepusApiActor lepusApiActor2 = lepusApiActor;
                                            lepusApiActor2.nativeInvokeLepusApiCallback(lepusApiActor2.a, i, string3, a2);
                                        }
                                    }
                                };
                                method2.invoke(module2, objArr2);
                            } catch (Exception e2) {
                                e = e2;
                            }
                            c = 1;
                        }
                        LLog.e("LynxLepusModule", "Lepus Module invokeAsync: " + e.toString());
                        c = 1;
                    }
                    c = 1;
                }
            }
        }
    }

    public static Object a(String str, Object obj) {
        LynxModuleWrapper a;
        if (!ZeusTransformUtils.instanceOf(obj, ReadableMap.class)) {
            return null;
        }
        ReadableMap map = ((ReadableMap) ZeusTransformUtils.preCheckCast(obj, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMap("methodDetail", new JavaOnlyMap());
        String string = map.getString("module", null);
        String string2 = map.getString("method", null);
        if (string == null || (a = LynxEnv.e().c().a(string)) == null) {
            return null;
        }
        boolean z = str.equals("call") || !(string2 == null || string2.length() == 0);
        Iterator<MethodDescriptor> it = a.getMethodDescriptors().iterator();
        while (it.hasNext()) {
            MethodDescriptor methodDescriptor = (MethodDescriptor) ZeusTransformUtils.preCheckCast(it.next(), MethodDescriptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String name = methodDescriptor.getName();
            if (name != null && !name.isEmpty() && name.equals(str)) {
                try {
                    return z ? methodDescriptor.getMethod().invoke(a.getModule(), string2, map) : methodDescriptor.getMethod().invoke(a.getModule(), map);
                } catch (Exception e) {
                    LLog.e("LynxLepusModule", "Lepus Module invokeAsync: " + e.toString());
                }
            }
        }
        return null;
    }
}
