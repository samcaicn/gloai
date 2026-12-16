package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.AbsOpenMethod;
import com.bytedance.android.annie.bridge.method.abs.OpenParamModel;
import com.bytedance.android.annie.bridge.method.abs.OpenResultModel;
import com.bytedance.android.annie.c.fragment.AnnieFragmentManager;
import com.bytedance.android.annie.card.ContainerInitialPropsManager;
import com.bytedance.android.annie.service.scheme.AnnieSchemeHandlerService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.o;

/* compiled from: OpenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u0002H\u0002J\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0002H\u0002J$\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0002J\u0019\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000fH\u0094\u0002J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/OpenMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsOpenMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/OpenParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/OpenResultModel;", "hybridComponent", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", "checkParams", "", "params", "closeContainer", "getRealReplaceType", "", "handleBrowser", "callContext", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "handleInnerSchema", "handleOpenStatusChange", NotificationCompat.CATEGORY_STATUS, "Lcom/bytedance/android/annie/bridge/method/OpenActionStatus;", "errorMessage", "invoke", "context", "registerInitialPropsTag", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OpenMethod extends AbsOpenMethod<OpenParamModel, OpenResultModel> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1209a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final List<String> f1210c = kotlin.collections.s.b(new String[]{"alwaysCloseAfterOpen", "alwaysCloseBeforeOpen", "onlyCloseAfterOpenSucceed"});

    /* renamed from: b, reason: collision with root package name */
    private final IHybridComponent f1211b;

    public OpenMethod(IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHybridComponent2, "hybridComponent");
        this.f1211b = iHybridComponent2;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((OpenParamModel) ZeusTransformUtils.preCheckCast(obj, OpenParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(OpenParamModel openParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        Object f;
        kotlin.jvm.internal.l.d(openParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        try {
            o.a aVar = kotlin.o.a;
            a(openParamModel);
            f = kotlin.o.f(kotlin.ab.a);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            f = kotlin.o.f(kotlin.p.a(th));
        }
        Throwable c2 = kotlin.o.c(f);
        if (c2 != null) {
            OpenResultModel openResultModel = new OpenResultModel();
            openResultModel.a(c2.getMessage());
            openResultModel.a(OpenResultModel.a.InvalidParam);
            finishWithResult(openResultModel);
            return;
        }
        a(this, OpenActionStatus.BEFORE_OPEN, openParamModel, null, 4, null);
        if (kotlin.jvm.internal.l.a(openParamModel.getE(), true)) {
            a(OpenActionStatus.AFTER_OPEN, openParamModel, b(openParamModel, gVar));
        } else {
            a(OpenActionStatus.AFTER_OPEN, openParamModel, a(gVar, openParamModel));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r0.contains(r5) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.annie.bridge.method.abs.OpenParamModel r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getF1088a()
            java.lang.Class<java.lang.CharSequence> r1 = java.lang.CharSequence.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 0
            r3 = 1
            if (r0 == 0) goto L1b
            boolean r0 = kotlin.e.n.a(r0)
            if (r0 == 0) goto L19
            goto L1b
        L19:
            r0 = 0
            goto L1c
        L1b:
            r0 = 1
        L1c:
            r0 = r0 ^ r3
            if (r0 == 0) goto L4e
            java.lang.String r0 = r5.getF1090c()
            if (r0 == 0) goto L36
            java.util.List<java.lang.String> r0 = com.bytedance.android.annie.bridge.method.OpenMethod.f1210c
            java.lang.String r5 = r5.getF1090c()
            if (r5 != 0) goto L30
            kotlin.jvm.internal.l.a()
        L30:
            boolean r5 = r0.contains(r5)
            if (r5 == 0) goto L37
        L36:
            r1 = 1
        L37:
            if (r1 == 0) goto L3a
            return
        L3a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "replaceType is not valid"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r2)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            throw r5
        L4e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "url is null or empty"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r2)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.bridge.method.OpenMethod.a(com.bytedance.android.annie.bridge.method.abs.u):void");
    }

    private final String b(OpenParamModel openParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        try {
            o.a aVar = kotlin.o.a;
            String f1088a = openParamModel.getF1088a();
            if (f1088a == null) {
                kotlin.jvm.internal.l.a();
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(f1088a));
            intent.addFlags(268435456);
            intent.addCategory("android.intent.category.BROWSABLE");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "callContext.context");
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveActivity != null) {
                intent.setClassName(resolveActivity.activityInfo.packageName, resolveActivity.activityInfo.name);
                ZeusTransformUtils.startActivity(context, intent, "com.byted.broadcast.lite");
            } else {
                ZeusTransformUtils.startActivity(context, intent, "com.byted.broadcast.lite");
            }
            return null;
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            Throwable c2 = kotlin.o.c(kotlin.o.f(kotlin.p.a(th)));
            if (c2 != null) {
                return c2.getMessage();
            }
            return null;
        }
    }

    private final String b(OpenParamModel openParamModel) {
        if (openParamModel != null && openParamModel.getD() != null) {
            String uuid = UUID.randomUUID().toString();
            kotlin.jvm.internal.l.b(uuid, "UUID.randomUUID().toString()");
            ContainerInitialPropsManager.f1363a.a(uuid, openParamModel.getD());
            String f1088a = openParamModel.getF1088a();
            if (f1088a == null) {
                kotlin.jvm.internal.l.a();
            }
            String uri = Uri.parse(f1088a).buildUpon().appendQueryParameter("__initialProps_data_key", uuid).build().toString();
            kotlin.jvm.internal.l.b(uri, "Uri.parse(params.url!!).…psKey).build().toString()");
            return uri;
        }
        String f1088a2 = openParamModel.getF1088a();
        if (f1088a2 == null) {
            kotlin.jvm.internal.l.a();
        }
        return f1088a2;
    }

    private final String a(com.bytedance.ies.web.jsbridge2.g gVar, OpenParamModel openParamModel) {
        try {
            o.a aVar = kotlin.o.a;
            AnnieSchemeHandlerService annieSchemeHandlerService = AnnieSchemeHandlerService.f1876a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "callContext.context");
            Uri parse = Uri.parse(b(openParamModel));
            kotlin.jvm.internal.l.b(parse, "Uri.parse(registerInitialPropsTag(params))");
            if (annieSchemeHandlerService.a(context, parse)) {
                return null;
            }
            return "not schema handler";
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            Throwable c2 = kotlin.o.c(kotlin.o.f(kotlin.p.a(th)));
            if (c2 != null) {
                return c2.getMessage();
            }
            return null;
        }
    }

    private final String c(OpenParamModel openParamModel) {
        if ((!kotlin.jvm.internal.l.a(openParamModel.getF1089b(), true)) || kotlin.jvm.internal.l.a(openParamModel.getE(), true)) {
            return null;
        }
        return (openParamModel.getF1090c() == null || kotlin.jvm.internal.l.a(openParamModel.getF1090c(), "onlyCloseAfterOpenSucceed")) ? "onlyCloseAfterOpenSucceed" : kotlin.jvm.internal.l.a(openParamModel.getF1090c(), "alwaysCloseAfterOpen") ? "alwaysCloseAfterOpen" : "alwaysCloseBeforeOpen";
    }

    static /* synthetic */ void a(OpenMethod openMethod, OpenActionStatus openActionStatus, OpenParamModel openParamModel, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        openMethod.a(openActionStatus, openParamModel, str);
    }

    private final void a(OpenActionStatus openActionStatus, OpenParamModel openParamModel, String str) {
        int i = t.f1212a[openActionStatus.ordinal()];
        if (i == 1) {
            if (kotlin.jvm.internal.l.a(c(openParamModel), "alwaysCloseBeforeOpen")) {
                a();
            }
        } else {
            if (i != 2) {
                return;
            }
            String c2 = c(openParamModel);
            if (kotlin.jvm.internal.l.a(c2, "onlyCloseAfterOpenSucceed") && str == null) {
                a();
            } else if (kotlin.jvm.internal.l.a(c2, "alwaysCloseAfterOpen")) {
                a();
            }
            if (str == null) {
                finishWithSuccess();
            } else {
                finishWithFailure();
            }
        }
    }

    private final void a() {
        AnnieFragmentManager.a(this.f1211b.c());
    }

    /* compiled from: OpenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/OpenMethod$Companion;", "", "()V", "CLOSE_AFTER_OPEN", "", "CLOSE_AFTER_OPEN_SUCCESS", "CLOSE_BEFORE_OPEN", "METHOD_NAME", "UN_HANDLE_SCHEMA", "VALID_OPEN_TYPES", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.s$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
