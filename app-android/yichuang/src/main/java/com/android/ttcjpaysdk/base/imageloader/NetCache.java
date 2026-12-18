package com.android.ttcjpaysdk.base.imageloader;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.network.ICJPayDownloadFileCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.t_;
import kotlin.Metadata;

/* compiled from: NetCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\n"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/NetCache;", "", "()V", "getBitmap", "", "url", "", "onNetworkListener", "Lcom/android/ttcjpaysdk/base/imageloader/NetCache$OnNetworkListener;", "OnNetworkListener", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NetCache {

    /* compiled from: NetCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/NetCache$OnNetworkListener;", "", "onResult", "", "bitmap", "Landroid/graphics/Bitmap;", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnNetworkListener {
        void onResult(Bitmap bitmap);
    }

    public final void getBitmap(String url, OnNetworkListener onNetworkListener) {
        OnNetworkListener onNetworkListener2 = (OnNetworkListener) ZeusTransformUtils.wrapperContextForParams(onNetworkListener, OnNetworkListener.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite")) || t.e(url) == null) {
            return;
        }
        CJPayNetworkManager.downloadFile(url, (ICJPayDownloadFileCallback) ZeusTransformUtils.preCheckCast(new NetCache$getBitmap$1(onNetworkListener2), ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite"), true);
    }
}
