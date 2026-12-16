package com.bytedance.android.annie.bridge.method;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.depend.IHostNetworkDepend;
import com.bytedance.android.annie.service.network.DefaultHostNetworkDependImpl;
import com.bytedance.android.annie.service.network.IStreamResponseCallback;
import com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils;
import com.bytedance.android.annie.util.Md5Utils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.o;

/* compiled from: DownloadFileMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0016\u0017B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u0019\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0014H\u0094\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod$DownloadFileParamModel;", "", "container", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", "getContainer", "()Lcom/bytedance/android/annie/api/card/IHybridComponent;", "getCacheDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "getNetworkDependInstance", "Lcom/bytedance/android/annie/depend/IHostNetworkDepend;", "handDownloadFile", "", "downloadParams", "invoke", "model", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "DownloadFileParamModel", "DownloadFileResModel", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DownloadFileMethod extends com.bytedance.ies.web.jsbridge2.e<a, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final IHybridComponent f1134a;

    public void onTerminate() {
    }

    /* renamed from: a, reason: from getter */
    public final IHybridComponent getF1134a() {
        return this.f1134a;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public DownloadFileMethod(IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHybridComponent2, "container");
        this.f1134a = iHybridComponent2;
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(aVar, "model");
        kotlin.jvm.internal.l.d(gVar, "context");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(aVar.getF1135a(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            b bVar = new b();
            bVar.a(b.a.Failed);
            bVar.a("url  is  null");
            finishWithResult(bVar);
            return;
        }
        if (ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context.context");
            a(context, aVar);
        } else {
            if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context2 != null) {
                    ActivityCompat.requestPermissions((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 200);
                    return;
                }
                throw new kotlin.u("null cannot be cast to non-null type android.app.Activity");
            }
            b bVar2 = new b();
            bVar2.a(b.a.Failed);
            bVar2.a("no storage permission");
            finishWithResult(bVar2);
        }
    }

    private final void a(Context context, a aVar) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(aVar.getF1135a(), CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || kotlin.e.n.a(charSequence))) {
            StringBuilder sb = new StringBuilder();
            Md5Utils md5Utils = Md5Utils.f1585a;
            String f1135a = aVar.getF1135a();
            if (f1135a == null) {
                kotlin.jvm.internal.l.a();
            }
            sb.append(md5Utils.a(f1135a));
            sb.append('_');
            sb.append(System.currentTimeMillis());
            str = sb.toString();
        } else {
            str = "base64_" + System.currentTimeMillis();
        }
        String str2 = str + '.' + aVar.getF1136b();
        File a2 = a(context2);
        String absolutePath = a2 != null ? a2.getAbsolutePath() : null;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(absolutePath, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence2 == null || kotlin.e.n.a(charSequence2)) {
            b bVar = new b();
            bVar.a(b.a.Failed);
            bVar.a("cacheDir is null");
            finishWithResult(bVar);
            return;
        }
        String str3 = absolutePath + '/' + str2;
        if (new File(str3).exists()) {
            b bVar2 = new b();
            bVar2.a(b.a.Failed);
            bVar2.a("file path already exist");
            finishWithResult(bVar2);
            return;
        }
        TTExecutors.getNormalExecutor().execute((Runnable) ZeusTransformUtils.preCheckCast(new c(this, aVar, str3, context2), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadFileMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ DownloadFileMethod f1144a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f1145b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1146c;
        final /* synthetic */ Context d;

        c(DownloadFileMethod downloadFileMethod, a aVar, String str, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f1144a = downloadFileMethod;
            this.f1145b = aVar;
            this.f1146c = str;
            this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.ies.xbridge.e eVar;
            int i = j.f1161a[this.f1144a.getF1134a().b().ordinal()];
            if (i == 1) {
                eVar = com.bytedance.ies.xbridge.e.b;
            } else if (i == 2) {
                eVar = com.bytedance.ies.xbridge.e.c;
            } else {
                eVar = com.bytedance.ies.xbridge.e.d;
            }
            XBridgeAPIRequestUtils xBridgeAPIRequestUtils = XBridgeAPIRequestUtils.f1851a;
            String f1135a = this.f1145b.getF1135a();
            if (f1135a == null) {
                kotlin.jvm.internal.l.a();
            }
            Map<String, Object> d = this.f1145b.d();
            Boolean e = this.f1145b.getE();
            if (e == null) {
                kotlin.jvm.internal.l.a();
            }
            String a2 = xBridgeAPIRequestUtils.a(f1135a, d, eVar, e.booleanValue());
            LinkedHashMap<String, String> a3 = XBridgeAPIRequestUtils.f1851a.a((Map<String, ? extends Object>) this.f1145b.c());
            a aVar = new a();
            XBridgeAPIRequestUtils xBridgeAPIRequestUtils2 = XBridgeAPIRequestUtils.f1851a;
            IStreamResponseCallback iStreamResponseCallback = (IStreamResponseCallback) ZeusTransformUtils.preCheckCast(aVar, IStreamResponseCallback.class, "com.byted.broadcast.lite");
            IHostNetworkDepend b2 = this.f1144a.b();
            Boolean e2 = this.f1145b.getE();
            xBridgeAPIRequestUtils2.a(a2, a3, iStreamResponseCallback, b2, e2 != null ? e2.booleanValue() : true);
        }

        /* compiled from: DownloadFileMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/annie/bridge/method/DownloadFileMethod$handDownloadFile$3$responseCallback$1", "Lcom/bytedance/android/annie/service/network/IStreamResponseCallback;", "handleConnection", "", "connection", "Lcom/bytedance/android/annie/service/network/AbsStreamConnection;", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.bridge.method.i$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a implements IStreamResponseCallback {
            a() {
            }

            /* compiled from: DownloadFileMethod.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.annie.bridge.method.i$c$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            static final class RunnableC0054a implements Runnable {
                RunnableC0054a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    DownloadFileMethod downloadFileMethod = c.this.f1144a;
                    b bVar = new b();
                    bVar.a(b.a.Failed);
                    bVar.a("connection failed");
                    bVar.b((Integer) 0);
                    bVar.a((Integer) 0);
                    bVar.b("");
                    downloadFileMethod.finishWithResult(bVar);
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
            
                if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() > 0) != false) goto L27;
             */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0170 A[Catch: IOException -> 0x0179, TryCatch #0 {IOException -> 0x0179, blocks: (B:69:0x016b, B:71:0x0170, B:73:0x0175), top: B:68:0x016b }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0175 A[Catch: IOException -> 0x0179, TRY_LEAVE, TryCatch #0 {IOException -> 0x0179, blocks: (B:69:0x016b, B:71:0x0170, B:73:0x0175), top: B:68:0x016b }] */
            @Override // com.bytedance.android.annie.service.network.IStreamResponseCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void a(com.bytedance.android.annie.service.network.AbsStreamConnection r15) {
                /*
                    Method dump skipped, instructions count: 382
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.bridge.method.DownloadFileMethod.c.a.a(com.bytedance.android.annie.service.network.a):void");
            }

            /* compiled from: DownloadFileMethod.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.annie.bridge.method.i$c$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            static final class b implements Runnable {

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f1150b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ int f1151c;
                final /* synthetic */ Integer d;

                b(String str, int i, Integer num) {
                    this.f1150b = str;
                    this.f1151c = i;
                    this.d = num;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object f;
                    Object f2;
                    DownloadFileMethod downloadFileMethod = c.this.f1144a;
                    b bVar = new b();
                    bVar.a(b.a.Failed);
                    String str = this.f1150b;
                    if (str == null) {
                        str = "body is null";
                    }
                    bVar.a(str);
                    try {
                        o.a aVar = kotlin.o.a;
                        f = kotlin.o.f(Integer.valueOf(this.f1151c));
                    } catch (Throwable th) {
                        o.a aVar2 = kotlin.o.a;
                        f = kotlin.o.f(kotlin.p.a(th));
                    }
                    if (kotlin.o.b(f)) {
                        f = 0;
                    }
                    bVar.b((Integer) ZeusTransformUtils.preCheckCast(f, Integer.class, "com.byted.broadcast.lite"));
                    try {
                        o.a aVar3 = kotlin.o.a;
                        f2 = kotlin.o.f(this.d);
                    } catch (Throwable th2) {
                        o.a aVar4 = kotlin.o.a;
                        f2 = kotlin.o.f(kotlin.p.a(th2));
                    }
                    if (kotlin.o.b(f2)) {
                        f2 = 0;
                    }
                    bVar.a((Integer) ZeusTransformUtils.preCheckCast(f2, Integer.class, "com.byted.broadcast.lite"));
                    bVar.b("");
                    downloadFileMethod.finishWithResult(bVar);
                }
            }

            /* compiled from: DownloadFileMethod.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.annie.bridge.method.i$c$a$c, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            static final class RunnableC0055c implements Runnable {

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f1153b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ Integer f1154c;
                final /* synthetic */ LinkedHashMap d;
                final /* synthetic */ Uri e;

                RunnableC0055c(int i, Integer num, LinkedHashMap linkedHashMap, Uri uri) {
                    this.f1153b = i;
                    this.f1154c = num;
                    this.d = linkedHashMap;
                    this.e = uri;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object f;
                    Object f2;
                    DownloadFileMethod downloadFileMethod = c.this.f1144a;
                    b bVar = new b();
                    bVar.a(b.a.Success);
                    bVar.a("Success");
                    try {
                        o.a aVar = kotlin.o.a;
                        f = kotlin.o.f(Integer.valueOf(this.f1153b));
                    } catch (Throwable th) {
                        o.a aVar2 = kotlin.o.a;
                        f = kotlin.o.f(kotlin.p.a(th));
                    }
                    if (kotlin.o.b(f)) {
                        f = 0;
                    }
                    bVar.b((Integer) ZeusTransformUtils.preCheckCast(f, Integer.class, "com.byted.broadcast.lite"));
                    try {
                        o.a aVar3 = kotlin.o.a;
                        f2 = kotlin.o.f(this.f1154c);
                    } catch (Throwable th2) {
                        o.a aVar4 = kotlin.o.a;
                        f2 = kotlin.o.f(kotlin.p.a(th2));
                    }
                    if (kotlin.o.b(f2)) {
                        f2 = 0;
                    }
                    bVar.a((Integer) ZeusTransformUtils.preCheckCast(f2, Integer.class, "com.byted.broadcast.lite"));
                    bVar.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(this.d, Map.class, "com.byted.broadcast.lite"));
                    bVar.b(String.valueOf(this.e));
                    downloadFileMethod.finishWithResult(bVar);
                }
            }

            /* compiled from: DownloadFileMethod.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.annie.bridge.method.i$c$a$d */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            static final class d implements Runnable {

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f1156b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ Integer f1157c;
                final /* synthetic */ LinkedHashMap d;

                d(int i, Integer num, LinkedHashMap linkedHashMap) {
                    this.f1156b = i;
                    this.f1157c = num;
                    this.d = linkedHashMap;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object f;
                    Object f2;
                    DownloadFileMethod downloadFileMethod = c.this.f1144a;
                    b bVar = new b();
                    bVar.a(b.a.Success);
                    bVar.a("Success");
                    try {
                        o.a aVar = kotlin.o.a;
                        f = kotlin.o.f(Integer.valueOf(this.f1156b));
                    } catch (Throwable th) {
                        o.a aVar2 = kotlin.o.a;
                        f = kotlin.o.f(kotlin.p.a(th));
                    }
                    if (kotlin.o.b(f)) {
                        f = 0;
                    }
                    bVar.b((Integer) ZeusTransformUtils.preCheckCast(f, Integer.class, "com.byted.broadcast.lite"));
                    try {
                        o.a aVar3 = kotlin.o.a;
                        f2 = kotlin.o.f(this.f1157c);
                    } catch (Throwable th2) {
                        o.a aVar4 = kotlin.o.a;
                        f2 = kotlin.o.f(kotlin.p.a(th2));
                    }
                    if (kotlin.o.b(f2)) {
                        f2 = 0;
                    }
                    bVar.a((Integer) ZeusTransformUtils.preCheckCast(f2, Integer.class, "com.byted.broadcast.lite"));
                    bVar.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(this.d, Map.class, "com.byted.broadcast.lite"));
                    bVar.b(c.this.f1146c);
                    downloadFileMethod.finishWithResult(bVar);
                }
            }

            /* compiled from: DownloadFileMethod.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.annie.bridge.method.i$c$a$e */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            static final class e implements Runnable {

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ Exception f1159b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ int f1160c;
                final /* synthetic */ Integer d;

                e(Exception exc, int i, Integer num) {
                    this.f1159b = exc;
                    this.f1160c = i;
                    this.d = num;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object f;
                    Object f2;
                    DownloadFileMethod downloadFileMethod = c.this.f1144a;
                    b bVar = new b();
                    bVar.a(b.a.Failed);
                    bVar.a(this.f1159b.getMessage());
                    try {
                        o.a aVar = kotlin.o.a;
                        f = kotlin.o.f(Integer.valueOf(this.f1160c));
                    } catch (Throwable th) {
                        o.a aVar2 = kotlin.o.a;
                        f = kotlin.o.f(kotlin.p.a(th));
                    }
                    if (kotlin.o.b(f)) {
                        f = 0;
                    }
                    bVar.b((Integer) ZeusTransformUtils.preCheckCast(f, Integer.class, "com.byted.broadcast.lite"));
                    try {
                        o.a aVar3 = kotlin.o.a;
                        Integer num = this.d;
                        f2 = kotlin.o.f(num != null ? Integer.valueOf(num.intValue()) : null);
                    } catch (Throwable th2) {
                        o.a aVar4 = kotlin.o.a;
                        f2 = kotlin.o.f(kotlin.p.a(th2));
                    }
                    if (kotlin.o.b(f2)) {
                        f2 = 0;
                    }
                    bVar.a((Integer) ZeusTransformUtils.preCheckCast(f2, Integer.class, "com.byted.broadcast.lite"));
                    downloadFileMethod.finishWithResult(bVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IHostNetworkDepend b() {
        return (IHostNetworkDepend) ZeusTransformUtils.preCheckCast(new DefaultHostNetworkDependImpl(), IHostNetworkDepend.class, "com.byted.broadcast.lite");
    }

    private final File a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        File externalCacheDir = context2.getExternalCacheDir();
        return externalCacheDir == null ? context2.getCacheDir() : externalCacheDir;
    }

    /* compiled from: DownloadFileMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR,\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R,\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR \u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR \u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\b¨\u0006 "}, d2 = {"Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod$DownloadFileParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IParamModel;", "()V", "extension", "", "getExtension", "()Ljava/lang/String;", "setExtension", "(Ljava/lang/String;)V", "header", "", "", "getHeader", "()Ljava/util/Map;", "setHeader", "(Ljava/util/Map;)V", "needCommonParams", "", "getNeedCommonParams", "()Ljava/lang/Boolean;", "setNeedCommonParams", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "params", "getParams", "setParams", "saveToAlbum", "getSaveToAlbum", "setSaveToAlbum", "url", "getUrl", "setUrl", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("url")
        private String f1135a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("extension")
        private String f1136b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("header")
        private Map<String, ? extends Object> f1137c;

        @SerializedName("params")
        private Map<String, ? extends Object> d;

        @SerializedName("needCommonParams")
        private Boolean e = true;

        @SerializedName("saveToAlbum")
        private String f;

        /* renamed from: a, reason: from getter */
        public final String getF1135a() {
            return this.f1135a;
        }

        /* renamed from: b, reason: from getter */
        public final String getF1136b() {
            return this.f1136b;
        }

        public final Map<String, Object> c() {
            return this.f1137c;
        }

        public final Map<String, Object> d() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final Boolean getE() {
            return this.e;
        }

        /* renamed from: f, reason: from getter */
        public final String getF() {
            return this.f;
        }
    }

    /* compiled from: DownloadFileMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R,\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR \u0010 \u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R,\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001c¨\u0006'"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod$DownloadFileResModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IResultModel;", "()V", "clientCode", "", "getClientCode", "()Ljava/lang/Integer;", "setClientCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "code", "Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod$DownloadFileResModel$Code;", "getCode", "()Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod$DownloadFileResModel$Code;", "setCode", "(Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod$DownloadFileResModel$Code;)V", "filePath", "", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "header", "", "", "getHeader", "()Ljava/util/Map;", "setHeader", "(Ljava/util/Map;)V", "httpCode", "getHttpCode", "setHttpCode", NotificationCompat.CATEGORY_MESSAGE, "getMsg", "setMsg", "response", "getResponse", "setResponse", "Code", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements IResultModel {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("code")
        private a f1138a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName(NotificationCompat.CATEGORY_MESSAGE)
        private String f1139b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("clientCode")
        private Integer f1140c = 0;

        @SerializedName("httpCode")
        private Integer d = 0;

        @SerializedName("header")
        private Map<String, ? extends Object> e;

        @SerializedName("response")
        private Map<String, ? extends Object> f;

        @SerializedName("filePath")
        private String g;

        public final void a(a aVar) {
            this.f1138a = aVar;
        }

        public final void a(String str) {
            this.f1139b = str;
        }

        public final void a(Integer num) {
            this.f1140c = num;
        }

        public final void b(Integer num) {
            this.d = num;
        }

        public final void a(Map<String, ? extends Object> map) {
            this.e = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        }

        public final void b(String str) {
            this.g = str;
        }

        /* compiled from: DownloadFileMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/DownloadFileMethod$DownloadFileResModel$Code;", "", "Lcom/bytedance/android/annie/bridge/method/abs/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.bridge.method.i$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public enum a implements IResultCode {
            Success(1),
            Failed(0);

            private final int d;

            public static a valueOf(String str) {
                return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
            }

            a(int i) {
                this.d = i;
            }

            @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
            /* renamed from: a, reason: from getter */
            public int getD() {
                return this.d;
            }
        }
    }
}
