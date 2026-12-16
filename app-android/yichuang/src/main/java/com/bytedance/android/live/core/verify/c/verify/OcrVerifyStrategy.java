package com.bytedance.android.live.core.verify.c.verify;

import android.content.Context;
import com.bytedance.android.live.core.verify.b.c;
import com.bytedance.android.live.core.verify.b.d;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.b;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: OcrVerifyStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/core/verify/strategy/verify/OcrVerifyStrategy;", "Lcom/bytedance/android/live/core/verify/strategy/IVerifyStrategy;", "()V", "startVerify", "", "verifyParam", "Lcom/bytedance/android/live/core/verify/model/VerifyParam;", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.verify.c.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OcrVerifyStrategy implements com.bytedance.android.live.core.verify.c.a {
    @Override // com.bytedance.android.live.core.verify.c.a
    public void a(d dVar) {
        IHostOCRApiProxy.OCRProxyCallback f;
        if (ZeusTransformUtils.instanceOf(dVar, c.class) && (f = ((c) ZeusTransformUtils.preCheckCast(dVar, c.class, "com.byted.broadcast.lite")).f()) != null) {
            IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ZeusTransformUtils.preCheckCast(e.a(IHostOCRApiProxy.class), IHostOCRApiProxy.class, "com.byted.broadcast.lite");
            b bVar = (b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite");
            IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
            if (iHostOCRApiProxy == null || bVar == null || iHostContext == null || !bVar.user().d()) {
                if (f == null) {
                    l.a();
                }
                f.onDetectOCRFinish(-10000, -10000, "error_ocr_system", (JSONObject) null);
                return;
            }
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String a2 = ((c) ZeusTransformUtils.preCheckCast(dVar, c.class, "com.byted.broadcast.lite")).a();
            l.b(a2, "verifyParam.scene");
            map.put("scene", a2);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String c2 = ((c) ZeusTransformUtils.preCheckCast(dVar, c.class, "com.byted.broadcast.lite")).c();
            l.b(c2, "verifyParam.mode");
            map2.put("mode", c2);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String b2 = ((c) ZeusTransformUtils.preCheckCast(dVar, c.class, "com.byted.broadcast.lite")).b();
            l.b(b2, "verifyParam.ticket");
            map3.put("ticket", b2);
            iHostOCRApiProxy.setUsrInfo(hashMap);
            iHostOCRApiProxy.doOCRDetect((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((c) ZeusTransformUtils.preCheckCast(dVar, c.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((c) ZeusTransformUtils.preCheckCast(dVar, c.class, "com.byted.broadcast.lite")).d(), ((c) ZeusTransformUtils.preCheckCast(dVar, c.class, "com.byted.broadcast.lite")).e(), (IHostOCRApiProxy.OCRProxyCallback) ZeusTransformUtils.preCheckCast(new a(hashMap, dVar), IHostOCRApiProxy.OCRProxyCallback.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: OcrVerifyStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u000e\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tH\n¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"<anonymous>", "", "errCode", "", "server", "errMsg", "", "kotlin.jvm.PlatformType", "obj", "Lorg/json/JSONObject;", "onDetectOCRFinish", "com/bytedance/android/live/core/verify/strategy/verify/OcrVerifyStrategy$startVerify$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.verify.c.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements IHostOCRApiProxy.OCRProxyCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f3735a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f3736b;

        a(HashMap hashMap, d dVar) {
            this.f3735a = hashMap;
            this.f3736b = dVar;
        }

        public final void onDetectOCRFinish(int i, int i2, String str, JSONObject jSONObject) {
            ((c) ZeusTransformUtils.preCheckCast(this.f3736b, c.class, "com.byted.broadcast.lite")).f().onDetectOCRFinish(i, i2, str, jSONObject);
        }
    }
}
