package com.android.ttcjpaysdk.base.h5.jsb;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.bridge.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JSBMediaUtil$uploadMedia$1 extends m implements Function0<ab> {
    final /* synthetic */ d $bridgeContext;
    final /* synthetic */ int $compressLimit;
    final /* synthetic */ String $filePath;
    final /* synthetic */ String $header;
    final /* synthetic */ String $params;
    final /* synthetic */ String $publicKey;
    final /* synthetic */ String $url;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSBMediaUtil$uploadMedia$1(String str, d dVar, int i, String str2, String str3, String str4, String str5) {
        super(0);
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.$filePath = str;
        this.$bridgeContext = dVar2;
        this.$compressLimit = i;
        this.$publicKey = str2;
        this.$header = str3;
        this.$params = str4;
        this.$url = str5;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m14invoke();
        return ab.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSBMediaUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 13})
    /* renamed from: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            final byte[] bArr;
            String decode = AES256Util.INSTANCE.decode(JSBMediaUtil$uploadMedia$1.this.$filePath);
            g a2 = h.a((Function0) ZeusTransformUtils.preCheckCast(new JSBMediaUtil$uploadMedia$1$1$file$2(decode), Function0.class, "com.byted.broadcast.lite"));
            kotlin.c.h hVar = JSBMediaUtil.$$delegatedProperties[0];
            if (!((File) ZeusTransformUtils.preCheckCast(a2.a(), File.class, "com.byted.broadcast.lite")).exists() || ((File) ZeusTransformUtils.preCheckCast(a2.a(), File.class, "com.byted.broadcast.lite")).length() == 0) {
                JSBMediaUtil.INSTANCE.error((d) ZeusTransformUtils.wrapperContextForParams(JSBMediaUtil$uploadMedia$1.this.$bridgeContext, d.class, "com.byted.broadcast.lite"), 1, "file not exist");
                return;
            }
            JSBMediaUtil jSBMediaUtil = JSBMediaUtil.INSTANCE;
            Bitmap decodeFile = BitmapFactory.decodeFile(decode);
            if (decodeFile == null) {
                bArr = null;
            } else {
                byte[] zoomAndCompress$default = ImageCompressUtil.zoomAndCompress$default(ImageCompressUtil.INSTANCE, decodeFile, JSBMediaUtil$uploadMedia$1.this.$compressLimit, 0, 4, null);
                decodeFile.recycle();
                bArr = zoomAndCompress$default;
            }
            if (bArr == null) {
                JSBMediaUtil.INSTANCE.error((d) ZeusTransformUtils.wrapperContextForParams(JSBMediaUtil$uploadMedia$1.this.$bridgeContext, d.class, "com.byted.broadcast.lite"), 1, "unsupported file");
            } else {
                new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil.uploadMedia.1.1.1
                    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[Catch: Exception -> 0x00b3, JSONException -> 0x00c2, TryCatch #2 {JSONException -> 0x00c2, Exception -> 0x00b3, blocks: (B:3:0x0003, B:5:0x0022, B:10:0x002e, B:11:0x004b, B:13:0x005b, B:16:0x0064, B:17:0x0075, B:20:0x0095, B:25:0x006a, B:27:0x003c), top: B:2:0x0003 }] */
                    /* JADX WARN: Removed duplicated region for block: B:16:0x0064 A[Catch: Exception -> 0x00b3, JSONException -> 0x00c2, TryCatch #2 {JSONException -> 0x00c2, Exception -> 0x00b3, blocks: (B:3:0x0003, B:5:0x0022, B:10:0x002e, B:11:0x004b, B:13:0x005b, B:16:0x0064, B:17:0x0075, B:20:0x0095, B:25:0x006a, B:27:0x003c), top: B:2:0x0003 }] */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x006a A[Catch: Exception -> 0x00b3, JSONException -> 0x00c2, TryCatch #2 {JSONException -> 0x00c2, Exception -> 0x00b3, blocks: (B:3:0x0003, B:5:0x0022, B:10:0x002e, B:11:0x004b, B:13:0x005b, B:16:0x0064, B:17:0x0075, B:20:0x0095, B:25:0x006a, B:27:0x003c), top: B:2:0x0003 }] */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x003c A[Catch: Exception -> 0x00b3, JSONException -> 0x00c2, TryCatch #2 {JSONException -> 0x00c2, Exception -> 0x00b3, blocks: (B:3:0x0003, B:5:0x0022, B:10:0x002e, B:11:0x004b, B:13:0x005b, B:16:0x0064, B:17:0x0075, B:20:0x0095, B:25:0x006a, B:27:0x003c), top: B:2:0x0003 }] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r9 = this;
                            java.lang.String r0 = "com.byted.broadcast.lite"
                            r1 = 1
                            byte[] r2 = r2     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$TfccUtil r3 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil.TfccUtil.INSTANCE     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r4 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r4 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r4 = r4.$publicKey     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r2 = r3.getEncryptDataSM(r2, r4)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r3 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r3 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r3 = r3.$header     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
                            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r0)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r4 = 0
                            if (r3 == 0) goto L2b
                            int r3 = r3.length()     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            if (r3 != 0) goto L29
                            goto L2b
                        L29:
                            r3 = 0
                            goto L2c
                        L2b:
                            r3 = 1
                        L2c:
                            if (r3 == 0) goto L3c
                            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r3.<init>()     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.Class<java.util.Map> r5 = java.util.Map.class
                            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r0)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            goto L4b
                        L3c:
                            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r5 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r5 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r5 = r5.$header     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r3.<init>(r5)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.util.Map r3 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.Json2Map(r3)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                        L4b:
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r5 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r5 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r5 = r5.$params     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.Class<java.lang.CharSequence> r6 = java.lang.CharSequence.class
                            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r0)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            if (r5 == 0) goto L61
                            int r5 = r5.length()     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            if (r5 != 0) goto L62
                        L61:
                            r4 = 1
                        L62:
                            if (r4 == 0) goto L6a
                            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r4.<init>()     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            goto L75
                        L6a:
                            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r5 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r5 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r5 = r5.$params     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r4.<init>(r5)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                        L75:
                            java.util.Map r5 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.Json2Map(r4)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r6.<init>()     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r7 = "public_key"
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r8 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r8 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r8 = r8.$publicKey     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r6.put(r7, r8)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r7 = "params"
                            r6.put(r7, r4)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r4 = "media"
                            if (r2 == 0) goto L93
                            goto L95
                        L93:
                            java.lang.String r2 = ""
                        L95:
                            r6.put(r4, r2)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r2 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r2 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r2 = r2.$url     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.String r4 = r6.toString()     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1$1$1 r6 = new com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1$1$1     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            r6.<init>()     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            java.lang.Class<com.android.ttcjpaysdk.base.network.ICJPayCallback> r7 = com.android.ttcjpaysdk.base.network.ICJPayCallback.class
                            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r0)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.network.ICJPayCallback r0 = (com.android.ttcjpaysdk.base.network.ICJPayCallback) r0     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager.postJson(r2, r5, r3, r4, r0)     // Catch: java.lang.Exception -> Lb3 org.json.JSONException -> Lc2
                            goto Lcf
                        Lb3:
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil r0 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil.INSTANCE
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r2 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r2 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this
                            com.bytedance.sdk.bridge.a.d r2 = r2.$bridgeContext
                            java.lang.String r3 = "unknown error"
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil.access$error(r0, r2, r1, r3)
                            goto Lcf
                        Lc2:
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil r0 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil.INSTANCE
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1$1 r2 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.this
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1 r2 = com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.this
                            com.bytedance.sdk.bridge.a.d r2 = r2.$bridgeContext
                            java.lang.String r3 = "json convert fail"
                            com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil.access$error(r0, r2, r1, r3)
                        Lcf:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$uploadMedia$1.AnonymousClass1.RunnableC00261.run():void");
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m14invoke() {
        new Thread((Runnable) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Runnable.class, "com.byted.broadcast.lite")).start();
    }
}
