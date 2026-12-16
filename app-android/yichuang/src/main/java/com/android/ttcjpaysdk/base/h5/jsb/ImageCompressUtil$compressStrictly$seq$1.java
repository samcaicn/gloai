package com.android.ttcjpaysdk.base.h5.jsb;

import android.graphics.Bitmap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "quality", "", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ImageCompressUtil$compressStrictly$seq$1 extends m implements Function1<Integer, byte[]> {
    final /* synthetic */ Bitmap $bitmap;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCompressUtil$compressStrictly$seq$1(Bitmap bitmap) {
        super(1);
        this.$bitmap = bitmap;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
    }

    public final byte[] invoke(int i) {
        byte[] bytesFromBitmap;
        bytesFromBitmap = ImageCompressUtil.INSTANCE.getBytesFromBitmap(this.$bitmap, i);
        return bytesFromBitmap;
    }
}
