package com.android.ttcjpaysdk.util;

import android.app.Activity;
import android.content.Context;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.ss.android.dypay.api.DyPay;
import com.ss.android.dypay.api.IDyPayResultCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: CJOuterPayUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/android/ttcjpaysdk/util/CJOuterPayUtils;", "", "()V", "startFromTTPay", "", "sdkInfo", "", "hostInfo", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/IH5PayCallback;", "integrated-api_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJOuterPayUtils {
    public static final CJOuterPayUtils INSTANCE = new CJOuterPayUtils();

    private CJOuterPayUtils() {
    }

    public final void startFromTTPay(String sdkInfo, final CJPayHostInfo hostInfo, IH5PayCallback callback) {
        final IH5PayCallback iH5PayCallback = (IH5PayCallback) ZeusTransformUtils.wrapperContextForParams(callback, IH5PayCallback.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject(sdkInfo);
            Context context = null;
            Context context2 = hostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                context = context2;
            }
            new DyPay((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).pay(ak.a(new n[]{t.a(CJOuterPayManager.KEY_TOKEN, jSONObject.optString(CJOuterPayManager.KEY_TOKEN)), t.a(CJOuterPayManager.KEY_VERSION, jSONObject.optString("dypay_version"))}), (IDyPayResultCallback) ZeusTransformUtils.preCheckCast(new IDyPayResultCallback(iH5PayCallback) { // from class: com.android.ttcjpaysdk.util.CJOuterPayUtils$startFromTTPay$$inlined$run$lambda$1
                final /* synthetic */ IH5PayCallback $callback$inlined;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.$callback$inlined = (IH5PayCallback) ZeusTransformUtils.wrapperContextForParams(iH5PayCallback, IH5PayCallback.class, "com.byted.broadcast.lite");
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
                /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onResult(java.util.Map<java.lang.String, java.lang.String> r5) {
                    /*
                        r4 = this;
                        java.lang.Class<java.util.Map> r0 = java.util.Map.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                        java.util.Map r5 = (java.util.Map) r5
                        java.lang.String r0 = "map"
                        kotlin.jvm.internal.l.d(r5, r0)
                        java.lang.String r0 = "resultCode"
                        java.lang.Object r0 = r5.get(r0)
                        java.lang.Class<java.lang.String> r2 = java.lang.String.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
                        java.lang.String r0 = (java.lang.String) r0
                        if (r0 != 0) goto L20
                        goto L41
                    L20:
                        int r2 = r0.hashCode()
                        r3 = 48
                        if (r2 == r3) goto L37
                        r3 = 49
                        if (r2 == r3) goto L2d
                        goto L41
                    L2d:
                        java.lang.String r2 = "1"
                        boolean r0 = r0.equals(r2)
                        if (r0 == 0) goto L41
                        r0 = 4
                        goto L42
                    L37:
                        java.lang.String r2 = "0"
                        boolean r0 = r0.equals(r2)
                        if (r0 == 0) goto L41
                        r0 = 0
                        goto L42
                    L41:
                        r0 = 2
                    L42:
                        java.lang.String r2 = "errorMsg"
                        java.lang.Object r5 = r5.get(r2)
                        java.lang.Class<java.lang.String> r2 = java.lang.String.class
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
                        java.lang.String r5 = (java.lang.String) r5
                        if (r5 == 0) goto L53
                        goto L55
                    L53:
                        java.lang.String r5 = ""
                    L55:
                        com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback r1 = r4.$callback$inlined
                        if (r1 == 0) goto L5c
                        r1.onResult(r0, r5)
                    L5c:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.util.CJOuterPayUtils$startFromTTPay$$inlined$run$lambda$1.onResult(java.util.Map):void");
                }
            }, IDyPayResultCallback.class, "com.byted.broadcast.lite"));
        } catch (ClassNotFoundException | Exception unused) {
        }
    }
}
