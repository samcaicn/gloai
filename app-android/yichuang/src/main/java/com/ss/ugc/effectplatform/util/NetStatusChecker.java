package com.ss.ugc.effectplatform.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* compiled from: NetStatusChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0003¨\u0006\b"}, d2 = {"Lcom/ss/ugc/effectplatform/util/NetStatusChecker;", "", "()V", "isNetConnected", "", "context", "isNetworkConnected", "Landroid/content/Context;", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class NetStatusChecker {
    public static final NetStatusChecker a = new NetStatusChecker();

    private NetStatusChecker() {
    }

    public final boolean a(Object obj) {
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, Context.class)) {
            return false;
        }
        return a((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite"));
    }

    private final boolean a(Context context) {
        try {
            Object systemService = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("connectivity");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(systemService, ConnectivityManager.class, "com.byted.broadcast.lite");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo networkInfo = NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(networkInfo, "networkInfo");
            return networkInfo.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }
}
