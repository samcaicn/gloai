package com.bytedance.vmsdk.jsbridge;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JSModuleWrapper {
    private final JSModule a;
    private final ArrayList<MethodDescriptor> b = new ArrayList<>();
    private final ArrayList<AttributeDescriptor> c = new ArrayList<>();
    private final String d;

    public JSModuleWrapper(String str, JSModule jSModule) {
        this.d = str;
        this.a = jSModule;
    }

    public JSModule getModule() {
        return this.a;
    }

    public String getName() {
        return this.d;
    }

    private void a() {
        HashSet hashSet = new HashSet();
        for (Method method : this.a.getClass().getDeclaredMethods()) {
            if (((JSMethod) ZeusTransformUtils.preCheckCast(method.getAnnotation(JSMethod.class), JSMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                String name = method.getName();
                if (hashSet.contains(name)) {
                    throw new IllegalArgumentException("Java Module " + getName() + " method name already registered: " + name);
                }
                hashSet.add(name);
                MethodDescriptor methodDescriptor = new MethodDescriptor();
                a aVar = new a(method);
                methodDescriptor.c = name;
                methodDescriptor.b = aVar.a();
                methodDescriptor.a = method;
                this.b.add(methodDescriptor);
            }
        }
    }

    private void b() {
        HashSet hashSet = new HashSet();
        for (Field field : this.a.getClass().getDeclaredFields()) {
            if (((JSAttribute) ZeusTransformUtils.preCheckCast(field.getAnnotation(JSAttribute.class), JSAttribute.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                String name = field.getName();
                if (hashSet.contains(name)) {
                    throw new IllegalArgumentException("Java Module " + getName() + " attribute name already registered: " + name);
                }
                hashSet.add(name);
                AttributeDescriptor attributeDescriptor = new AttributeDescriptor();
                attributeDescriptor.a = name;
                attributeDescriptor.b = new JavaOnlyArray();
                try {
                    attributeDescriptor.b.add(field.get(this.a));
                } catch (IllegalAccessException e) {
                    Log.e("VmsdkModuleWrapper", e.toString());
                }
                this.c.add(attributeDescriptor);
            }
        }
    }

    public Collection<MethodDescriptor> getMethodDescriptors() {
        if (this.b.isEmpty()) {
            try {
                a();
            } catch (RuntimeException e) {
                Log.e("VmsdkModuleWrapper", e.toString());
            }
        }
        return this.b;
    }

    public Collection<AttributeDescriptor> getAttributeDescriptor() {
        if (this.c.isEmpty()) {
            try {
                b();
            } catch (RuntimeException e) {
                Log.e("VmsdkModuleWrapper", e.toString());
            }
        }
        return this.c;
    }
}
