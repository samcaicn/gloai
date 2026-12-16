package com.lynx.tasm.navigator;

import android.text.TextUtils;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Stack;
import java.util.WeakHashMap;

/* compiled from: LynxNavigator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static c c = new c();

    /* renamed from: d, reason: collision with root package name */
    private f f62d;
    private Stack<a> a = new Stack<>();
    private Map<b, a> b = new WeakHashMap();

    /* renamed from: e, reason: collision with root package name */
    private int f63e = Integer.MAX_VALUE;

    private c() {
    }

    public static c a() {
        return c;
    }

    public void a(String str, Map<String, Object> map) {
        a c2;
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f fVar = this.f62d;
        if ((fVar == null || !fVar.a(str, map2)) && (c2 = c()) != null) {
            c2.a(str, map2);
        }
    }

    public void b(String str, Map<String, Object> map) {
        a c2;
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || (c2 = c()) == null) {
            return;
        }
        c2.b(str, map2);
    }

    public void b() {
        a c2 = c();
        if (c2 != null) {
            c2.a();
        }
    }

    public void a(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
        a c2 = c();
        if (c2 != null) {
            c2.a(readableMap2);
        }
    }

    public a c() {
        Stack<a> stack = this.a;
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        return (a) ZeusTransformUtils.preCheckCast(this.a.peek(), a.class, "com.byted.broadcast.lite");
    }
}
