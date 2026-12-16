package com.bytedance.android.live.util;

import android.content.Context;
import com.bytedance.android.livehostapi.platform.IHostAuthFunction;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livehostapi.platform.UserSelection;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.coroutines.a.b;
import kotlin.coroutines.d;
import kotlin.coroutines.i;
import kotlin.coroutines.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.o;
import kotlin.p;

/* compiled from: AuthFunctionCoroutineWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\b\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0019\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0011\u0010\r\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000e\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0011\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0013\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0017\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0018\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0019\u001a\u00020\u0006J\u0011\u0010\u001a\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u001b\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u001c\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u001d\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u001b\u0010\u001d\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ!\u0010\u001e\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010 J!\u0010!\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010 J)\u0010\"\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010$J\"\u0010%\u001a\b\u0012\u0004\u0012\u0002H'0&\"\u0004\b\u0000\u0010'2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H'0)H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;", "", "authFunction", "Lcom/bytedance/android/livehostapi/platform/IHostAuthFunction;", "(Lcom/bytedance/android/livehostapi/platform/IHostAuthFunction;)V", "bindDouyinAccountByPhoneNumber", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDouyinAccountByPhoneNumber", "doDouyinAuth", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doHostBindPhoneNumber", "doPhoneNumberAuth", "doPhoneNumberLoginAndAuth", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "finishAuth", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "getCurrentAccountPhoneNumber", "", "getLocalPhoneNumber", "Lkotlin/Pair;", "isCurrentAccountWithDouyinAuth", "isCurrentAccountWithLegalPhoneNumber", "isHostLogin", "isLocalPhoneNumberLegal", "isPhoneNumberUsedInDouyin", "isUserAgreePhoneNumberUsageForDouyin", "resolveBindConflict", "showDouyinAccountAccessDialog", "phoneNumber", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showDouyinAccountCreateDialog", "showPhoneNumberAuthDialog", "carrier", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wrapContinuationToLiveCallback", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "T", "c", "Lkotlin/coroutines/Continuation;", "livehostadapter_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.l.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AuthFunctionCoroutineWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final IHostAuthFunction f4354a;

    public AuthFunctionCoroutineWrapper(IHostAuthFunction iHostAuthFunction) {
        IHostAuthFunction iHostAuthFunction2 = (IHostAuthFunction) ZeusTransformUtils.wrapperContextForParams(iHostAuthFunction, IHostAuthFunction.class, "com.byted.broadcast.lite");
        l.d(iHostAuthFunction2, "authFunction");
        this.f4354a = iHostAuthFunction2;
    }

    public final boolean a() {
        return this.f4354a.isHostLogin();
    }

    public final Object a(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.isUserAgreePhoneNumberUsageForDouyin(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object b(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.isCurrentAccountWithDouyinAuth(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object c(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.isCurrentAccountWithLegalPhoneNumber(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object d(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.isPhoneNumberUsedInDouyin(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object e(d<? super n<String, String>> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.getLocalPhoneNumber(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object f(d<? super String> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.getCurrentAccountPhoneNumber(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object g(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.isLocalPhoneNumberLegal(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object a(Context context, d<? super Boolean> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.doDouyinAuth(context2, n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object b(Context context, d<? super UserSelection> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.doHostLoginAndAuth(context2, n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object a(Context context, String str, String str2, d<? super UserSelection> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.showPhoneNumberAuthDialog(context2, str, str2, n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object h(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.doPhoneNumberAuth(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object i(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.doHostBindPhoneNumber(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object a(Context context, String str, d<? super UserSelection> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.showDouyinAccountCreateDialog(context2, str, n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object j(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.createDouyinAccountByPhoneNumber(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object b(Context context, String str, d<? super UserSelection> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.showDouyinAccountAccessDialog(context2, str, n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object k(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.bindDouyinAccountByPhoneNumber(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object l(d<? super Boolean> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.resolveBindConflict(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object c(Context context, d<? super Boolean> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.resolveBindConflict(context2, n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    public final Object m(d<? super TokenInfoWrapper> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        i iVar = new i(b.a(dVar2));
        this.f4354a.finishAuth(n((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite")));
        Object a2 = iVar.a();
        if (a2 == b.a()) {
            g.c(dVar2);
        }
        return a2;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AuthFunctionCoroutineWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0015\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"com/bytedance/android/live/util/AuthFunctionCoroutineWrapper$wrapContinuationToLiveCallback$1", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "onFailed", "", "throwable", "", "onSuccess", "data", "(Ljava/lang/Object;)V", "livehostadapter_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.l.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements ILiveCallback<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f4355a;

        a(d dVar) {
            this.f4355a = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        }

        public void onSuccess(T data) {
            d dVar = this.f4355a;
            o.a aVar = o.a;
            dVar.resumeWith(o.f(data));
        }

        public void onFailed(Throwable throwable) {
            l.d(throwable, "throwable");
            d dVar = this.f4355a;
            o.a aVar = o.a;
            dVar.resumeWith(o.f(p.a(throwable)));
        }
    }

    private final <T> ILiveCallback<T> n(d<? super T> dVar) {
        return (ILiveCallback) ZeusTransformUtils.preCheckCast(new a((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite")), ILiveCallback.class, "com.byted.broadcast.lite");
    }
}
