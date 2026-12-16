package com.bytedance.android.live.util;

import android.app.Activity;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.bytedance.android.livehostapi.platform.IHostAuthFunction;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper;
import com.bytedance.android.livehostapi.platform.UserSelection;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlin.p;
import kotlinx.coroutines.ak;
import kotlinx.coroutines.at;
import kotlinx.coroutines.y;
import kotlinx.coroutines.z;

/* compiled from: AuthController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u0011\u0010\u000f\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J)\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ3\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J8\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0018\u00010$J\u000e\u0010&\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004J)\u0010'\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010(\u001a\u00020%H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)J)\u0010*\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010(\u001a\u00020%H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)J5\u0010+\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0,H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010-R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/bytedance/android/live/util/AuthController;", "", "()V", "authFunction", "Lcom/bytedance/android/livehostapi/platform/IHostAuthFunction;", "alreadyHostLoginRoutine", "", "context", "Landroid/content/Context;", "authWrapper", "Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;", "callback", "Lcom/bytedance/android/livehostapi/platform/TokenRefreshCallbackWrapper;", "(Landroid/content/Context;Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;Lcom/bytedance/android/livehostapi/platform/TokenRefreshCallbackWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bindDouyinAccountByPhoneNumberFinal", "checkHasAuthConfirmDialog", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDouyinAccountFinal", "doDouyinAuth", "(Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doDouyinAuthFinal", "doPhoneNumberLoginAndAuth", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "activity", "Landroid/app/Activity;", "(Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "handleException", "thr", "", "(Ljava/lang/Throwable;Landroid/app/Activity;Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;Lcom/bytedance/android/livehostapi/platform/TokenRefreshCallbackWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "routine", "tokenInfo", "extra", "", "", "setupAuthAbility", "showDouyinAccountAccessDialog", "phoneNumber", "(Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showDouyinAccountCreateDialog", "showPhoneNumberAuthDialog", "Lkotlin/Pair;", "(Lcom/bytedance/android/live/util/AuthFunctionCoroutineWrapper;Landroid/content/Context;Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "livehostadapter_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.l.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AuthController {

    /* renamed from: a, reason: collision with root package name */
    public static final AuthController f4310a = new AuthController();

    /* renamed from: b, reason: collision with root package name */
    private static IHostAuthFunction f4311b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0086@"}, d2 = {"checkHasAuthConfirmDialog", "", "continuation", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController", f = "AuthController.kt", i = {0, 0, 1, 1}, l = {72, 73}, m = "checkHasAuthConfirmDialog", n = {"this", "authWrapper", "this", "authWrapper"}, s = {"L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.bytedance.android.live.l.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f4318a;

        /* renamed from: b, reason: collision with root package name */
        int f4319b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AuthController f4320c;
        Object d;
        Object e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        c(com.bytedance.android.live.util.AuthController r3, kotlin.coroutines.d r4) {
            /*
                r2 = this;
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                kotlin.coroutines.d r4 = (kotlin.coroutines.d) r4
                r2.f4320c = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.c.<init>(com.bytedance.android.live.l.a, kotlin.coroutines.d):void");
        }

        public final Object invokeSuspend(Object obj) {
            this.f4318a = obj;
            this.f4319b |= Integer.MIN_VALUE;
            return this.f4320c.a((kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    private AuthController() {
    }

    public final void a(TokenInfoWrapper tokenInfoWrapper, TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper, Activity activity, Map<String, String> map) {
        TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper2 = (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(tokenRefreshCallbackWrapper, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(tokenRefreshCallbackWrapper2, "callback");
        IHostAuthFunction iHostAuthFunction = f4311b;
        if (iHostAuthFunction == null) {
            kotlin.jvm.internal.l.c("authFunction");
        }
        AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = new AuthFunctionCoroutineWrapper(iHostAuthFunction);
        if (activity2 == null) {
            kotlinx.coroutines.c.a((y) ZeusTransformUtils.preCheckCast(at.a, y.class, "com.byted.broadcast.lite"), (kotlin.coroutines.g) null, (z) null, (Function2) ZeusTransformUtils.preCheckCast(new i(tokenRefreshCallbackWrapper2, authFunctionCoroutineWrapper, activity2, null), Function2.class, "com.byted.broadcast.lite"), 3, (Object) null);
        } else {
            kotlinx.coroutines.c.a((y) ZeusTransformUtils.preCheckCast(at.a, y.class, "com.byted.broadcast.lite"), (kotlin.coroutines.g) null, (z) null, (Function2) ZeusTransformUtils.preCheckCast(new j(authFunctionCoroutineWrapper, activity2, tokenRefreshCallbackWrapper2, null), Function2.class, "com.byted.broadcast.lite"), 3, (Object) null);
        }
    }

    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$routine$1", f = "AuthController.kt", i = {0, 1, 1}, l = {34, 36}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "thr"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: com.bytedance.android.live.l.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super ab>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4336a;

        /* renamed from: b, reason: collision with root package name */
        Object f4337b;

        /* renamed from: c, reason: collision with root package name */
        int f4338c;
        final /* synthetic */ TokenRefreshCallbackWrapper d;
        final /* synthetic */ AuthFunctionCoroutineWrapper e;
        final /* synthetic */ Activity f;
        private y g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        i(com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r3, com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r4, android.app.Activity r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r0 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r3 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r3
                java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.app.Activity r5 = (android.app.Activity) r5
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.d = r3
                r2.e = r4
                android.app.Activity r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r5, r1)
                r2.f = r3
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.i.<init>(com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, com.bytedance.android.live.l.c, android.app.Activity, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            i iVar = new i(this.d, this.e, this.f, dVar2);
            iVar.g = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return iVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((i) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), i.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0089 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.a.b.a()
                int r1 = r10.f4338c
                r2 = 2
                r3 = 1
                java.lang.String r4 = "com.byted.broadcast.lite"
                if (r1 == 0) goto L4b
                if (r1 == r3) goto L30
                if (r1 != r2) goto L28
                java.lang.Object r0 = r10.f4337b
                java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                java.lang.Object r0 = r10.f4336a
                java.lang.Class<kotlinx.coroutines.y> r1 = kotlinx.coroutines.y.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)
                kotlinx.coroutines.y r0 = (kotlinx.coroutines.y) r0
                kotlin.p.a(r11)
                goto L8a
            L28:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L30:
                java.lang.Object r1 = r10.f4337b
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r3 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r1 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r1
                java.lang.Object r3 = r10.f4336a
                java.lang.Class<kotlinx.coroutines.y> r5 = kotlinx.coroutines.y.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r4)
                kotlinx.coroutines.y r3 = (kotlinx.coroutines.y) r3
                kotlin.p.a(r11)     // Catch: java.lang.Throwable -> L48
                goto L64
            L48:
                r11 = move-exception
                r4 = r11
                goto L73
            L4b:
                kotlin.p.a(r11)
                kotlinx.coroutines.y r11 = r10.g
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r1 = r10.d     // Catch: java.lang.Throwable -> L70
                com.bytedance.android.live.l.c r5 = r10.e     // Catch: java.lang.Throwable -> L70
                r10.f4336a = r11     // Catch: java.lang.Throwable -> L70
                r10.f4337b = r1     // Catch: java.lang.Throwable -> L70
                r10.f4338c = r3     // Catch: java.lang.Throwable -> L70
                java.lang.Object r3 = r5.m(r10)     // Catch: java.lang.Throwable -> L70
                if (r3 != r0) goto L61
                return r0
            L61:
                r9 = r3
                r3 = r11
                r11 = r9
            L64:
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenInfoWrapper> r5 = com.bytedance.android.livehostapi.platform.TokenInfoWrapper.class
                java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r5, r4)     // Catch: java.lang.Throwable -> L48
                com.bytedance.android.livehostapi.platform.TokenInfoWrapper r11 = (com.bytedance.android.livehostapi.platform.TokenInfoWrapper) r11     // Catch: java.lang.Throwable -> L48
                r1.onSuccess(r11)     // Catch: java.lang.Throwable -> L48
                goto L8a
            L70:
                r1 = move-exception
                r3 = r11
                r4 = r1
            L73:
                com.bytedance.android.live.l.a r11 = com.bytedance.android.live.util.AuthController.f4310a
                android.app.Activity r5 = r10.f
                com.bytedance.android.live.l.c r6 = r10.e
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r7 = r10.d
                r10.f4336a = r3
                r10.f4337b = r4
                r10.f4338c = r2
                r3 = r11
                r8 = r10
                java.lang.Object r11 = r3.a(r4, r5, r6, r7, r8)
                if (r11 != r0) goto L8a
                return r0
            L8a:
                kotlin.ab r11 = kotlin.ab.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$routine$2", f = "AuthController.kt", i = {0, 1, 2, 2, 3, 3, 4, 4}, l = {43, 45, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE, CJPayImmersedStatusBarUtils.STATUS_BAR_ALPHA_20, 59}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "doPhoneNumberLoginAndAuth", "$this$launch", "doPhoneNumberLoginAndAuth", "$this$launch", "thr"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.bytedance.android.live.l.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super ab>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4339a;

        /* renamed from: b, reason: collision with root package name */
        Object f4340b;

        /* renamed from: c, reason: collision with root package name */
        int f4341c;
        final /* synthetic */ AuthFunctionCoroutineWrapper d;
        final /* synthetic */ Activity e;
        final /* synthetic */ TokenRefreshCallbackWrapper f;
        private y g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        j(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, android.app.Activity r4, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.app.Activity r4 = (android.app.Activity) r4
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r0 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r5 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r5
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.d = r3
                android.app.Activity r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r4, r1)
                r2.e = r3
                r2.f = r5
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.j.<init>(com.bytedance.android.live.l.c, android.app.Activity, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            j jVar = new j(this.d, this.e, this.f, dVar2);
            jVar.g = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return jVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((j) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), j.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, java.lang.Object] */
        public final Object invokeSuspend(Object obj) {
            y yVar;
            Object a2 = kotlin.coroutines.a.b.a();
            ?? r1 = this.f4341c;
            try {
            } catch (Throwable th) {
                AuthController authController = AuthController.f4310a;
                Activity activity = this.e;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.d;
                TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper = this.f;
                this.f4339a = r1;
                this.f4340b = th;
                this.f4341c = 5;
                if (authController.a(th, activity, authFunctionCoroutineWrapper, tokenRefreshCallbackWrapper, this) == a2) {
                    return a2;
                }
            }
            if (r1 == 0) {
                p.a(obj);
                yVar = this.g;
                if (this.d.a()) {
                    AuthController authController2 = AuthController.f4310a;
                    Context context = (Context) ZeusTransformUtils.preCheckCast(this.e, Context.class, "com.byted.broadcast.lite");
                    AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper2 = this.d;
                    TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper2 = this.f;
                    this.f4339a = yVar;
                    this.f4341c = 1;
                    if (authController2.a(context, authFunctionCoroutineWrapper2, tokenRefreshCallbackWrapper2, (kotlin.coroutines.d<? super ab>) this) == a2) {
                        return a2;
                    }
                    return ab.a;
                }
                AuthController authController3 = AuthController.f4310a;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper3 = this.d;
                Activity activity2 = this.e;
                this.f4339a = yVar;
                this.f4341c = 2;
                obj = authController3.a(authFunctionCoroutineWrapper3, activity2, (kotlin.coroutines.d<? super UserSelection>) this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (r1 == 1) {
                } else if (r1 == 2) {
                    yVar = (y) ZeusTransformUtils.preCheckCast(this.f4339a, y.class, "com.byted.broadcast.lite");
                    p.a(obj);
                } else if (r1 == 3) {
                } else {
                    if (r1 != 4) {
                        if (r1 == 5) {
                            p.a(obj);
                            return ab.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                p.a(obj);
                return ab.a;
            }
            UserSelection userSelection = (UserSelection) ZeusTransformUtils.preCheckCast(obj, UserSelection.class, "com.byted.broadcast.lite");
            int i = com.bytedance.android.live.util.b.f4351a[userSelection.ordinal()];
            if (i == 1) {
                AuthController authController4 = AuthController.f4310a;
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(this.e, Context.class, "com.byted.broadcast.lite");
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper4 = this.d;
                TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper3 = this.f;
                this.f4339a = yVar;
                this.f4340b = userSelection;
                this.f4341c = 3;
                if (authController4.a(context2, authFunctionCoroutineWrapper4, tokenRefreshCallbackWrapper3, (kotlin.coroutines.d<? super ab>) this) == a2) {
                    return a2;
                }
            } else if (i == 2) {
                AuthController authController5 = AuthController.f4310a;
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(this.e, Context.class, "com.byted.broadcast.lite");
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper5 = this.d;
                TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper4 = this.f;
                this.f4339a = yVar;
                this.f4340b = userSelection;
                this.f4341c = 4;
                if (authController5.d(context3, authFunctionCoroutineWrapper5, tokenRefreshCallbackWrapper4, this) == a2) {
                    return a2;
                }
            } else if (i == 3) {
                this.f.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("auth failed code 3"), Throwable.class, "com.byted.broadcast.lite"));
            }
            return ab.a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00be, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.d<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            java.lang.Class<com.bytedance.android.live.l.a> r0 = com.bytedance.android.live.util.AuthController.class
            java.lang.Class<kotlin.coroutines.d> r1 = kotlin.coroutines.d.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r1, r2)
            kotlin.coroutines.d r9 = (kotlin.coroutines.d) r9
            java.lang.Class<com.bytedance.android.live.l.a$c> r1 = com.bytedance.android.live.util.AuthController.c.class
            boolean r1 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r9, r1)
            if (r1 == 0) goto L29
            java.lang.Class<com.bytedance.android.live.l.a$c> r1 = com.bytedance.android.live.util.AuthController.c.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r1, r2)
            com.bytedance.android.live.l.a$c r1 = (com.bytedance.android.live.util.AuthController.c) r1
            int r3 = r1.f4319b
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L29
            int r9 = r1.f4319b
            int r9 = r9 - r4
            r1.f4319b = r9
            goto L2e
        L29:
            com.bytedance.android.live.l.a$c r1 = new com.bytedance.android.live.l.a$c
            r1.<init>(r8, r9)
        L2e:
            java.lang.Object r9 = r1.f4318a
            java.lang.Object r3 = kotlin.coroutines.a.b.a()
            int r4 = r1.f4319b
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L72
            if (r4 == r6) goto L5c
            if (r4 != r5) goto L54
            java.lang.Object r3 = r1.e
            java.lang.Class<com.bytedance.android.live.l.c> r4 = com.bytedance.android.live.util.AuthFunctionCoroutineWrapper.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            com.bytedance.android.live.l.c r3 = (com.bytedance.android.live.util.AuthFunctionCoroutineWrapper) r3
            java.lang.Object r1 = r1.d
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r0, r2)
            com.bytedance.android.live.l.a r0 = (com.bytedance.android.live.util.AuthController) r0
            kotlin.p.a(r9)
            goto Lb2
        L54:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L5c:
            java.lang.Object r4 = r1.e
            java.lang.Class<com.bytedance.android.live.l.c> r7 = com.bytedance.android.live.util.AuthFunctionCoroutineWrapper.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r7, r2)
            com.bytedance.android.live.l.c r4 = (com.bytedance.android.live.util.AuthFunctionCoroutineWrapper) r4
            java.lang.Object r7 = r1.d
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r2)
            com.bytedance.android.live.l.a r0 = (com.bytedance.android.live.util.AuthController) r0
            kotlin.p.a(r9)
            goto L97
        L72:
            kotlin.p.a(r9)
            com.bytedance.android.live.l.c r4 = new com.bytedance.android.live.l.c
            com.bytedance.android.livehostapi.platform.IHostAuthFunction r9 = com.bytedance.android.live.util.AuthController.f4311b
            if (r9 != 0) goto L80
            java.lang.String r0 = "authFunction"
            kotlin.jvm.internal.l.c(r0)
        L80:
            r4.<init>(r9)
            boolean r9 = r4.a()
            if (r9 == 0) goto Lc1
            r1.d = r8
            r1.e = r4
            r1.f4319b = r6
            java.lang.Object r9 = r4.c(r1)
            if (r9 != r3) goto L96
            return r3
        L96:
            r0 = r8
        L97:
            java.lang.Class<java.lang.Boolean> r7 = java.lang.Boolean.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r7, r2)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lc1
            r1.d = r0
            r1.e = r4
            r1.f4319b = r5
            java.lang.Object r9 = r4.a(r1)
            if (r9 != r3) goto Lb2
            return r3
        Lb2:
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r0, r2)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto Lc1
            goto Lc2
        Lc1:
            r6 = 0
        Lc2:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$handleException$2", f = "AuthController.kt", i = {0, 1, 2}, l = {87, 87, 89}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext"}, s = {"L$0", "L$0", "L$0"})
    /* renamed from: com.bytedance.android.live.l.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super ab>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4333a;

        /* renamed from: b, reason: collision with root package name */
        Object f4334b;

        /* renamed from: c, reason: collision with root package name */
        int f4335c;
        final /* synthetic */ Throwable d;
        final /* synthetic */ AuthFunctionCoroutineWrapper e;
        final /* synthetic */ Activity f;
        final /* synthetic */ TokenRefreshCallbackWrapper g;
        private y h;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        h(java.lang.Throwable r3, com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r4, android.app.Activity r5, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r6, kotlin.coroutines.d r7) {
            /*
                r2 = this;
                java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.app.Activity r5 = (android.app.Activity) r5
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r0 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r6 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r6
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                kotlin.coroutines.d r7 = (kotlin.coroutines.d) r7
                r2.d = r3
                r2.e = r4
                android.app.Activity r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r5, r1)
                r2.f = r3
                r2.g = r6
                r3 = 2
                r2.<init>(r3, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.h.<init>(java.lang.Throwable, com.bytedance.android.live.l.c, android.app.Activity, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            h hVar = new h(this.d, this.e, this.f, this.g, dVar2);
            hVar.h = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return hVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((h) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), h.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00a6 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:8:0x0027, B:9:0x00b9, B:16:0x003e, B:17:0x0094, B:21:0x00a6, B:25:0x00c5, B:28:0x004c, B:29:0x006f, B:31:0x007d, B:35:0x0055, B:37:0x005f, B:41:0x00cd), top: B:2:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00c5 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:8:0x0027, B:9:0x00b9, B:16:0x003e, B:17:0x0094, B:21:0x00a6, B:25:0x00c5, B:28:0x004c, B:29:0x006f, B:31:0x007d, B:35:0x0055, B:37:0x005f, B:41:0x00cd), top: B:2:0x000b }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 222
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    final /* synthetic */ Object a(Throwable th, Activity activity, AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper, kotlin.coroutines.d<? super ab> dVar) {
        Object a2 = kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new h(th, authFunctionCoroutineWrapper, (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(tokenRefreshCallbackWrapper, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
        return a2 == kotlin.coroutines.a.b.a() ? a2 : ab.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$alreadyHostLoginRoutine$2", f = "AuthController.kt", i = {0, 1, 2, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13, 14, 14, 15, 16, 17, 17, 18, 18, 19, 19, 20, 20, 21, 21, 22, 22, 23, 23, 24}, l = {TTCJPayResult.TT_CJ_PAY_RESULT_FAILED, TTCJPayResult.TT_CJ_PAY_RESULT_TIMEOUT, TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED, TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED, TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED, 108, 109, TTCJPayResult.TT_CJ_PAY_PRE_ORDER_EXECUTE, TTCJPayResult.TT_CJ_PAY_H5_CALL_HOST_APP, TTCJPayResult.TT_CJ_PAY_REAL_NAME_CONFLICT, 117, 120, 127, 129, 132, 140, 141, 143, 147, 147, 150, 151, 153, 161, 169}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext", "$this$withContext", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "$this$withContext", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext", "phoneNumber", "$this$withContext"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"})
    /* renamed from: com.bytedance.android.live.l.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super ab>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4312a;

        /* renamed from: b, reason: collision with root package name */
        Object f4313b;

        /* renamed from: c, reason: collision with root package name */
        int f4314c;
        final /* synthetic */ AuthFunctionCoroutineWrapper d;
        final /* synthetic */ TokenRefreshCallbackWrapper e;
        final /* synthetic */ Context f;
        private y g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r4, android.content.Context r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r0 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r4 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r4
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.content.Context r5 = (android.content.Context) r5
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.d = r3
                r2.e = r4
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
                r2.f = r3
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.a.<init>(com.bytedance.android.live.l.c, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, android.content.Context, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            a aVar = new a(this.d, this.e, this.f, dVar2);
            aVar.g = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return aVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((a) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), a.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:104:0x0234  */
        /* JADX WARN: Removed duplicated region for block: B:107:0x024a  */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0470  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x0215  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x0261  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0202 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:124:0x0203  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0356  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x01c1  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0487  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x044e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0451  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x049e  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x042f  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x03e0  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0410  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x039d  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x03a2  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x039f  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0373  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x04b3  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0312  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x033f  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x02a7  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x02d4  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0280  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x02eb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 1284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    final /* synthetic */ Object a(Context context, AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper, kotlin.coroutines.d<? super ab> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Object a2 = kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new a(authFunctionCoroutineWrapper, (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(tokenRefreshCallbackWrapper, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), context2, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
        return a2 == kotlin.coroutines.a.b.a() ? a2 : ab.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$doDouyinAuth$2", f = "AuthController.kt", i = {0}, l = {174}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    /* renamed from: com.bytedance.android.live.l.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4324a;

        /* renamed from: b, reason: collision with root package name */
        int f4325b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AuthFunctionCoroutineWrapper f4326c;
        final /* synthetic */ Context d;
        private y e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        e(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, android.content.Context r4, kotlin.coroutines.d r5) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                kotlin.coroutines.d r5 = (kotlin.coroutines.d) r5
                r2.f4326c = r3
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
                r2.d = r3
                r3 = 2
                r2.<init>(r3, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.e.<init>(com.bytedance.android.live.l.c, android.content.Context, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            e eVar = new e(this.f4326c, this.d, dVar2);
            eVar.e = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return eVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((e) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object a2 = kotlin.coroutines.a.b.a();
            int i = this.f4325b;
            if (i == 0) {
                p.a(obj);
                y yVar = this.e;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.f4326c;
                Context context = this.d;
                this.f4324a = yVar;
                this.f4325b = 1;
                obj = authFunctionCoroutineWrapper.a(context, this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            return obj;
        }
    }

    final /* synthetic */ Object a(AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, Context context, kotlin.coroutines.d<? super Boolean> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new e(authFunctionCoroutineWrapper, context2, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$showPhoneNumberAuthDialog$2", f = "AuthController.kt", i = {0}, l = {179}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    /* renamed from: com.bytedance.android.live.l.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class m extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super UserSelection>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4348a;

        /* renamed from: b, reason: collision with root package name */
        int f4349b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AuthFunctionCoroutineWrapper f4350c;
        final /* synthetic */ Context d;
        final /* synthetic */ n e;
        private y f;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        m(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, android.content.Context r4, kotlin.n r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.f4350c = r3
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
                r2.d = r3
                r2.e = r5
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.m.<init>(com.bytedance.android.live.l.c, android.content.Context, kotlin.n, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            m mVar = new m(this.f4350c, this.d, this.e, dVar2);
            mVar.f = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return mVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((m) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), m.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object a2 = kotlin.coroutines.a.b.a();
            int i = this.f4349b;
            if (i == 0) {
                p.a(obj);
                y yVar = this.f;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.f4350c;
                Context context = this.d;
                String str = (String) ZeusTransformUtils.preCheckCast(this.e.a(), String.class, "com.byted.broadcast.lite");
                String str2 = (String) ZeusTransformUtils.preCheckCast(this.e.b(), String.class, "com.byted.broadcast.lite");
                this.f4348a = yVar;
                this.f4349b = 1;
                obj = authFunctionCoroutineWrapper.a(context, str, str2, this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            return obj;
        }
    }

    final /* synthetic */ Object a(AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, Context context, n<String, String> nVar, kotlin.coroutines.d<? super UserSelection> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new m(authFunctionCoroutineWrapper, context2, nVar, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$doPhoneNumberLoginAndAuth$2", f = "AuthController.kt", i = {0}, l = {183}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    /* renamed from: com.bytedance.android.live.l.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super UserSelection>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4330a;

        /* renamed from: b, reason: collision with root package name */
        int f4331b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AuthFunctionCoroutineWrapper f4332c;
        final /* synthetic */ Activity d;
        private y e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        g(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, android.app.Activity r4, kotlin.coroutines.d r5) {
            /*
                r2 = this;
                java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.app.Activity r4 = (android.app.Activity) r4
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                kotlin.coroutines.d r5 = (kotlin.coroutines.d) r5
                r2.f4332c = r3
                android.app.Activity r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r4, r1)
                r2.d = r3
                r3 = 2
                r2.<init>(r3, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.g.<init>(com.bytedance.android.live.l.c, android.app.Activity, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            g gVar = new g(this.f4332c, this.d, dVar2);
            gVar.e = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return gVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((g) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), g.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object a2 = kotlin.coroutines.a.b.a();
            int i = this.f4331b;
            if (i == 0) {
                p.a(obj);
                y yVar = this.e;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.f4332c;
                Context context = (Context) ZeusTransformUtils.preCheckCast(this.d, Context.class, "com.byted.broadcast.lite");
                this.f4330a = yVar;
                this.f4331b = 1;
                obj = authFunctionCoroutineWrapper.b(context, this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            return obj;
        }
    }

    final /* synthetic */ Object a(AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, Activity activity, kotlin.coroutines.d<? super UserSelection> dVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        return kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new g(authFunctionCoroutineWrapper, activity2, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$showDouyinAccountAccessDialog$2", f = "AuthController.kt", i = {0}, l = {187}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    /* renamed from: com.bytedance.android.live.l.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super UserSelection>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4342a;

        /* renamed from: b, reason: collision with root package name */
        int f4343b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AuthFunctionCoroutineWrapper f4344c;
        final /* synthetic */ Context d;
        final /* synthetic */ String e;
        private y f;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        k(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, android.content.Context r4, java.lang.String r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.f4344c = r3
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
                r2.d = r3
                r2.e = r5
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.k.<init>(com.bytedance.android.live.l.c, android.content.Context, java.lang.String, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            k kVar = new k(this.f4344c, this.d, this.e, dVar2);
            kVar.f = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return kVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((k) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), k.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object a2 = kotlin.coroutines.a.b.a();
            int i = this.f4343b;
            if (i == 0) {
                p.a(obj);
                y yVar = this.f;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.f4344c;
                Context context = this.d;
                String str = this.e;
                this.f4342a = yVar;
                this.f4343b = 1;
                obj = authFunctionCoroutineWrapper.b(context, str, this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            return obj;
        }
    }

    final /* synthetic */ Object a(AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, Context context, String str, kotlin.coroutines.d<? super UserSelection> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new k(authFunctionCoroutineWrapper, context2, str, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$showDouyinAccountCreateDialog$2", f = "AuthController.kt", i = {0}, l = {191}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    /* renamed from: com.bytedance.android.live.l.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class l extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super UserSelection>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4345a;

        /* renamed from: b, reason: collision with root package name */
        int f4346b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AuthFunctionCoroutineWrapper f4347c;
        final /* synthetic */ Context d;
        final /* synthetic */ String e;
        private y f;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        l(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, android.content.Context r4, java.lang.String r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.f4347c = r3
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
                r2.d = r3
                r2.e = r5
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.l.<init>(com.bytedance.android.live.l.c, android.content.Context, java.lang.String, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            l lVar = new l(this.f4347c, this.d, this.e, dVar2);
            lVar.f = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return lVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((l) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), l.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object a2 = kotlin.coroutines.a.b.a();
            int i = this.f4346b;
            if (i == 0) {
                p.a(obj);
                y yVar = this.f;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.f4347c;
                Context context = this.d;
                String str = this.e;
                this.f4345a = yVar;
                this.f4346b = 1;
                obj = authFunctionCoroutineWrapper.a(context, str, this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            return obj;
        }
    }

    final /* synthetic */ Object b(AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, Context context, String str, kotlin.coroutines.d<? super UserSelection> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new l(authFunctionCoroutineWrapper, context2, str, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$bindDouyinAccountByPhoneNumberFinal$2", f = "AuthController.kt", i = {0, 1, 2}, l = {196, 197, 199}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext"}, s = {"L$0", "L$0", "L$0"})
    /* renamed from: com.bytedance.android.live.l.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super ab>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4315a;

        /* renamed from: b, reason: collision with root package name */
        Object f4316b;

        /* renamed from: c, reason: collision with root package name */
        int f4317c;
        final /* synthetic */ AuthFunctionCoroutineWrapper d;
        final /* synthetic */ TokenRefreshCallbackWrapper e;
        final /* synthetic */ Context f;
        private y g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        b(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r4, android.content.Context r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r0 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r4 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r4
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.content.Context r5 = (android.content.Context) r5
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.d = r3
                r2.e = r4
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
                r2.f = r3
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.b.<init>(com.bytedance.android.live.l.c, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, android.content.Context, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            b bVar = new b(this.d, this.e, this.f, dVar2);
            bVar.g = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return bVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((b) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), b.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        public final Object invokeSuspend(Object obj) {
            y yVar;
            TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper;
            Object a2 = kotlin.coroutines.a.b.a();
            int i = this.f4317c;
            if (i == 0) {
                p.a(obj);
                yVar = this.g;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.d;
                this.f4315a = yVar;
                this.f4317c = 1;
                obj = authFunctionCoroutineWrapper.k(this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            p.a(obj);
                            return ab.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tokenRefreshCallbackWrapper = (TokenRefreshCallbackWrapper) ZeusTransformUtils.preCheckCast(this.f4316b, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite");
                    p.a(obj);
                    tokenRefreshCallbackWrapper.onSuccess((TokenInfoWrapper) ZeusTransformUtils.preCheckCast(obj, TokenInfoWrapper.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }
                yVar = (y) ZeusTransformUtils.preCheckCast(this.f4315a, y.class, "com.byted.broadcast.lite");
                p.a(obj);
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper2 = this.e;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper2 = this.d;
                this.f4315a = yVar;
                this.f4316b = tokenRefreshCallbackWrapper2;
                this.f4317c = 2;
                Object m = authFunctionCoroutineWrapper2.m(this);
                if (m == a2) {
                    return a2;
                }
                tokenRefreshCallbackWrapper = tokenRefreshCallbackWrapper2;
                obj = m;
                tokenRefreshCallbackWrapper.onSuccess((TokenInfoWrapper) ZeusTransformUtils.preCheckCast(obj, TokenInfoWrapper.class, "com.byted.broadcast.lite"));
                return ab.a;
            }
            AuthController authController = AuthController.f4310a;
            Context context = this.f;
            AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper3 = this.d;
            TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper3 = this.e;
            this.f4315a = yVar;
            this.f4317c = 3;
            if (authController.d(context, authFunctionCoroutineWrapper3, tokenRefreshCallbackWrapper3, this) == a2) {
                return a2;
            }
            return ab.a;
        }
    }

    final /* synthetic */ Object b(Context context, AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper, kotlin.coroutines.d<? super ab> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Object a2 = kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.c(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new b(authFunctionCoroutineWrapper, (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(tokenRefreshCallbackWrapper, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), context2, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
        return a2 == kotlin.coroutines.a.b.a() ? a2 : ab.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$createDouyinAccountFinal$2", f = "AuthController.kt", i = {0, 1, 2}, l = {204, 205, 207}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext"}, s = {"L$0", "L$0", "L$0"})
    /* renamed from: com.bytedance.android.live.l.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super ab>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4321a;

        /* renamed from: b, reason: collision with root package name */
        Object f4322b;

        /* renamed from: c, reason: collision with root package name */
        int f4323c;
        final /* synthetic */ AuthFunctionCoroutineWrapper d;
        final /* synthetic */ TokenRefreshCallbackWrapper e;
        final /* synthetic */ Context f;
        private y g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        d(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r4, android.content.Context r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r0 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r4 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r4
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.content.Context r5 = (android.content.Context) r5
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.d = r3
                r2.e = r4
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
                r2.f = r3
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.d.<init>(com.bytedance.android.live.l.c, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, android.content.Context, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            d dVar3 = new d(this.d, this.e, this.f, dVar2);
            dVar3.g = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return dVar3;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((d) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), d.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        public final Object invokeSuspend(Object obj) {
            y yVar;
            TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper;
            Object a2 = kotlin.coroutines.a.b.a();
            int i = this.f4323c;
            if (i == 0) {
                p.a(obj);
                yVar = this.g;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper = this.d;
                this.f4321a = yVar;
                this.f4323c = 1;
                obj = authFunctionCoroutineWrapper.j(this);
                if (obj == a2) {
                    return a2;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            p.a(obj);
                            return ab.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tokenRefreshCallbackWrapper = (TokenRefreshCallbackWrapper) ZeusTransformUtils.preCheckCast(this.f4322b, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite");
                    p.a(obj);
                    tokenRefreshCallbackWrapper.onSuccess((TokenInfoWrapper) ZeusTransformUtils.preCheckCast(obj, TokenInfoWrapper.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }
                yVar = (y) ZeusTransformUtils.preCheckCast(this.f4321a, y.class, "com.byted.broadcast.lite");
                p.a(obj);
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper2 = this.e;
                AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper2 = this.d;
                this.f4321a = yVar;
                this.f4322b = tokenRefreshCallbackWrapper2;
                this.f4323c = 2;
                Object m = authFunctionCoroutineWrapper2.m(this);
                if (m == a2) {
                    return a2;
                }
                tokenRefreshCallbackWrapper = tokenRefreshCallbackWrapper2;
                obj = m;
                tokenRefreshCallbackWrapper.onSuccess((TokenInfoWrapper) ZeusTransformUtils.preCheckCast(obj, TokenInfoWrapper.class, "com.byted.broadcast.lite"));
                return ab.a;
            }
            AuthController authController = AuthController.f4310a;
            Context context = this.f;
            AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper3 = this.d;
            TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper3 = this.e;
            this.f4321a = yVar;
            this.f4323c = 3;
            if (authController.d(context, authFunctionCoroutineWrapper3, tokenRefreshCallbackWrapper3, this) == a2) {
                return a2;
            }
            return ab.a;
        }
    }

    final /* synthetic */ Object c(Context context, AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper, kotlin.coroutines.d<? super ab> dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Object a2 = kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.c(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new d(authFunctionCoroutineWrapper, (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(tokenRefreshCallbackWrapper, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), context2, null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
        return a2 == kotlin.coroutines.a.b.a() ? a2 : ab.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "com.bytedance.android.live.util.AuthController$doDouyinAuthFinal$2", f = "AuthController.kt", i = {0, 1, 2}, l = {212, 213, 214}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext"}, s = {"L$0", "L$0", "L$0"})
    /* renamed from: com.bytedance.android.live.l.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f extends kotlin.coroutines.jvm.internal.k implements Function2<y, kotlin.coroutines.d<? super ab>, Object> {

        /* renamed from: a, reason: collision with root package name */
        Object f4327a;

        /* renamed from: b, reason: collision with root package name */
        Object f4328b;

        /* renamed from: c, reason: collision with root package name */
        int f4329c;
        final /* synthetic */ AuthFunctionCoroutineWrapper d;
        final /* synthetic */ Context e;
        final /* synthetic */ TokenRefreshCallbackWrapper f;
        private y g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        f(com.bytedance.android.live.util.AuthFunctionCoroutineWrapper r3, android.content.Context r4, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r5, kotlin.coroutines.d r6) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r0 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r5 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r5
                java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                kotlin.coroutines.d r6 = (kotlin.coroutines.d) r6
                r2.d = r3
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
                r2.e = r3
                r2.f = r5
                r3 = 2
                r2.<init>(r3, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.f.<init>(com.bytedance.android.live.l.c, android.content.Context, com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper, kotlin.coroutines.d):void");
        }

        public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
            kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(dVar2, "completion");
            f fVar = new f(this.d, this.e, this.f, dVar2);
            fVar.g = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
            return fVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((f) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), f.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.a.b.a()
                int r1 = r9.f4329c
                r2 = 3
                r3 = 2
                r4 = 1
                java.lang.String r5 = "com.byted.broadcast.lite"
                if (r1 == 0) goto L50
                if (r1 == r4) goto L42
                if (r1 == r3) goto L34
                if (r1 != r2) goto L2c
                java.lang.Object r0 = r9.f4328b
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper> r1 = com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r5)
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r0 = (com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper) r0
                java.lang.Object r1 = r9.f4327a
                java.lang.Class<kotlinx.coroutines.y> r2 = kotlinx.coroutines.y.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r5)
                kotlinx.coroutines.y r1 = (kotlinx.coroutines.y) r1
                kotlin.p.a(r10)
                goto La5
            L2c:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L34:
                java.lang.Object r1 = r9.f4327a
                java.lang.Class<kotlinx.coroutines.y> r3 = kotlinx.coroutines.y.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r5)
                kotlinx.coroutines.y r1 = (kotlinx.coroutines.y) r1
                kotlin.p.a(r10)
                goto L84
            L42:
                java.lang.Object r1 = r9.f4327a
                java.lang.Class<kotlinx.coroutines.y> r4 = kotlinx.coroutines.y.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r5)
                kotlinx.coroutines.y r1 = (kotlinx.coroutines.y) r1
                kotlin.p.a(r10)
                goto L69
            L50:
                kotlin.p.a(r10)
                kotlinx.coroutines.y r10 = r9.g
                com.bytedance.android.live.l.a r1 = com.bytedance.android.live.util.AuthController.f4310a
                com.bytedance.android.live.l.c r6 = r9.d
                android.content.Context r7 = r9.e
                r9.f4327a = r10
                r9.f4329c = r4
                java.lang.Object r1 = r1.a(r6, r7, r9)
                if (r1 != r0) goto L66
                return r0
            L66:
                r8 = r1
                r1 = r10
                r10 = r8
            L69:
                java.lang.Class<java.lang.Boolean> r4 = java.lang.Boolean.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r4, r5)
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto Lc6
                com.bytedance.android.live.l.c r10 = r9.d
                r9.f4327a = r1
                r9.f4329c = r3
                java.lang.Object r10 = r10.b(r9)
                if (r10 != r0) goto L84
                return r0
            L84:
                java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r3, r5)
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto Lb1
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r10 = r9.f
                com.bytedance.android.live.l.c r3 = r9.d
                r9.f4327a = r1
                r9.f4328b = r10
                r9.f4329c = r2
                java.lang.Object r1 = r3.m(r9)
                if (r1 != r0) goto La3
                return r0
            La3:
                r0 = r10
                r10 = r1
            La5:
                java.lang.Class<com.bytedance.android.livehostapi.platform.TokenInfoWrapper> r1 = com.bytedance.android.livehostapi.platform.TokenInfoWrapper.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r1, r5)
                com.bytedance.android.livehostapi.platform.TokenInfoWrapper r10 = (com.bytedance.android.livehostapi.platform.TokenInfoWrapper) r10
                r0.onSuccess(r10)
                goto Lda
            Lb1:
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r10 = r9.f
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "auth failed code 1"
                r0.<init>(r1)
                java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r5)
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                r10.onFailed(r0)
                goto Lda
            Lc6:
                com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper r10 = r9.f
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "auth failed code 2"
                r0.<init>(r1)
                java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r5)
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                r10.onFailed(r0)
            Lda:
                kotlin.ab r10 = kotlin.ab.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.util.AuthController.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    final /* synthetic */ Object d(Context context, AuthFunctionCoroutineWrapper authFunctionCoroutineWrapper, TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper, kotlin.coroutines.d<? super ab> dVar) {
        Object a2 = kotlinx.coroutines.c.a((kotlin.coroutines.g) ZeusTransformUtils.preCheckCast(ak.b(), kotlin.coroutines.g.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new f(authFunctionCoroutineWrapper, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(tokenRefreshCallbackWrapper, TokenRefreshCallbackWrapper.class, "com.byted.broadcast.lite"), null), Function2.class, "com.byted.broadcast.lite"), (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite"));
        return a2 == kotlin.coroutines.a.b.a() ? a2 : ab.a;
    }

    public final void a(IHostAuthFunction iHostAuthFunction) {
        IHostAuthFunction iHostAuthFunction2 = (IHostAuthFunction) ZeusTransformUtils.wrapperContextForParams(iHostAuthFunction, IHostAuthFunction.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHostAuthFunction2, "authFunction");
        f4311b = iHostAuthFunction2;
    }
}
