package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.bdcaijing.tfccsmsdk.Tfcc;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.d;
import kotlin.e.k;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: XPayEncryptMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayEncryptMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "()V", "name", "", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayEncryptMethod extends IXPayBaseMethod {
    private final String name = "ttcjpay.encrypt";

    public String getName() {
        return this.name;
    }

    @Override // com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod
    public void callNative(Context context, JSONObject params, ICJPayXBridgeCallback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        l.d(iCJPayXBridgeCallback, "callback");
        final String optString = params.optString("data");
        l.b(optString, "params.optString(\"data\")");
        final String optString2 = params.optString("public_key");
        l.b(optString2, "params.optString(\"public_key\")");
        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable(optString, optString2, iCJPayXBridgeCallback) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayEncryptMethod$callNative$1
            final /* synthetic */ ICJPayXBridgeCallback $callback;
            final /* synthetic */ String $data;
            final /* synthetic */ String $publicKey;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$callback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.$data, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                int[] iArr = new int[1];
                String str2 = this.$data;
                Charset charset = d.b;
                if (str2 == null) {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes = str2.getBytes(charset);
                l.b(bytes, "(this as java.lang.String).getBytes(charset)");
                String encodeToString = Base64.encodeToString(bytes, 2);
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(encodeToString, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                Tfcc tfcc = new Tfcc();
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.$publicKey, CharSequence.class, "com.byted.broadcast.lite"))) {
                    byte[] tfccKey = CJPayBasicUtils.getTfccKey();
                    l.b(tfccKey, "CJPayBasicUtils.getTfccKey()");
                    str = new String(tfccKey, d.b);
                } else {
                    str = this.$publicKey;
                }
                String a2 = tfcc.a(str, encodeToString, iArr);
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                l.b(a2, "encryptedStr");
                String str3 = "";
                String a3 = new k("=").a((CharSequence) ZeusTransformUtils.preCheckCast(n.a(n.a(a2, '+', '-', false, 4, (Object) null), '/', '_', false, 4, (Object) null), CharSequence.class, "com.byted.broadcast.lite"), "");
                Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                int i = 0;
                try {
                    if (iArr[0] != Tfcc.a.VXERR_OK.a()) {
                        i = iArr[0];
                    }
                    map.put("code", Integer.valueOf(i));
                    HashMap hashMap = new HashMap();
                    Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a3, CharSequence.class, "com.byted.broadcast.lite"))) {
                        str3 = a3;
                    }
                    map2.put("value", str3);
                    map.put("data", hashMap);
                    this.$callback.success(map);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }
}
