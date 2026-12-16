package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.jsbridge.event.ZhimaVerifyParams;
import com.bytedance.android.live.browser.jsbridge.event.ZhimaVerifyResultEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ZhimaMethod.kt */
@Deprecated(message = "using for ppx")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0094\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ZhimaMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/live/browser/jsbridge/event/ZhimaVerifyParams;", "", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onResult", "succeed", "", "onTerminate", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bw, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ZhimaMethod extends com.bytedance.ies.web.jsbridge2.e<ZhimaVerifyParams, kotlin.ab> {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f2973a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ZhimaMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/ZhimaVerifyResultEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bw$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<ZhimaVerifyResultEvent> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ZhimaVerifyResultEvent) ZeusTransformUtils.preCheckCast(obj, ZhimaVerifyResultEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(ZhimaVerifyResultEvent zhimaVerifyResultEvent) {
            ZhimaMethod.this.a(zhimaVerifyResultEvent.getSucceed());
            if (zhimaVerifyResultEvent.getSucceed()) {
                ZhimaMethod.this.finishWithSuccess();
            } else {
                ZhimaMethod.this.finishWithFailure();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ZhimaMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bw$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ZhimaMethod.this.a(false);
            ZhimaMethod.this.finishWithFailure();
        }
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((ZhimaVerifyParams) ZeusTransformUtils.preCheckCast(obj, ZhimaVerifyParams.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(ZhimaVerifyParams zhimaVerifyParams, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(zhimaVerifyParams, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(zhimaVerifyParams.getF2622b(), CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0)) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(zhimaVerifyParams.getF2621a(), CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || charSequence2.length() == 0)) {
                CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(zhimaVerifyParams.getF2623c(), CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence3 == null || charSequence3.length() == 0)) {
                    this.f2973a = com.bytedance.android.livesdk.ak.a.a().a(ZhimaVerifyResultEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
                    com.bytedance.android.livesdk.ak.a.a().a(zhimaVerifyParams);
                    return;
                }
            }
        }
        finishWithFailure();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        com.bytedance.ies.web.jsbridge2.g callContext = getCallContext();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", z ? 1 : 0);
        callContext.a("H5_zmCertStatus", jSONObject);
    }

    public void onTerminate() {
        Disposable disposable = this.f2973a;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
