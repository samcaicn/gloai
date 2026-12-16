package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.ProgressDialog;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.api.UploadApi;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.SingleConverter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* compiled from: UploadScreenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000  2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0003 !\"B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0019\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0094\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0014J\u0018\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001cR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Result;", "()V", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mProgressDialog", "Landroid/app/ProgressDialog;", "offlineResourceInterceptor", "Lcom/bytedance/android/live/browser/offline/LiveOfflineResourceInterceptor;", "getOfflineResourceInterceptor", "()Lcom/bytedance/android/live/browser/offline/LiveOfflineResourceInterceptor;", "offlineResourceInterceptor$delegate", "Lkotlin/Lazy;", "hideProgressDialog", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onError", "data", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Data;", "onSuccess", "onTerminate", "onUploadPhoto", "uri", "", "filepath", "upload", "filePath", "Companion", "Data", "Result", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.br, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class UploadScreenMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, c> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2955a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Disposable f2956b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.g f2957c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.f2964a, Function0.class, "com.byted.broadcast.lite"));
    private ProgressDialog d;

    public final com.bytedance.android.live.browser.offline.c a() {
        return (com.bytedance.android.live.browser.offline.c) ZeusTransformUtils.preCheckCast(this.f2957c.a(), com.bytedance.android.live.browser.offline.c.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u0003*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u00012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lio/reactivex/Flowable;", "", "kotlin.jvm.PlatformType", "throwableFlowable", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.br$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T, R> implements Function<Flowable<Throwable>, org.a.b<?>> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f2965a = new e();

        e() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Flowable) ZeusTransformUtils.preCheckCast(obj, Flowable.class, "com.byted.broadcast.lite"));
        }

        public final Flowable<Object> a(Flowable<Throwable> flowable) {
            kotlin.jvm.internal.l.d(flowable, "throwableFlowable");
            return flowable.flatMap((Function) ZeusTransformUtils.preCheckCast(new Function<T, org.a.b<? extends R>>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.br.e.1
                public /* synthetic */ Object apply(Object obj) {
                    return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public final Flowable<Object> a(Throwable th) {
                    return Flowable.error(th);
                }
            }, Function.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: UploadScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Companion;", "", "()V", "SHOW", "", "TAG", "UPLOAD", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.br$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final /* synthetic */ void a(UploadScreenMethod uploadScreenMethod, Disposable disposable) {
        uploadScreenMethod.f2956b = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    /* compiled from: UploadScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/offline/LiveOfflineResourceInterceptor;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.br$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.live.browser.offline.c> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f2964a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.browser.offline.c invoke() {
            return new com.bytedance.android.live.browser.offline.c();
        }
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String optString = jSONObject.optString("scene");
        b bVar = new b();
        String a2 = com.bytedance.android.livesdk.utils.j.a.a();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            a(bVar);
            com.bytedance.android.live.core.b.a.e("UploadScreenMethod", "path is null");
            return;
        }
        if (optString == null) {
            return;
        }
        int hashCode = optString.hashCode();
        if (hashCode != -838595071) {
            if (hashCode == 3529469 && optString.equals("show")) {
                b bVar2 = new b();
                bVar2.b(a().b(a2));
                b(bVar2);
                com.bytedance.android.live.core.b.a.c("UploadScreenMethod", "show finish success");
                return;
            }
            return;
        }
        if (optString.equals("upload")) {
            a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        ProgressDialog progressDialog = this.d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(b bVar) {
        finishWithResult(new c(1, 1, "失败", bVar));
    }

    private final void b(b bVar) {
        finishWithResult(new c(1, 0, "成功", bVar));
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "filePath");
        File file = new File(str);
        if (!file.exists()) {
            a(new b());
            com.bytedance.android.live.core.b.a.e("UploadScreenMethod", "upload error,file is not exist");
            return;
        }
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", (TypedOutput) ZeusTransformUtils.preCheckCast(new TypedFile("multipart/form-data", file), TypedOutput.class, "com.byted.broadcast.lite"));
        if (this.d == null) {
            com.bytedance.ies.web.jsbridge2.g callContext = getCallContext();
            kotlin.jvm.internal.l.b(callContext, "callContext");
            ProgressDialog progressDialog = new ProgressDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(callContext.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            this.d = progressDialog;
            if (progressDialog != null) {
                progressDialog.setMessage((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_uploading_live_pic, "string", "ttlive_live_uploading_live_pic")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            ProgressDialog progressDialog2 = this.d;
            if (progressDialog2 != null) {
                progressDialog2.setCancelable(false);
            }
        }
        ProgressDialog progressDialog3 = this.d;
        if (progressDialog3 != null && !progressDialog3.isShowing()) {
            progressDialog3.show();
        }
        ((com.bytedance.android.livesdk.utils.c.d) ZeusTransformUtils.preCheckCast(((UploadApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(UploadApi.class), UploadApi.class, "com.byted.broadcast.lite")).upload((TypedOutput) ZeusTransformUtils.preCheckCast(multipartTypedOutput, TypedOutput.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.e.a(), SingleConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.utils.c.d.class, "com.byted.broadcast.lite")).a((Function) ZeusTransformUtils.preCheckCast(e.f2965a, Function.class, "com.byted.broadcast.lite")).subscribe((SingleObserver) ZeusTransformUtils.preCheckCast(new f(str), SingleObserver.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: UploadScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$upload$3", "Lio/reactivex/SingleObserver;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/user/UploadResult;", "onError", "", "e", "", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "onSuccess", "response", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.br$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements SingleObserver<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2968b;

        f(String str) {
            this.f2968b = str;
        }

        public /* synthetic */ void onSuccess(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public void onSubscribe(Disposable d) {
            Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(disposable, "d");
            UploadScreenMethod.a(UploadScreenMethod.this, disposable);
        }

        public void onError(Throwable e) {
            kotlin.jvm.internal.l.d(e, "e");
            UploadScreenMethod.this.a(new b());
            com.bytedance.android.live.core.b.a.b("UploadScreenMethod", "upload error", e);
            UploadScreenMethod.this.b();
        }

        public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            UploadScreenMethod uploadScreenMethod = UploadScreenMethod.this;
            com.bytedance.android.live.base.model.user.j jVar = (com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite");
            uploadScreenMethod.a(jVar != null ? jVar.a() : null, this.f2968b);
            StringBuilder sb = new StringBuilder();
            sb.append("upload success,uri is ");
            com.bytedance.android.live.base.model.user.j jVar2 = (com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite");
            sb.append(jVar2 != null ? jVar2.a() : null);
            com.bytedance.android.live.core.b.a.c("UploadScreenMethod", sb.toString());
            UploadScreenMethod.this.b();
        }
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str2, "filepath");
        b bVar = new b();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            a(bVar);
            return;
        }
        bVar.a(str);
        bVar.b(str2);
        b(bVar);
    }

    public void onTerminate() {
        Disposable disposable = this.f2956b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* compiled from: UploadScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Data;", "", "()V", "localImg", "", "getLocalImg", "()Ljava/lang/String;", "setLocalImg", "(Ljava/lang/String;)V", "localUrl", "getLocalUrl", "setLocalUrl", "uri", "getUri", "setUri", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.br$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("uri")
        private String f2958a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("local_url")
        private String f2959b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("local_img")
        private String f2960c;

        public final void a(String str) {
            this.f2958a = str;
        }

        public final void b(String str) {
            this.f2960c = str;
        }
    }

    /* compiled from: UploadScreenMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u0007\b\u0016¢\u0006\u0002\u0010\nR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Result;", "", "code", "", NotificationCompat.CATEGORY_STATUS, "statusMsg", "", "data", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Data;", "(IILjava/lang/String;Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Data;)V", "()V", "getCode", "()Ljava/lang/Integer;", "setCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getData", "()Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Data;", "setData", "(Lcom/bytedance/android/live/browser/jsbridge/newmethods/UploadScreenMethod$Data;)V", "getStatus", "setStatus", "getStatusMsg", "()Ljava/lang/String;", "setStatusMsg", "(Ljava/lang/String;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.br$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("code")
        private Integer f2961a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName(NotificationCompat.CATEGORY_STATUS)
        private Integer f2962b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("status_msg")
        private String f2963c;

        @SerializedName("data")
        private b d;

        public c(int i, int i2, String str, b bVar) {
            kotlin.jvm.internal.l.d(str, "statusMsg");
            kotlin.jvm.internal.l.d(bVar, "data");
            this.f2961a = Integer.valueOf(i);
            this.f2962b = Integer.valueOf(i2);
            this.f2963c = str;
            this.d = bVar;
        }

        public c() {
        }
    }
}
