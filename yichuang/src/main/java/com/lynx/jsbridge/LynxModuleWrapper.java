package com.lynx.jsbridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxModuleWrapper {
    private final LynxModule a;
    private final ArrayList<MethodDescriptor> b = new ArrayList<>();
    private final ArrayList<AttributeDescriptor> c = new ArrayList<>();
    private final String d;

    public LynxModuleWrapper(String str, LynxModule lynxModule) {
        this.d = str;
        this.a = lynxModule;
    }

    public LynxModule getModule() {
        return this.a;
    }

    public String getName() {
        return this.d;
    }

    private void b() {
        HashSet hashSet = new HashSet();
        for (Method method : this.a.getClass().getDeclaredMethods()) {
            if (((LynxMethod) ZeusTransformUtils.preCheckCast(method.getAnnotation(LynxMethod.class), LynxMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                String name = method.getName();
                if (hashSet.contains(name)) {
                    throw new IllegalArgumentException("Java Module " + getName() + " method name already registered: " + name);
                }
                hashSet.add(name);
                MethodDescriptor methodDescriptor = new MethodDescriptor();
                c cVar = new c(method);
                methodDescriptor.c = name;
                methodDescriptor.b = cVar.a();
                methodDescriptor.a = method;
                this.b.add(methodDescriptor);
            }
        }
    }

    private void c() {
        HashSet hashSet = new HashSet();
        for (Field field : this.a.getClass().getDeclaredFields()) {
            if (((LynxAttribute) ZeusTransformUtils.preCheckCast(field.getAnnotation(LynxAttribute.class), LynxAttribute.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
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
                    LLog.e("LynxModuleWrapper", e.toString());
                }
                this.c.add(attributeDescriptor);
            }
        }
    }

    public Collection<MethodDescriptor> getMethodDescriptors() {
        if (this.b.isEmpty()) {
            try {
                b();
            } catch (RuntimeException e) {
                LLog.e("LynxModuleWrapper", e.toString());
            }
        }
        return this.b;
    }

    public Collection<AttributeDescriptor> getAttributeDescriptor() {
        if (this.c.isEmpty()) {
            try {
                c();
            } catch (RuntimeException e) {
                LLog.e("LynxModuleWrapper", e.toString());
            }
        }
        return this.c;
    }

    public void a() {
        LynxModule lynxModule = this.a;
        if (lynxModule != null) {
            lynxModule.destroy();
        }
    }
}
