package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.base.AbsCanIUseMethod;
import com.bytedance.android.live.browser.jsbridge.base.CanIUseParamModel;
import com.bytedance.android.live.browser.jsbridge.base.CanIUseResultModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CanIUseMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002J\b\u0010\f\u001a\u00020\bH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/CanIUseMethod;", "Lcom/bytedance/android/live/browser/jsbridge/base/AbsCanIUseMethod;", "Lcom/bytedance/android/live/browser/jsbridge/base/CanIUseParamModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/CanIUseResultModel;", "jsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "(Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CanIUseMethod extends AbsCanIUseMethod<CanIUseParamModel, CanIUseResultModel> {

    /* renamed from: a, reason: collision with root package name */
    private final IJsBridgeManager f3007a;

    @Override // com.bytedance.android.live.browser.jsbridge.base.AbsCanIUseMethod
    public void onTerminate() {
    }

    public CanIUseMethod(IJsBridgeManager iJsBridgeManager) {
        this.f3007a = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((CanIUseParamModel) ZeusTransformUtils.preCheckCast(obj, CanIUseParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(CanIUseParamModel canIUseParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        List<String> e;
        kotlin.jvm.internal.l.d(canIUseParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String f2531a = canIUseParamModel.getF2531a();
        CanIUseResultModel canIUseResultModel = new CanIUseResultModel();
        IJsBridgeManager iJsBridgeManager = this.f3007a;
        canIUseResultModel.a((Number) ZeusTransformUtils.preCheckCast((iJsBridgeManager == null || (e = iJsBridgeManager.e()) == null || !kotlin.collections.s.a((Iterable) ZeusTransformUtils.preCheckCast(e, Iterable.class, "com.byted.broadcast.lite"), f2531a)) ? 0 : 1, Number.class, "com.byted.broadcast.lite"));
        canIUseResultModel.a(CanIUseResultModel.a.Success);
        finishWithResult(canIUseResultModel);
    }
}
