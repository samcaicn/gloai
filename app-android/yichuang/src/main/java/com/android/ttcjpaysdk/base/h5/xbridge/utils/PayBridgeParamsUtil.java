package com.android.ttcjpaysdk.base.h5.xbridge.utils;

import com.bytedance.ies.xbridge.i;
import com.bytedance.ies.xbridge.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PayBridgeParamsUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/utils/PayBridgeParamsUtil;", "", "()V", "convertReadableMapToJson", "Lorg/json/JSONObject;", "params", "Lcom/bytedance/ies/xbridge/XReadableMap;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PayBridgeParamsUtil {
    public static final PayBridgeParamsUtil INSTANCE = new PayBridgeParamsUtil();

    private PayBridgeParamsUtil() {
    }

    public final JSONObject convertReadableMapToJson(n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        l.d(nVar2, "params");
        try {
            return new JSONObject(i.a(nVar2));
        } catch (Exception unused) {
            return new JSONObject();
        }
    }
}
