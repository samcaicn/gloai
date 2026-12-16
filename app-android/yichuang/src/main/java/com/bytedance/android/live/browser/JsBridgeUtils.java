package com.bytedance.android.live.browser;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: JsBridgeUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005J.\u0010\f\u001a\u00020\n2&\u0010\r\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00050\u0004j\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005`\u0006R1\u0010\u0003\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00050\u0004j\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/browser/JsBridgeUtils;", "", "()V", "xBridgeList", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "Lkotlin/collections/ArrayList;", "getXBridgeList", "()Ljava/util/ArrayList;", "addMethod", "", "method", "registerClass", "bridgeList", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.u, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsBridgeUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final JsBridgeUtils f3143a = new JsBridgeUtils();

    /* renamed from: b, reason: collision with root package name */
    private static final ArrayList<Class<? extends Object>> f3144b = new ArrayList<>();

    private JsBridgeUtils() {
    }

    public final ArrayList<Class<? extends Object>> a() {
        return f3144b;
    }

    public final void a(ArrayList<Class<? extends Object>> arrayList) {
        kotlin.jvm.internal.l.d(arrayList, "bridgeList");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Class<? extends Object> cls = (Class) ZeusTransformUtils.preCheckCast(it.next(), Class.class, "com.byted.broadcast.lite");
            ArrayList<Class<? extends Object>> arrayList2 = f3144b;
            if (!arrayList2.contains(cls)) {
                arrayList2.add(cls);
            }
        }
    }

    public final void a(Class<? extends Object> cls) {
        kotlin.jvm.internal.l.d(cls, "method");
        ArrayList<Class<? extends Object>> arrayList = f3144b;
        if (arrayList.contains(cls)) {
            return;
        }
        arrayList.add(cls);
    }
}
