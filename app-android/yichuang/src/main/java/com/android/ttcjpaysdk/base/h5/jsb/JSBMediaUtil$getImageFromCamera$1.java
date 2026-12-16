package com.android.ttcjpaysdk.base.h5.jsb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import b.b.c;
import com.android.ttcjpaysdk.base.h5.CJPayH5Activity;
import com.bytedance.sdk.bridge.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JSBMediaUtil$getImageFromCamera$1 extends m implements Function0<ab> {
    final /* synthetic */ CJPayH5Activity $activity;
    final /* synthetic */ d $bridgeContext;
    final /* synthetic */ boolean $saveToDCIM;
    final /* synthetic */ boolean $useFrontCamera;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSBMediaUtil$getImageFromCamera$1(boolean z, CJPayH5Activity cJPayH5Activity, boolean z2, d dVar) {
        super(0);
        CJPayH5Activity cJPayH5Activity2 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.$saveToDCIM = z;
        this.$activity = cJPayH5Activity2;
        this.$useFrontCamera = z2;
        this.$bridgeContext = dVar2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m12invoke();
        return ab.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m12invoke() {
        final Uri a2;
        Intent createCameraIntent;
        if (this.$saveToDCIM) {
            a2 = c.a((Context) ZeusTransformUtils.preCheckCast(this.$activity, Context.class, "com.byted.broadcast.lite"), String.valueOf(System.currentTimeMillis()) + ".jpg");
        } else {
            a2 = null;
        }
        createCameraIntent = JSBMediaUtil.INSTANCE.createCameraIntent(this.$useFrontCamera, a2);
        this.$activity.startActivityForResultWithCallback(createCameraIntent, JSBMediaUtil.TT_CJ_PAY_CHOOSE_MEDIA_FROM_CAMERA, (OnActivityResultCallback) ZeusTransformUtils.preCheckCast(new OnActivityResultCallback() { // from class: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$getImageFromCamera$1.1
            @Override // com.android.ttcjpaysdk.base.h5.jsb.OnActivityResultCallback
            public final void onActivityResult(int i, int i2, Intent intent) {
                String cacheDir;
                String str;
                Bundle extras;
                if (a2 != null) {
                    str = JSBMediaUtil.getImagePath$default(JSBMediaUtil.INSTANCE, (Context) ZeusTransformUtils.preCheckCast(JSBMediaUtil$getImageFromCamera$1.this.$activity, Context.class, "com.byted.broadcast.lite"), a2, null, 4, null);
                    if (str == null) {
                        str = "";
                    }
                } else {
                    Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast((intent == null || (extras = intent.getExtras()) == null) ? null : extras.get("data"), Bitmap.class, "com.byted.broadcast.lite");
                    ImageCompressUtil imageCompressUtil = ImageCompressUtil.INSTANCE;
                    cacheDir = JSBMediaUtil.INSTANCE.getCacheDir((Context) ZeusTransformUtils.wrapperContextForParams((Context) ZeusTransformUtils.preCheckCast(JSBMediaUtil$getImageFromCamera$1.this.$activity, Context.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    String saveBitmapToFile = imageCompressUtil.saveBitmapToFile(cacheDir, bitmap);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    str = saveBitmapToFile;
                }
                JSBMediaUtil.INSTANCE.sendChooseMediaResult((Activity) ZeusTransformUtils.wrapperContextForParams((Activity) ZeusTransformUtils.preCheckCast(JSBMediaUtil$getImageFromCamera$1.this.$activity, Activity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.wrapperContextForParams(JSBMediaUtil$getImageFromCamera$1.this.$bridgeContext, d.class, "com.byted.broadcast.lite"), str);
            }
        }, OnActivityResultCallback.class, "com.byted.broadcast.lite"));
    }
}
