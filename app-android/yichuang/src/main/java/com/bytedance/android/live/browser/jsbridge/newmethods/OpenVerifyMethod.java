package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.event.OpenVerifyEvent;
import com.bytedance.android.live.browser.jsbridge.event.OpenVerifyResultEvent;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: OpenVerifyMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0094\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenVerifyMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.aw, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OpenVerifyMethod extends com.bytedance.ies.web.jsbridge2.e<Object, Object> {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f2908a;

    /* compiled from: OpenVerifyMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/OpenVerifyResultEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.aw$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<OpenVerifyResultEvent> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.g f2909a;

        a(com.bytedance.ies.web.jsbridge2.g gVar) {
            this.f2909a = gVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((OpenVerifyResultEvent) ZeusTransformUtils.preCheckCast(obj, OpenVerifyResultEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(OpenVerifyResultEvent openVerifyResultEvent) {
            com.bytedance.ies.web.jsbridge2.g gVar = this.f2909a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", openVerifyResultEvent.getCode());
            gVar.a("H5_signStatus", jSONObject);
        }
    }

    public void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(obj, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            finishWithFailure();
            return;
        }
        ZeusTransformUtils.startActivity(activity, ((IHostVerify) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostVerify.class), IHostVerify.class, "com.byted.broadcast.lite")).getVerifyActivityIntent((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite");
        this.f2908a = com.bytedance.android.livesdk.ak.a.a().a(OpenVerifyResultEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(gVar), Consumer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.ak.a.a().a(OpenVerifyEvent.class);
    }

    public void onTerminate() {
        Disposable disposable = this.f2908a;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
