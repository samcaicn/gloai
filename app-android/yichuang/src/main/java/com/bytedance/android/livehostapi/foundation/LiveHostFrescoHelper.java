package com.bytedance.android.livehostapi.foundation;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.hostadapter.image.FrescoHelper;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.b.b;
import com.facebook.b.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveHostFrescoHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0017J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u0012\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livehostapi/foundation/LiveHostFrescoHelper;", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper;", "()V", "getImageFilePath", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", IHostAction.BUNDLE_URL, "initImageLib", "", "isDownloaded", "", "loadUri", "Landroid/net/Uri;", "loadFirstAvailableImageBitmap", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "callBack", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "tryDownloadImage", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$DownloadImageCallBack;", "updateAnimatedFrameScheduler", "opt", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveHostFrescoHelper implements IHostFrescoHelper {
    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public void initImageLib() {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public void updateAnimatedFrameScheduler(boolean opt) {
    }

    public LiveHostFrescoHelper() {
        e.a((Class<IService>) IHostFrescoHelper.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public IHostFrescoHelper.BitmapDataSource loadFirstAvailableImageBitmap(ImageModel imageModel, IHostFrescoHelper.GetBitmapCallBack callBack) {
        final IHostFrescoHelper.GetBitmapCallBack getBitmapCallBack = (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.wrapperContextForParams(callBack, IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite");
        if (FrescoHelper.loadFirstAvailableImageBitmap(imageModel) == null && getBitmapCallBack != null) {
            IHostFrescoHelper.BitmapDataSource bitmapDataSource = new IHostFrescoHelper.BitmapDataSource();
            bitmapDataSource.error = new Throwable("observable is null");
            getBitmapCallBack.fail(bitmapDataSource);
        }
        Observable loadFirstAvailableImageBitmap = FrescoHelper.loadFirstAvailableImageBitmap(imageModel);
        if (loadFirstAvailableImageBitmap == null) {
            return null;
        }
        loadFirstAvailableImageBitmap.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Bitmap>(getBitmapCallBack) { // from class: com.bytedance.android.livehostapi.foundation.LiveHostFrescoHelper$loadFirstAvailableImageBitmap$2
            final /* synthetic */ IHostFrescoHelper.GetBitmapCallBack $callBack;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$callBack = (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.wrapperContextForParams(getBitmapCallBack, IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite");
            }

            public /* synthetic */ void accept(Object obj) {
                accept((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Bitmap bitmap) {
                IHostFrescoHelper.GetBitmapCallBack getBitmapCallBack2 = this.$callBack;
                if (getBitmapCallBack2 != null) {
                    getBitmapCallBack2.onNewResultImpl(bitmap);
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>(getBitmapCallBack) { // from class: com.bytedance.android.livehostapi.foundation.LiveHostFrescoHelper$loadFirstAvailableImageBitmap$3
            final /* synthetic */ IHostFrescoHelper.GetBitmapCallBack $callBack;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$callBack = (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.wrapperContextForParams(getBitmapCallBack, IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite");
            }

            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                if (this.$callBack != null) {
                    IHostFrescoHelper.BitmapDataSource bitmapDataSource2 = new IHostFrescoHelper.BitmapDataSource();
                    bitmapDataSource2.error = th;
                    this.$callBack.fail(bitmapDataSource2);
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public void tryDownloadImage(String url) {
        FrescoHelper.tryDownloadImage(url);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public void tryDownloadImage(String url, IHostFrescoHelper.DownloadImageCallBack callBack) {
        final IHostFrescoHelper.DownloadImageCallBack downloadImageCallBack = (IHostFrescoHelper.DownloadImageCallBack) ZeusTransformUtils.wrapperContextForParams(callBack, IHostFrescoHelper.DownloadImageCallBack.class, "com.byted.broadcast.lite");
        FrescoHelper.tryDownloadImage(url, (b) ZeusTransformUtils.preCheckCast(new b<Void>(downloadImageCallBack) { // from class: com.bytedance.android.livehostapi.foundation.LiveHostFrescoHelper$tryDownloadImage$1
            final /* synthetic */ IHostFrescoHelper.DownloadImageCallBack $callBack;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$callBack = (IHostFrescoHelper.DownloadImageCallBack) ZeusTransformUtils.wrapperContextForParams(downloadImageCallBack, IHostFrescoHelper.DownloadImageCallBack.class, "com.byted.broadcast.lite");
            }

            public void onFailureImpl(c<Void> cVar) {
                IHostFrescoHelper.DownloadImageCallBack downloadImageCallBack2 = this.$callBack;
                if (downloadImageCallBack2 != null) {
                    downloadImageCallBack2.onFailureImpl();
                }
            }

            public void onNewResultImpl(c<Void> cVar) {
                IHostFrescoHelper.DownloadImageCallBack downloadImageCallBack2 = this.$callBack;
                if (downloadImageCallBack2 != null) {
                    downloadImageCallBack2.onNewResultImpl();
                }
            }
        }, b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public boolean isDownloaded(Uri loadUri) {
        return FrescoHelper.isDownloaded(loadUri);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public boolean isDownloaded(ImageModel imageModel) {
        return FrescoHelper.isDownloaded(imageModel);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public String getImageFilePath(String url) {
        String imageFilePath = FrescoHelper.getImageFilePath(url);
        l.b(imageFilePath, "FrescoHelper.getImageFilePath(url)");
        return imageFilePath;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper
    public String getImageFilePath(ImageModel imageModel) {
        String imageFilePath = FrescoHelper.getImageFilePath(imageModel);
        l.b(imageFilePath, "FrescoHelper.getImageFilePath(imageModel)");
        return imageFilePath;
    }
}
