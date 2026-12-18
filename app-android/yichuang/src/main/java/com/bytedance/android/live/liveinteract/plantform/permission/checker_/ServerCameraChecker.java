package com.bytedance.android.live.liveinteract.plantform.permission.checker_;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.x;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.plantform.api.LinkCameraApi;
import com.bytedance.android.live.liveinteract.plantform.permission.Checker;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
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

/* compiled from: ServerCameraChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 !2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003:\u0001!B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\u0002\u0010\u0005J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003H\u0016J\u001a\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001a\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/ServerCameraChecker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;", "", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "inputChecker", "(Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;)V", "consumer", "isPermissionChecking", "", "mResponese", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Ljava/lang/Void;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/CheckPermissionExtra;", "check", "", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "checkServerPermission", "result", "handleBannedError", "onApiError", "exception", "Lcom/bytedance/android/live/base/exception/ApiServerException;", "onBindPhoneError", "onCheckPermissionFailed", "e", "", "onFailure", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onRealNameError", "onResult", "onUnderageError", "onVcdAuthorizationError", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ServerCameraChecker implements Checker<Object>, Consumer<Object> {
    private Consumer<Object> b;
    private boolean c;
    private final Checker<Object> d;
    public static final a a = new a(null);
    private static final String e = e;
    private static final String e = e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerCameraChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/UpdateLinkTypeApplyResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements io.reactivex.functions.Consumer<com.bytedance.android.live.network.response.d<UpdateLinkTypeApplyResponse>> {
        final /* synthetic */ LinkCheckPermissionParams b;

        b(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<UpdateLinkTypeApplyResponse> dVar) {
            ServerCameraChecker.this.c = false;
            com.bytedance.android.live.core.b_.a.c("ttlive_link", "checkServerPermission success");
            ServerCameraChecker.a(ServerCameraChecker.this).onResult(this.b, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerCameraChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements io.reactivex.functions.Consumer<Throwable> {
        final /* synthetic */ LinkCheckPermissionParams b;

        c(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ServerCameraChecker.this.c = false;
            com.bytedance.android.live.core.b_.a.c("ttlive_link", "checkServerPermission failure");
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                ServerCameraChecker.this.a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"), this.b);
                ServerCameraChecker.a(ServerCameraChecker.this).onFailure(new BaseCheckException(this.b.getD(), this.b.getC(), BaseCheckException.a.ServerPermission, "check server permission failed.", th));
            }
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 30010) {
                return;
            }
            Consumer a = ServerCameraChecker.a(ServerCameraChecker.this);
            int d = this.b.getD();
            OperateType c = this.b.getC();
            BaseCheckException.a aVar = BaseCheckException.a.ServerPermission;
            l.b(th, "it");
            a.onFailure(new BaseCheckException(d, c, aVar, "check server permission failed.", th));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerCameraChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V", "com/bytedance/android/live/liveinteract/plantform/permission/checker/ServerCameraChecker$onVcdAuthorizationError$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e$f */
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
            ServerCameraChecker.this.a(this.b, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerCameraChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "result", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Predicate<Boolean> {
        public static final g a = new g();

        g() {
        }

        public final boolean a(boolean z) {
            return z;
        }

        public /* synthetic */ boolean test(Object obj) {
            return a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
    }

    public ServerCameraChecker(Checker<Object> checker) {
        Checker<Object> checker2 = (Checker) ZeusTransformUtils.wrapperContextForParams(checker, Checker.class, "com.byted.broadcast.lite");
        l.d(checker2, "inputChecker");
        this.d = checker2;
    }

    public static final /* synthetic */ Consumer a(ServerCameraChecker serverCameraChecker) {
        Consumer<Object> consumer = serverCameraChecker.b;
        if (consumer == null) {
            l.c("consumer");
        }
        return consumer;
    }

    /* compiled from: ServerCameraChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/ServerCameraChecker$Companion;", "", "()V", "TAG", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Checker
    public void a(LinkCheckPermissionParams linkCheckPermissionParams, Consumer<Object> consumer) {
        Consumer<Object> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        l.d(linkCheckPermissionParams, "params");
        l.d(consumer2, "consumer");
        this.b = consumer2;
        this.d.a(linkCheckPermissionParams, (Consumer) ZeusTransformUtils.preCheckCast(this, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public void onResult(LinkCheckPermissionParams linkCheckPermissionParams, Object obj) {
        l.d(linkCheckPermissionParams, "params");
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
        a(linkCheckPermissionParams, obj);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public void onFailure(BaseCheckException baseCheckException) {
        l.d(baseCheckException, "exception");
        Consumer<Object> consumer = this.b;
        if (consumer == null) {
            l.c("consumer");
        }
        consumer.onFailure(baseCheckException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LinkCheckPermissionParams linkCheckPermissionParams, Object obj) {
        if (this.c) {
            return;
        }
        this.c = true;
        ((ac) ZeusTransformUtils.preCheckCast(((LinkCameraApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkCameraApi.class), LinkCameraApi.class, "com.byted.broadcast.lite")).updateLinkTypeApply(linkCheckPermissionParams.getE().getId(), linkCheckPermissionParams.getF(), linkCheckPermissionParams.getD(), false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((io.reactivex.functions.Consumer) ZeusTransformUtils.preCheckCast(new b(linkCheckPermissionParams), io.reactivex.functions.Consumer.class, "com.byted.broadcast.lite"), (io.reactivex.functions.Consumer) ZeusTransformUtils.preCheckCast(new c(linkCheckPermissionParams), io.reactivex.functions.Consumer.class, "com.byted.broadcast.lite"));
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
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            l.b(fragmentActivity, "it");
            ((x) ZeusTransformUtils.preCheckCast(iUserService.ensureVcdAuthorized(fragmentActivity, VcdAuthorizationSource.LINK_IN_ROOM).observeOn(AndroidSchedulers.mainThread()).filter((Predicate) ZeusTransformUtils.preCheckCast(g.a, Predicate.class, "com.byted.broadcast.lite")).as((MaybeConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), MaybeConverter.class, "com.byted.broadcast.lite")), x.class, "com.byted.broadcast.lite")).a((io.reactivex.functions.Consumer) ZeusTransformUtils.preCheckCast(new f(linkCheckPermissionParams), io.reactivex.functions.Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void b(LinkCheckPermissionParams linkCheckPermissionParams) {
        com.bytedance.android.live.liveinteract.plantform.utils.e.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "guest_connection", (OnBindPhoneListener) ZeusTransformUtils.preCheckCast(new d(linkCheckPermissionParams), OnBindPhoneListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerCameraChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "success", "", "onBindPhone"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements OnBindPhoneListener {
        final /* synthetic */ LinkCheckPermissionParams b;

        d(LinkCheckPermissionParams linkCheckPermissionParams) {
            this.b = linkCheckPermissionParams;
        }

        @Override // com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener
        public final void onBindPhone(boolean z) {
            if (z) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_bind_success, "string", "ttlive_interact_bind_success"));
                h.a().a("livesdk_guest_connection_phone_bind_success", new Object[]{Room.class, new s().e("guest_connection")});
                ServerCameraChecker.this.a(this.b, (Object) null);
            }
        }
    }

    private final void c(LinkCheckPermissionParams linkCheckPermissionParams) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("verify_type", "underage");
        h.a().a("livesdk_guest_connection_verify_popup_show", map, new Object[]{Room.class, s.class});
        new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(true).b(ZeusTransformUtils.mapRes(R.string.ttlive_interact_underage_dialog_title, "string", "ttlive_interact_underage_dialog_title")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_know, "string", "ttlive_know"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(e.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a().show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerCameraChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements DialogInterface.OnClickListener {
        public static final e a = new e();

        e() {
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
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("verify_type", "realname");
        h.a().a("livesdk_guest_connection_verify_popup_show", map, new Object[]{Room.class, s.class});
        com.bytedance.android.live.base.model.f_.a aVar = (com.bytedance.android.live.base.model.f_.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.base.model.f_.a.class, "com.byted.broadcast.lite");
        try {
            aVar = (com.bytedance.android.live.base.model.f_.a) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(bVar.e(), com.bytedance.android.live.base.model.f_.a.class), com.bytedance.android.live.base.model.f_.a.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            String str = e;
            com.bytedance.android.live.core.b_.a.b(str, (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.core.b_.a.b(str, bVar.e());
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", linkCheckPermissionParams.getB() == 16 ? "video_chatroom" : "guest_connection");
        ((ILiveSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite")).handleRealNameConflict(activity, 111, aVar, bundle);
    }

    private final void d(LinkCheckPermissionParams linkCheckPermissionParams) {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_inroom_video_ban_title, "string", "ttlive_inroom_video_ban_title"));
    }
}
