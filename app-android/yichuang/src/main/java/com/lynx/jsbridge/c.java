package com.lynx.jsbridge;

import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.jsbridge.network.HttpRequest;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.PiperData;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: LynxMethodWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static ArrayMap<Class, Character> a;
    private final Method b;
    private final Class[] c;
    private boolean d = false;
    private String e;

    private static char a(Class cls) {
        char c = c(cls);
        if (c != 0) {
            return c;
        }
        if (cls == Callback.class) {
            return 'X';
        }
        if (cls == Promise.class) {
            return 'P';
        }
        if (cls == ReadableMap.class) {
            return 'M';
        }
        if (cls == ReadableArray.class) {
            return 'A';
        }
        if (cls == com.lynx.react.bridge.a.class) {
            return 'Y';
        }
        if (cls == byte[].class) {
            return 'a';
        }
        if (cls == HttpRequest.class) {
            return 'H';
        }
        throw new RuntimeException("Got unknown param class: " + cls.getSimpleName());
    }

    private static char b(Class cls) {
        char c = c(cls);
        if (c != 0) {
            return c;
        }
        if (cls == Void.TYPE) {
            return 'v';
        }
        if (cls == WritableMap.class) {
            return 'M';
        }
        if (cls == WritableArray.class) {
            return 'A';
        }
        if (cls == byte[].class) {
            return 'a';
        }
        if (cls == PiperData.class) {
            return 'J';
        }
        throw new RuntimeException("Got unknown return class: " + cls.getSimpleName());
    }

    private static char c(Class cls) {
        if (a == null) {
            ArrayMap<Class, Character> arrayMap = new ArrayMap<>();
            a = arrayMap;
            arrayMap.put(Byte.TYPE, 'b');
            a.put(Byte.class, 'B');
            a.put(Short.TYPE, 's');
            a.put(Short.class, 'S');
            a.put(Long.TYPE, 'l');
            a.put(Long.class, 'L');
            a.put(Character.TYPE, 'c');
            a.put(Character.class, 'C');
            a.put(Boolean.TYPE, 'z');
            a.put(Boolean.class, 'Z');
            a.put(Integer.TYPE, 'i');
            a.put(Integer.class, 'I');
            a.put(Double.TYPE, 'd');
            a.put(Double.class, 'D');
            a.put(Float.TYPE, 'f');
            a.put(Float.class, 'F');
            a.put(String.class, 'T');
        }
        if (a.containsKey(cls)) {
            return ((Character) ZeusTransformUtils.preCheckCast(a.get(cls), Character.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).charValue();
        }
        return (char) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Method method) {
        this.b = method;
        method.setAccessible(true);
        this.c = method.getParameterTypes();
    }

    private void b() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.e = a(this.b, this.c);
    }

    public String a() {
        if (!this.d) {
            b();
        }
        return (String) ZeusTransformUtils.preCheckCast(com.lynx.tasm.base.b.a(this.e), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private String a(Method method, Class[] clsArr) {
        StringBuilder sb = new StringBuilder(clsArr.length + 2);
        sb.append(b(method.getReturnType()));
        sb.append('.');
        int i = 0;
        while (i < clsArr.length) {
            Class cls = clsArr[i];
            if (cls == Promise.class) {
                com.lynx.tasm.base.b.a(i == clsArr.length - 1, "Promise must be used as last parameter only");
            }
            sb.append(a(cls));
            i++;
        }
        return sb.toString();
    }
}
