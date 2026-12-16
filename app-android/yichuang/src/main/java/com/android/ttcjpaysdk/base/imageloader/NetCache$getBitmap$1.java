package com.android.ttcjpaysdk.base.imageloader;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import com.android.ttcjpaysdk.base.imageloader.NetCache;
import com.android.ttcjpaysdk.base.network.ICJPayDownloadFileCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import kotlin.Metadata;

/* compiled from: NetCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/android/ttcjpaysdk/base/imageloader/NetCache$getBitmap$1", "Lcom/android/ttcjpaysdk/base/network/ICJPayDownloadFileCallback;", "onFailure", "", "onResponse", "inputStream", "Ljava/io/InputStream;", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NetCache$getBitmap$1 implements ICJPayDownloadFileCallback {
    final /* synthetic */ NetCache.OnNetworkListener $onNetworkListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetCache$getBitmap$1(NetCache.OnNetworkListener onNetworkListener) {
        this.$onNetworkListener = (NetCache.OnNetworkListener) ZeusTransformUtils.wrapperContextForParams(onNetworkListener, NetCache.OnNetworkListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.network.ICJPayDownloadFileCallback
    public void onFailure() {
        NetCache.OnNetworkListener onNetworkListener = this.$onNetworkListener;
        if (onNetworkListener != null) {
            onNetworkListener.onResult(null);
        }
    }

    @Override // com.android.ttcjpaysdk.base.network.ICJPayDownloadFileCallback
    public void onResponse(InputStream inputStream) {
        if (inputStream == null) {
            NetCache.OnNetworkListener onNetworkListener = this.$onNetworkListener;
            if (onNetworkListener != null) {
                onNetworkListener.onResult(null);
                return;
            }
            return;
        }
        final Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.imageloader.NetCache$getBitmap$1$onResponse$1
            @Override // java.lang.Runnable
            public final void run() {
                NetCache.OnNetworkListener onNetworkListener2 = NetCache$getBitmap$1.this.$onNetworkListener;
                if (onNetworkListener2 != null) {
                    onNetworkListener2.onResult(decodeStream);
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
        inputStream.close();
    }
}
