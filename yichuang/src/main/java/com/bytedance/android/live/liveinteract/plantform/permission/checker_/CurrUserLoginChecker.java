package com.bytedance.android.live.liveinteract.plantform.permission.checker_;

import android.content.Context;
import android.util.Log;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.plantform.permission.Checker;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CurrUserLoginChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/CurrUserLoginChecker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "()V", "consumer", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "check", "", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "checkCurrUserLogin", "loginAndContinue", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CurrUserLoginChecker implements Checker<LinkCheckResult> {
    private Consumer<LinkCheckResult> a;

    public static final /* synthetic */ Consumer a(CurrUserLoginChecker currUserLoginChecker) {
        Consumer<LinkCheckResult> consumer = currUserLoginChecker.a;
        if (consumer == null) {
            l.c("consumer");
        }
        return consumer;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Checker
    public void a(LinkCheckPermissionParams linkCheckPermissionParams, Consumer<LinkCheckResult> consumer) {
        Consumer<LinkCheckResult> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        l.d(linkCheckPermissionParams, "params");
        l.d(consumer2, "consumer");
        this.a = consumer2;
        a(linkCheckPermissionParams);
    }

    private final void a(LinkCheckPermissionParams linkCheckPermissionParams) {
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            Log.i("linkCheck", "checkCurrUserLogin success");
            Consumer<LinkCheckResult> consumer = this.a;
            if (consumer == null) {
                l.c("consumer");
            }
            Consumer.a.a(consumer, linkCheckPermissionParams, null, 2, null);
            return;
        }
        b(linkCheckPermissionParams);
    }

    private final void b(LinkCheckPermissionParams linkCheckPermissionParams) {
        ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_login_tip, "string", "ttlive_live_interact_login_tip"))).setSource(IHostPlugin.ENTER_FROM_LINKMIC_TYPE).setFromType(0).build()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new a(linkCheckPermissionParams), Observer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: CurrUserLoginChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/permission/checker/CurrUserLoginChecker$loginAndContinue$1", "Lcom/bytedance/android/livesdk/user/LiveEmptyObserver;", "Lcom/bytedance/android/live/base/model/user/IUser;", "onError", "", "e", "", "onSuccess", "t", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends g<h> {
        final /* synthetic */ LinkCheckPermissionParams b;

        a(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        public /* synthetic */ void onSuccess(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        public void a(h hVar) {
            h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
            l.d(hVar2, "t");
            super.onSuccess(hVar2);
            Log.i("linkCheck", "checkCurrUserLogin success");
            Consumer.a.a(CurrUserLoginChecker.a(CurrUserLoginChecker.this), this.b, null, 2, null);
        }

        public void onError(Throwable e) {
            l.d(e, "e");
            super.onError(e);
            Log.i("linkCheck", "checkCurrUserLogin failure");
            CurrUserLoginChecker.a(CurrUserLoginChecker.this).onFailure(new BaseCheckException(this.b.getD(), this.b.getC(), BaseCheckException.a.Login, "login failed, message: " + e.getMessage(), e));
        }
    }
}
