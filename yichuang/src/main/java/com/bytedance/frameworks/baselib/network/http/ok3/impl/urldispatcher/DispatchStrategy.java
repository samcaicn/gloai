package com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class DispatchStrategy {
    private static final String TAG = "DispatchStrategy";
    private DispatchStrategyType mDispatchStrategyType;

    /* renamed from: com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$urldispatcher$DispatchStrategy$DispatchStrategyType;

        static {
            int[] iArr = new int[DispatchStrategyType.values().length];
            $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$urldispatcher$DispatchStrategy$DispatchStrategyType = iArr;
            try {
                iArr[DispatchStrategyType.STATIC_DISPATCH_STRATEGY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum DispatchStrategyType {
        UNKNOWN_DISPATCH_STRATEGY,
        STATIC_DISPATCH_STRATEGY,
        WRR_DISPATCH_STRATEGY,
        CONSERVATIVE_DISPATCH_STRATEGY,
        OPTIMIZED_DISPATCH_STRATEGY,
        ROUTE_SELECTION_DISPATCH_STRATEGY,
        DISPATCH_STRATEGY_SUPPORTED_LAST;

        public static DispatchStrategyType valueOf(String str) {
            return (DispatchStrategyType) ZeusTransformUtils.preCheckCast(Enum.valueOf(DispatchStrategyType.class, str), DispatchStrategyType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public DispatchStrategy(DispatchStrategyType dispatchStrategyType) {
        this.mDispatchStrategyType = dispatchStrategyType;
    }

    public static DispatchStrategy factory(DispatchStrategyType dispatchStrategyType, JSONObject jSONObject, String str, long j, int i) {
        if (AnonymousClass1.$SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$urldispatcher$DispatchStrategy$DispatchStrategyType[dispatchStrategyType.ordinal()] == 1) {
            return new StaticDispatchStrategy(jSONObject);
        }
        Logger.d(TAG, "dispatch strategy " + dispatchStrategyType + " is not supported;");
        return null;
    }

    public DispatchStrategyType getDispatchStrategyType() {
        return this.mDispatchStrategyType;
    }

    public abstract String getTargetUrl(Uri uri);

    public abstract boolean needRequestResultFeedback();

    public abstract void notifyRequestResult(String str, boolean z, int i);
}
