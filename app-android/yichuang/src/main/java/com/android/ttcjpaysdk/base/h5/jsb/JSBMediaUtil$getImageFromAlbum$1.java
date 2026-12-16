package com.android.ttcjpaysdk.base.h5.jsb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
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
public final class JSBMediaUtil$getImageFromAlbum$1 extends m implements Function0<ab> {
    final /* synthetic */ CJPayH5Activity $activity;
    final /* synthetic */ d $bridgeContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSBMediaUtil$getImageFromAlbum$1(CJPayH5Activity cJPayH5Activity, d dVar) {
        super(0);
        CJPayH5Activity cJPayH5Activity2 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.$activity = cJPayH5Activity2;
        this.$bridgeContext = dVar2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m11invoke();
        return ab.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m11invoke() {
        this.$activity.startActivityForResultWithCallback(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), JSBMediaUtil.TT_CJ_PAY_CHOOSE_MEDIA_FROM_ALBUM, (OnActivityResultCallback) ZeusTransformUtils.preCheckCast(new OnActivityResultCallback() { // from class: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$getImageFromAlbum$1.1
            @Override // com.android.ttcjpaysdk.base.h5.jsb.OnActivityResultCallback
            public final void onActivityResult(int i, int i2, Intent intent) {
                String str;
                Uri data;
                if (intent == null || (data = intent.getData()) == null || (str = JSBMediaUtil.getImagePath$default(JSBMediaUtil.INSTANCE, (Context) ZeusTransformUtils.preCheckCast(JSBMediaUtil$getImageFromAlbum$1.this.$activity, Context.class, "com.byted.broadcast.lite"), data, null, 4, null)) == null) {
                    str = "";
                }
                JSBMediaUtil.INSTANCE.sendChooseMediaResult((Activity) ZeusTransformUtils.wrapperContextForParams((Activity) ZeusTransformUtils.preCheckCast(JSBMediaUtil$getImageFromAlbum$1.this.$activity, Activity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.wrapperContextForParams(JSBMediaUtil$getImageFromAlbum$1.this.$bridgeContext, d.class, "com.byted.broadcast.lite"), str);
            }
        }, OnActivityResultCallback.class, "com.byted.broadcast.lite"));
    }
}
