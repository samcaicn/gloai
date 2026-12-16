package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.os.Vibrator;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: VibratePhoneMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0094\u0002J\b\u0010\t\u001a\u00020\u0005H\u0014¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/VibratePhoneMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bs, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class VibratePhoneMethod extends com.bytedance.ies.web.jsbridge2.e<Object, Object> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2969a = new a(null);

    public void onTerminate() {
    }

    /* compiled from: VibratePhoneMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/VibratePhoneMethod$Companion;", "", "()V", "VIBRATOR_TIME", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bs$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(obj, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("vibrator");
        if (!ZeusTransformUtils.instanceOf(systemService, Vibrator.class)) {
            systemService = null;
        }
        Vibrator vibrator = (Vibrator) ZeusTransformUtils.preCheckCast(systemService, Vibrator.class, "com.byted.broadcast.lite");
        if (vibrator != null) {
            vibrator.vibrate(50L);
        }
    }
}
