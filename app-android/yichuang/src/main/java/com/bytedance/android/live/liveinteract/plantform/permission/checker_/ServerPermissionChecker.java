package com.bytedance.android.live.liveinteract.plantform.permission.checker_;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.x;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.permission.Checker;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeConverter;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ServerPermissionChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0005J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u001eH\u0016J\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001a\u0010 \u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/ServerPermissionChecker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "inputChecker", "(Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;)V", "TAG", "", "consumer", "isPermissionChecking", "", "mResponese", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Ljava/lang/Void;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/CheckPermissionExtra;", "check", "", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "checkServerPermission", "result", "handleBannedError", "onApiError", "exception", "Lcom/bytedance/android/live/base/exception/ApiServerException;", "onBindPhoneError", "onCheckPermissionFailed", "e", "", "onFailure", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onRealNameError", "onResult", "onUnderageError", "onVcdAuthorizationError", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ServerPermissionChecker implements Checker<LinkCheckResult>, Consumer<LinkCheckResult> {
    private com.bytedance.android.live.network.response.b<Void, com.bytedance.android.livesdk.chatroom.model.interact.c> a;
    private final String b;
    private Consumer<LinkCheckResult> c;
    private boolean d;
    private final Checker<LinkCheckResult> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012F\u0010\u0002\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/livesdk/chatroom/model/interact/CheckPermissionExtra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements io.reactivex.functions.Consumer<com.bytedance.android.live.network.response.b<Void, com.bytedance.android.livesdk.chatroom.model.interact.c>> {
        final /* synthetic */ LinkCheckPermissionParams b;

        a(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.b<Void, com.bytedance.android.livesdk.chatroom.model.interact.c> bVar) {
            ServerPermissionChecker.this.d = false;
            ServerPermissionChecker.this.a = bVar;
            Log.i("linkCheck", "checkServerPermission success");
            ServerPermissionChecker.a(ServerPermissionChecker.this).onResult(this.b, new LinkCheckResult(((com.bytedance.android.livesdk.chatroom.model.interact.c) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.livesdk.chatroom.model.interact.c.class, "com.byted.broadcast.lite")).a, ((com.bytedance.android.livesdk.chatroom.model.interact.c) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.livesdk.chatroom.model.interact.c.class, "com.byted.broadcast.lite")).b));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements io.reactivex.functions.Consumer<Throwable> {
        final /* synthetic */ LinkCheckPermissionParams b;

        b(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ServerPermissionChecker.this.d = false;
            Log.i("linkCheck", "checkServerPermission failure");
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                ServerPermissionChecker.this.a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"), this.b);
            }
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 30010) {
                return;
            }
            Consumer a = ServerPermissionChecker.a(ServerPermissionChecker.this);
            int d = this.b.getD();
            OperateType c = this.b.getC();
            BaseCheckException.a aVar = BaseCheckException.a.ServerPermission;
            l.b(th, "it");
            a.onFailure(new BaseCheckException(d, c, aVar, "check server permission failed.", th));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "result", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Predicate<Boolean> {
        public static final e a = new e();

        e() {
        }

        public final boolean a(boolean z) {
            return z;
        }

        public /* synthetic */ boolean test(Object obj) {
            return a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.f$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements io.reactivex.functions.Consumer<Boolean> {
        final /* synthetic */ LinkCheckPermissionParams b;

        f(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            ServerPermissionChecker.this.b(this.b, null);
        }
    }

    public ServerPermissionChecker(Checker<LinkCheckResult> checker) {
        Checker<LinkCheckResult> checker2 = (Checker) ZeusTransformUtils.wrapperContextForParams(checker, Checker.class, "com.byted.broadcast.lite");
        l.d(checker2, "inputChecker");
        this.e = checker2;
        this.b = "ServerPermissionChecker";
    }

    public static final /* synthetic */ Consumer a(ServerPermissionChecker serverPermissionChecker) {
        Consumer<LinkCheckResult> consumer = serverPermissionChecker.c;
        if (consumer == null) {
            l.c("consumer");
        }
        return consumer;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public /* synthetic */ void onResult(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        a(linkCheckPermissionParams, (LinkCheckResult) ZeusTransformUtils.preCheckCast(linkCheckResult, LinkCheckResult.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Checker
    public void a(LinkCheckPermissionParams linkCheckPermissionParams, Consumer<LinkCheckResult> consumer) {
        Consumer<LinkCheckResult> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        l.d(linkCheckPermissionParams, "params");
        l.d(consumer2, "consumer");
        this.c = consumer2;
        this.e.a(linkCheckPermissionParams, (Consumer) ZeusTransformUtils.preCheckCast(this, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void a(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        l.d(linkCheckPermissionParams, "params");
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
        b(linkCheckPermissionParams, linkCheckResult);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public void onFailure(BaseCheckException baseCheckException) {
        l.d(baseCheckException, "exception");
        Consumer<LinkCheckResult> consumer = this.c;
        if (consumer == null) {
            l.c("consumer");
        }
        consumer.onFailure(baseCheckException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        if (this.d) {
            return;
        }
        this.d = true;
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).checkPermissionV1(linkCheckPermissionParams.getE().getId(), linkCheckPermissionParams.getE().getOwnerUserId(), linkCheckPermissionParams.getB(), linkCheckPermissionParams.getD()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((io.reactivex.functions.Consumer) ZeusTransformUtils.preCheckCast(new a(linkCheckPermissionParams), io.reactivex.functions.Consumer.class, "com.byted.broadcast.lite"), (io.reactivex.functions.Consumer) ZeusTransformUtils.preCheckCast(new b(linkCheckPermissionParams), io.reactivex.functions.Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.base.c_.b bVar, LinkCheckPermissionParams linkCheckPermissionParams) {
        int b2 = bVar.b();
        if (b2 == 20048) {
            c(linkCheckPermissionParams);
            return;
        }
        if (b2 == 20089) {
            b(linkCheckPermissionParams);
            return;
        }
        if (b2 == 30010) {
            a(linkCheckPermissionParams, bVar);
            return;
        }
        if (b2 == 31002) {
            a(linkCheckPermissionParams, (Throwable) ZeusTransformUtils.preCheckCast(bVar, Throwable.class, "com.byted.broadcast.lite"));
            return;
        }
        if (b2 == 31009) {
            a(linkCheckPermissionParams);
        } else if (b2 == 31011) {
            d(linkCheckPermissionParams);
        } else {
            a(linkCheckPermissionParams, (Throwable) ZeusTransformUtils.preCheckCast(bVar, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(LinkCheckPermissionParams linkCheckPermissionParams, Throwable th) {
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
    }

    private final void a(LinkCheckPermissionParams linkCheckPermissionParams) {
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null) {
            l.a();
        }
        l.b(fragmentActivity, "ContextUtil.contextToFra…ctivity(params.context)!!");
        ((x) ZeusTransformUtils.preCheckCast(iUserService.ensureVcdAuthorized(fragmentActivity, VcdAuthorizationSource.LINK_IN_ROOM).observeOn(AndroidSchedulers.mainThread()).filter((Predicate) ZeusTransformUtils.preCheckCast(e.a, Predicate.class, "com.byted.broadcast.lite")).as((MaybeConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), MaybeConverter.class, "com.byted.broadcast.lite")), x.class, "com.byted.broadcast.lite")).a((io.reactivex.functions.Consumer) ZeusTransformUtils.preCheckCast(new f(linkCheckPermissionParams), io.reactivex.functions.Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void b(LinkCheckPermissionParams linkCheckPermissionParams) {
        com.bytedance.android.live.liveinteract.plantform.utils.e.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "guest_connection", (OnBindPhoneListener) ZeusTransformUtils.preCheckCast(new c(linkCheckPermissionParams), OnBindPhoneListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "success", "", "onBindPhone"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements OnBindPhoneListener {
        final /* synthetic */ LinkCheckPermissionParams b;

        c(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        @Override // com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener
        public final void onBindPhone(boolean z) {
            if (z) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_bind_success, "string", "ttlive_interact_bind_success"));
                h.a().a("livesdk_guest_connection_phone_bind_success", new Object[]{Room.class, new s().e("guest_connection")});
                ServerPermissionChecker.this.b(this.b, null);
            }
        }
    }

    private final void c(LinkCheckPermissionParams linkCheckPermissionParams) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("verify_type", "underage");
        h.a().a("livesdk_guest_connection_verify_popup_show", map, new Object[]{Room.class, s.class});
        new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(true).b(ZeusTransformUtils.mapRes(R.string.ttlive_interact_underage_dialog_title, "string", "ttlive_interact_underage_dialog_title")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_know, "string", "ttlive_know"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(d.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a().show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements DialogInterface.OnClickListener {
        public static final d a = new d();

        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("verify_type", "underage");
            h.a().a("livesdk_guest_connection_verify_popup_click", map, new Object[]{Room.class, new s()});
            dialogInterface2.dismiss();
        }
    }

    private final void a(LinkCheckPermissionParams linkCheckPermissionParams, com.bytedance.android.live.base.c_.b bVar) {
        String str;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("verify_type", "realname");
        h.a().a("livesdk_guest_connection_verify_popup_show", map, new Object[]{Room.class, s.class});
        com.bytedance.android.live.base.model.f_.a aVar = (com.bytedance.android.live.base.model.f_.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.base.model.f_.a.class, "com.byted.broadcast.lite");
        try {
            aVar = (com.bytedance.android.live.base.model.f_.a) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(bVar.e(), com.bytedance.android.live.base.model.f_.a.class), com.bytedance.android.live.base.model.f_.a.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            com.bytedance.android.live.core.b_.a.b(this.b, (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.core.b_.a.b(this.b, bVar.e());
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        Bundle bundle = new Bundle();
        if (linkCheckPermissionParams.getB() == 16) {
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            str = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() == 12 ? "video_friend_room" : "video_chatroom";
        } else {
            str = "guest_connection";
        }
        bundle.putString("enter_from", str);
        ((ILiveSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite")).handleRealNameConflict(activity, 111, aVar, bundle);
    }

    private final void d(LinkCheckPermissionParams linkCheckPermissionParams) {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_inroom_video_ban_title, "string", "ttlive_inroom_video_ban_title"));
    }
}
