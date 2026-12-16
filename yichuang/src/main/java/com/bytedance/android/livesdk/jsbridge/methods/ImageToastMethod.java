package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ImageToastMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/ImageToastMethod;", "Lcom/bytedance/android/live/browser/jsbridge/base/AbsImageToastMethod;", "Lcom/bytedance/android/live/browser/jsbridge/base/ImageToastParamModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/ImageToastResultModel;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ImageToastMethod extends com.bytedance.android.live.browser.jsbridge.b.d<com.bytedance.android.live.browser.jsbridge.b.n, Object> {
    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((com.bytedance.android.live.browser.jsbridge.b.n) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.browser.jsbridge.b.n.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(com.bytedance.android.live.browser.jsbridge.b.n nVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(nVar, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String a = nVar.a();
        String b = nVar.b();
        if (b == null) {
            b = "";
        }
        String c = nVar.c();
        String str = c != null ? c : "";
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a, CharSequence.class, "com.byted.broadcast.lite"))) {
            au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), b, str);
        } else {
            au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a, b, str);
        }
    }
}
