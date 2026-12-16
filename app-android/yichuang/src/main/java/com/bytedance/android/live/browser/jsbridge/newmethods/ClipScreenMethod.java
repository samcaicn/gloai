package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.browser.jsbridge.newmethods.ClipScreenResultModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ClipScreenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0019\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0013H\u0094\u0002J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/AbsClipScreenMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenParamModel;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "getView", "()Landroid/view/View;", "setView", "checkAndSaveImage", "", "context", "Landroid/content/Context;", "params", "getResult", "isSuccess", "", "invoke", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "screenShotAndSaveImage", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ClipScreenMethod extends AbsClipScreenMethod<ClipScreenParamModel, ClipScreenResultModel> {

    /* renamed from: a, reason: collision with root package name */
    private View f3009a;

    public ClipScreenMethod(View view) {
        this.f3009a = view;
    }

    public static final /* synthetic */ void a(ClipScreenMethod clipScreenMethod, Context context, ClipScreenParamModel clipScreenParamModel) {
        clipScreenMethod.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), clipScreenParamModel);
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((ClipScreenParamModel) ZeusTransformUtils.preCheckCast(obj, ClipScreenParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(ClipScreenParamModel clipScreenParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(clipScreenParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        if (clipScreenParamModel.getF3013a() == null || clipScreenParamModel.getF3014b() == null || clipScreenParamModel.getF3015c() == null || clipScreenParamModel.getD() == null || this.f3009a == null) {
            finishWithResult(a(false));
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context.context");
        a(context, clipScreenParamModel);
    }

    private final void a(Context context, ClipScreenParamModel clipScreenParamModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.ad.d.b(context2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"})) {
            b(context2, clipScreenParamModel);
        } else {
            com.bytedance.android.livesdk.ad.f.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.ad.b.f) ZeusTransformUtils.preCheckCast(new a(this, context2, clipScreenParamModel), com.bytedance.android.livesdk.ad.b.f.class, "com.byted.broadcast.lite"), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"});
        }
    }

    /* compiled from: ClipScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"com/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenMethod$checkAndSaveImage$1", "Lcom/bytedance/android/livesdk/permission/interfaces/IPermissionRequestListener;", "onPermissionDenied", "", "permissions", "", "", "([Ljava/lang/String;)V", "onPermissionGrant", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.n$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements com.bytedance.android.livesdk.ad.b.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClipScreenMethod f3010a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f3011b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ClipScreenParamModel f3012c;

        a(ClipScreenMethod clipScreenMethod, Context context, ClipScreenParamModel clipScreenParamModel) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f3010a = clipScreenMethod;
            this.f3011b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.f3012c = clipScreenParamModel;
        }

        public void a(String... strArr) {
            kotlin.jvm.internal.l.d(strArr, "permissions");
            ClipScreenMethod.a(this.f3010a, this.f3011b, this.f3012c);
        }

        public void b(String... strArr) {
            kotlin.jvm.internal.l.d(strArr, "permissions");
            ClipScreenMethod clipScreenMethod = this.f3010a;
            ClipScreenResultModel a2 = clipScreenMethod.a(false);
            ClipScreenResultModel.a f3017b = a2.getF3017b();
            if (f3017b != null) {
                f3017b.a((Integer) 2);
            }
            clipScreenMethod.finishWithResult(a2);
        }
    }

    private final void b(Context context, ClipScreenParamModel clipScreenParamModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.utils.ay.b(0);
        com.bytedance.android.livesdk.an.b bVar = com.bytedance.android.livesdk.an.b.a;
        View view = this.f3009a;
        Double f3013a = clipScreenParamModel.getF3013a();
        if (f3013a == null) {
            kotlin.jvm.internal.l.a();
        }
        int b2 = com.bytedance.android.live.core.utils.ay.b((float) f3013a.doubleValue());
        Double f3014b = clipScreenParamModel.getF3014b();
        if (f3014b == null) {
            kotlin.jvm.internal.l.a();
        }
        int b3 = com.bytedance.android.live.core.utils.ay.b((float) f3014b.doubleValue());
        Double f3015c = clipScreenParamModel.getF3015c();
        if (f3015c == null) {
            kotlin.jvm.internal.l.a();
        }
        int b4 = com.bytedance.android.live.core.utils.ay.b((float) f3015c.doubleValue());
        Double d = clipScreenParamModel.getD();
        if (d == null) {
            kotlin.jvm.internal.l.a();
        }
        Uri a2 = bVar.a(context2, "clip_screen_method", view, b2, b3, b4, com.bytedance.android.live.core.utils.ay.b((float) d.doubleValue()));
        if (a2 != null) {
            ClipScreenResultModel a3 = a(true);
            ClipScreenResultModel.a f3017b = a3.getF3017b();
            if (f3017b != null) {
                f3017b.a((Integer) 1);
                f3017b.a(a2.toString());
            }
            finishWithResult(a3);
            return;
        }
        finishWithResult(a(false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClipScreenResultModel a(boolean z) {
        ClipScreenResultModel clipScreenResultModel = new ClipScreenResultModel();
        clipScreenResultModel.a(z ? ClipScreenResultModel.b.Success : ClipScreenResultModel.b.Failed);
        clipScreenResultModel.a(new ClipScreenResultModel.a());
        return clipScreenResultModel;
    }
}
