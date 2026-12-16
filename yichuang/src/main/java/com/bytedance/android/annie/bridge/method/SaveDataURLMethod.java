package com.bytedance.android.annie.bridge.method;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.util.MediaUtils;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;

/* compiled from: SaveDataURLMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0013\u0014B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0019\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0011H\u0094\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod$SaveDataURLParamModel;", "", "container", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", "getContainer", "()Lcom/bytedance/android/annie/api/card/IHybridComponent;", "getCacheDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "handDownloadFile", "", "model", "invoke", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "SaveDataURLParamModel", "SaveDataURLResModel", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.x, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SaveDataURLMethod extends com.bytedance.ies.web.jsbridge2.e<a, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final IHybridComponent f1229a;

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public SaveDataURLMethod(IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iHybridComponent2, "container");
        this.f1229a = iHybridComponent2;
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(aVar, "model");
        kotlin.jvm.internal.l.d(gVar, "context");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(aVar.getF1231b(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            b bVar = new b();
            bVar.a(b.a.f1238c);
            bVar.a("dataURL must be provided");
            finishWithResult(bVar);
            return;
        }
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(aVar.getF1230a(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence2 == null || kotlin.e.n.a(charSequence2)) {
            b bVar2 = new b();
            bVar2.a(b.a.f1238c);
            bVar2.a("filename must be provided ");
            finishWithResult(bVar2);
            return;
        }
        CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.preCheckCast(aVar.getF1232c(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence3 == null || kotlin.e.n.a(charSequence3)) {
            b bVar3 = new b();
            bVar3.a(b.a.f1238c);
            bVar3.a("extension must be provided");
            finishWithResult(bVar3);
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
            b bVar4 = new b();
            bVar4.a(b.a.Failed);
            bVar4.a("no storage permission");
            finishWithResult(bVar4);
        }
    }

    private final void a(Context context, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        File a2 = a(context2);
        String absolutePath = a2 != null ? a2.getAbsolutePath() : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(absolutePath, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            b bVar = new b();
            bVar.a(b.a.Failed);
            bVar.a("cacheDir is null");
            finishWithResult(bVar);
            return;
        }
        String str = absolutePath + '/' + (aVar.getF1230a() + '.' + aVar.getF1232c());
        if (new File(str).exists()) {
            b bVar2 = new b();
            bVar2.a(b.a.Failed);
            bVar2.a("file path already exist");
            finishWithResult(bVar2);
            return;
        }
        TTExecutors.getNormalExecutor().execute((Runnable) ZeusTransformUtils.preCheckCast(new c(this, aVar, str, context2), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SaveDataURLMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.x$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SaveDataURLMethod f1239a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f1240b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1241c;
        final /* synthetic */ Context d;

        c(SaveDataURLMethod saveDataURLMethod, a aVar, String str, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f1239a = saveDataURLMethod;
            this.f1240b = aVar;
            this.f1241c = str;
            this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean a2;
            String f1231b = this.f1240b.getF1231b();
            if (f1231b == null) {
                kotlin.jvm.internal.l.a();
            }
            Bitmap a3 = com.bytedance.android.annie.util.f.a(f1231b);
            if (a3 == null) {
                ThreadUtils.a().post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.annie.bridge.method.x.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SaveDataURLMethod saveDataURLMethod = c.this.f1239a;
                        b bVar = new b();
                        bVar.a(b.a.Failed);
                        bVar.a("base64 string transform to bitmap failure");
                        saveDataURLMethod.finishWithResult(bVar);
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
                return;
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.f1240b.getF1232c(), CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || kotlin.e.n.a(charSequence))) {
                String f1232c = this.f1240b.getF1232c();
                if (f1232c == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(f1232c, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("png", CharSequence.class, "com.byted.broadcast.lite"), true)) {
                    a2 = com.bytedance.android.annie.util.f.a(a3, new File(this.f1241c), 100, Bitmap.CompressFormat.PNG);
                } else {
                    String f1232c2 = this.f1240b.getF1232c();
                    if (f1232c2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(f1232c2, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("webp", CharSequence.class, "com.byted.broadcast.lite"), true)) {
                        a2 = com.bytedance.android.annie.util.f.a(a3, new File(this.f1241c), 100, Bitmap.CompressFormat.WEBP);
                    } else {
                        a2 = com.bytedance.android.annie.util.f.a(a3, new File(this.f1241c), 100, Bitmap.CompressFormat.JPEG);
                    }
                }
            } else {
                a2 = com.bytedance.android.annie.util.f.a(a3, new File(this.f1241c), 100, Bitmap.CompressFormat.JPEG);
            }
            if (a2) {
                if (this.f1240b.getD() != null) {
                    MediaUtils mediaUtils = MediaUtils.f1587a;
                    Context context = this.d;
                    String str = this.f1241c;
                    String d = this.f1240b.getD();
                    if (d == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    final Uri a4 = mediaUtils.a(context, str, kotlin.jvm.internal.l.a(d, "image"));
                    ThreadUtils.a().post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.annie.bridge.method.x.c.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            SaveDataURLMethod saveDataURLMethod = c.this.f1239a;
                            b bVar = new b();
                            bVar.a(b.a.Success);
                            bVar.a("Success");
                            bVar.b(String.valueOf(a4));
                            saveDataURLMethod.finishWithResult(bVar);
                        }
                    }, Runnable.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            ThreadUtils.a().post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.annie.bridge.method.x.c.3
                @Override // java.lang.Runnable
                public final void run() {
                    SaveDataURLMethod saveDataURLMethod = c.this.f1239a;
                    b bVar = new b();
                    bVar.a(b.a.Failed);
                    bVar.a("save image failure");
                    saveDataURLMethod.finishWithResult(bVar);
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    private final File a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        File externalCacheDir = context2.getExternalCacheDir();
        return externalCacheDir == null ? context2.getCacheDir() : externalCacheDir;
    }

    /* compiled from: SaveDataURLMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod$SaveDataURLParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IParamModel;", "()V", "dataURL", "", "getDataURL", "()Ljava/lang/String;", "setDataURL", "(Ljava/lang/String;)V", "extension", "getExtension", "setExtension", "filename", "getFilename", "setFilename", "saveToAlbum", "getSaveToAlbum", "setSaveToAlbum", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.x$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("filename")
        private String f1230a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("dataURL")
        private String f1231b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("extension")
        private String f1232c;

        @SerializedName("saveToAlbum")
        private String d;

        /* renamed from: a, reason: from getter */
        public final String getF1230a() {
            return this.f1230a;
        }

        /* renamed from: b, reason: from getter */
        public final String getF1231b() {
            return this.f1231b;
        }

        /* renamed from: c, reason: from getter */
        public final String getF1232c() {
            return this.f1232c;
        }

        /* renamed from: d, reason: from getter */
        public final String getD() {
            return this.d;
        }
    }

    /* compiled from: SaveDataURLMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod$SaveDataURLResModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IResultModel;", "()V", "code", "Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod$SaveDataURLResModel$Code;", "getCode", "()Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod$SaveDataURLResModel$Code;", "setCode", "(Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod$SaveDataURLResModel$Code;)V", "filePath", "", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_MESSAGE, "getMsg", "setMsg", "Code", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.x$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements IResultModel {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("code")
        private a f1233a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName(NotificationCompat.CATEGORY_MESSAGE)
        private String f1234b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("filePath")
        private String f1235c;

        public final void a(a aVar) {
            this.f1233a = aVar;
        }

        public final void a(String str) {
            this.f1234b = str;
        }

        public final void b(String str) {
            this.f1235c = str;
        }

        /* compiled from: SaveDataURLMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SaveDataURLMethod$SaveDataURLResModel$Code;", "", "Lcom/bytedance/android/annie/bridge/method/abs/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "Failed_-3", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.bridge.method.x$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public enum a implements IResultCode {
            Success(1),
            Failed(0),
            f1238c(-3);

            private final int e;

            public static a valueOf(String str) {
                return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
            }

            a(int i) {
                this.e = i;
            }

            @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
            /* renamed from: a, reason: from getter */
            public int getE() {
                return this.e;
            }
        }
    }
}
