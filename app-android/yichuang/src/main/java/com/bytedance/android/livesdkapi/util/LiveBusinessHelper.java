package com.bytedance.android.livesdkapi.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: LiveBusinessHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\u0007\u001a\u00020\bJ&\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdkapi/util/LiveBusinessHelper;", "", "()V", "smallVideoMethodObj", "addSmallVideoMethodObj", "", "obj", "isCanOpenHostProfilePage", "", "openUserProfilePage", "userId", "", "bundle", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveBusinessHelper {
    public static final LiveBusinessHelper INSTANCE = new LiveBusinessHelper();
    private static Object smallVideoMethodObj;

    private LiveBusinessHelper() {
    }

    public final void addSmallVideoMethodObj(Object obj) {
        smallVideoMethodObj = obj;
    }

    public final boolean isCanOpenHostProfilePage() {
        Object obj = smallVideoMethodObj;
        if (obj != null) {
            try {
                o.a aVar = o.a;
                Object callMethod = JavaCalls.callMethod(obj, "isCanOpenHostProfilePage", new Object[0]);
                l.b(callMethod, "JavaCalls.callMethod<Boo…sCanOpenHostProfilePage\")");
                return ((Boolean) ZeusTransformUtils.preCheckCast(callMethod, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.g(o.f(p.a(th)));
            }
        }
        return false;
    }

    public final void openUserProfilePage(String userId, Map<String, String> bundle) {
        Object f;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(bundle, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object obj = smallVideoMethodObj;
        if (obj != null) {
            try {
                o.a aVar = o.a;
                f = o.f(JavaCalls.callMethod(obj, "openUserProfilePage", userId, map));
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            o.g(f);
        }
    }
}
