package com.bytedance.android.live.hostadapter.image;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.facebook.b.c;
import com.facebook.b.e;
import com.facebook.common.b.i;
import com.facebook.common.g.a;
import com.facebook.imagepipeline.c.j;
import com.facebook.imagepipeline.c.o;
import com.facebook.imagepipeline.common.d;
import com.facebook.imagepipeline.core.h;
import com.facebook.imagepipeline.k.b;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FrescoHelper {
    private static final Executor EXECUTOR = PThreadExecutorsUtils.newSingleThreadExecutor(new SimpleThreadFactory("fresco_download_image"));

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface Callback {
        void onFailure(Exception exc);

        void onSuccess(c<a<com.facebook.imagepipeline.g.c>> cVar);
    }

    static /* synthetic */ boolean access$000(h hVar, b[] bVarArr, int i, e eVar) {
        return fetchDataImpl(hVar, bVarArr, i, (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
    }

    private FrescoHelper() {
    }

    public static Observable<Bitmap> loadFirstAvailableImageBitmap(final ImageModel imageModel) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.hostadapter.image.-$$Lambda$FrescoHelper$fEovKxIPLWG6eVn0b2efpfZkglM
            public final void subscribe(ObservableEmitter observableEmitter) {
                FrescoHelper.lambda$loadFirstAvailableImageBitmap$0(ImageModel.this, observableEmitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$loadFirstAvailableImageBitmap$0(ImageModel imageModel, ObservableEmitter observableEmitter) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        c b2 = l.b(imageModel);
        if (b2 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot build requests from imageModel: ");
            sb.append(imageModel != null ? imageModel.toString() : "");
            observableEmitter2.onError(new IllegalArgumentException(sb.toString()));
            return;
        }
        b2.a(new com.facebook.imagepipeline.d.b(observableEmitter2, imageModel) { // from class: com.bytedance.android.live.hostadapter.image.FrescoHelper.1
            final /* synthetic */ ImageModel val$imageModel;
            final /* synthetic */ ObservableEmitter val$subscriber;

            {
                this.val$subscriber = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter2, ObservableEmitter.class, "com.byted.broadcast.lite");
                this.val$imageModel = imageModel;
            }

            public void onNewResultImpl(Bitmap bitmap) {
                if (this.val$subscriber.isDisposed()) {
                    return;
                }
                if (bitmap == null) {
                    this.val$subscriber.onError(new IllegalStateException("No bitmap loaded for imageModel: " + this.val$imageModel.toString()));
                    return;
                }
                if (bitmap.isRecycled()) {
                    this.val$subscriber.onError(new IllegalStateException("bitmap is recycled" + this.val$imageModel.toString()));
                    return;
                }
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                try {
                    this.val$subscriber.onNext(bitmap.copy(config, false));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                this.val$subscriber.onComplete();
            }

            public void onFailureImpl(c<a<com.facebook.imagepipeline.g.c>> cVar) {
                c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
                if (this.val$subscriber.isDisposed()) {
                    return;
                }
                this.val$subscriber.onError(cVar2.f());
            }
        }, i.b());
    }

    private static b[] createImageRequests(ImageModel imageModel, d dVar, com.facebook.imagepipeline.k.d dVar2) {
        com.facebook.imagepipeline.k.d dVar3 = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
        if (imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0) {
            return new b[0];
        }
        ArrayList arrayList = new ArrayList();
        com.bytedance.android.live.core.utils.fresco.c cVar = new com.bytedance.android.live.core.utils.fresco.c();
        Iterator<String> it = imageModel.getUrls().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (!StringUtils.isEmpty(str)) {
                com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(Uri.parse(str));
                if (dVar3 != null) {
                    a2.a(dVar3);
                }
                if (dVar != null) {
                    a2.a(dVar);
                }
                cVar.a(a2);
                arrayList.add(a2.s());
            }
        }
        return arrayList.size() == 0 ? new b[0] : (b[]) arrayList.toArray(new b[arrayList.size()]);
    }

    public static b createImageRequestWithUri(Uri uri, d dVar) {
        if (uri == null) {
            return null;
        }
        com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(uri);
        if (dVar != null) {
            a2.a(dVar);
        }
        return a2.s();
    }

    public static boolean isDownloaded(Uri uri) {
        if (uri == null) {
            return false;
        }
        return com.facebook.imagepipeline.core.l.a().i().d(j.a().c(b.a(uri), (Object) null));
    }

    public static boolean isDownloaded(ImageModel imageModel) {
        for (b bVar : createImageRequests(imageModel, null, null)) {
            if (com.facebook.imagepipeline.core.l.a().i().d(j.a().c(bVar, (Object) null))) {
                return true;
            }
        }
        return false;
    }

    public static String getImageUrl(ImageModel imageModel) {
        List<String> urls;
        if (imageModel != null) {
            try {
                if (Environment.getExternalStorageState().equals("mounted") && (urls = imageModel.getUrls()) != null && !urls.isEmpty()) {
                    int size = urls.size();
                    for (int i = 0; i < size; i++) {
                        if (isDownloaded(Uri.parse((String) ZeusTransformUtils.preCheckCast(urls.get(i), String.class, "com.byted.broadcast.lite")))) {
                            return (String) ZeusTransformUtils.preCheckCast(urls.get(i), String.class, "com.byted.broadcast.lite");
                        }
                    }
                }
                return "";
            } catch (NullPointerException e) {
                e.fillInStackTrace();
            }
        }
        return "";
    }

    public static void tryDownloadImage(String str) {
        tryDownloadImage(str, null);
    }

    public static void tryDownloadImage(String str, com.facebook.b.b<Void> bVar) {
        if (str == null || str.isEmpty() || isDownloaded(Uri.parse(str))) {
            return;
        }
        b a2 = b.a(str);
        com.facebook.cache.a.d c2 = j.a().c(a2, (Object) null);
        o g = com.facebook.imagepipeline.core.l.a().g();
        if (g.a(c2) != null) {
            g.a(new com.facebook.common.internal.i<com.facebook.cache.a.d>() { // from class: com.bytedance.android.live.hostadapter.image.FrescoHelper.2
                public /* synthetic */ boolean apply(Object obj) {
                    return apply((com.facebook.cache.a.d) ZeusTransformUtils.preCheckCast(obj, com.facebook.cache.a.d.class, "com.byted.broadcast.lite"));
                }

                public boolean apply(com.facebook.cache.a.d dVar) {
                    com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, "com.byted.broadcast.lite");
                    return dVar2.a().equals(dVar2.a());
                }
            });
        }
        h j = com.facebook.imagepipeline.core.l.a().j();
        if (bVar != null) {
            j.d(a2, (Object) null).a(bVar, EXECUTOR);
        } else {
            j.d(a2, (Object) null);
        }
    }

    public static String getImageFilePath(String str) {
        File c2;
        if (str == null || str.isEmpty()) {
            return "";
        }
        Uri parse = Uri.parse(str);
        if (!isDownloaded(parse)) {
            return "";
        }
        com.facebook.a.a a2 = com.facebook.imagepipeline.core.l.a().i().a(j.a().c(b.a(parse), (Object) null));
        return (a2 == null || (c2 = ((com.facebook.a.b) ZeusTransformUtils.preCheckCast(a2, com.facebook.a.b.class, "com.byted.broadcast.lite")).c()) == null) ? "" : c2.getAbsolutePath();
    }

    public static String getImageFilePath(ImageModel imageModel) {
        File c2;
        if (imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0 || !isDownloaded(imageModel)) {
            return "";
        }
        for (b bVar : createImageRequests(imageModel, null, null)) {
            com.facebook.a.a a2 = com.facebook.imagepipeline.core.l.a().i().a(j.a().c(bVar, (Object) null));
            if (a2 != null && (c2 = ((com.facebook.a.b) ZeusTransformUtils.preCheckCast(a2, com.facebook.a.b.class, "com.byted.broadcast.lite")).c()) != null) {
                return c2.getAbsolutePath();
            }
        }
        return "";
    }

    public static void requestImage(ImageModel imageModel, Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        b[] createImageRequests = createImageRequests(imageModel, null, null);
        h c2 = com.facebook.drawee.backends.pipeline.c.c();
        fetchDataImpl(c2, createImageRequests, 0, new com.facebook.b.b<a<com.facebook.imagepipeline.g.c>>(callback2, c2, createImageRequests) { // from class: com.bytedance.android.live.hostadapter.image.FrescoHelper.3
            private int mCurrentIndex = 1;
            final /* synthetic */ Callback val$callback;
            final /* synthetic */ h val$pipeline;
            final /* synthetic */ b[] val$requests;

            {
                this.val$callback = (Callback) ZeusTransformUtils.wrapperContextForParams(callback2, Callback.class, "com.byted.broadcast.lite");
                this.val$pipeline = c2;
                this.val$requests = createImageRequests;
            }

            public void onNewResultImpl(c<a<com.facebook.imagepipeline.g.c>> cVar) {
                c<a<com.facebook.imagepipeline.g.c>> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
                Callback callback3 = this.val$callback;
                if (callback3 != null) {
                    callback3.onSuccess(cVar2);
                }
            }

            public void onFailureImpl(c<a<com.facebook.imagepipeline.g.c>> cVar) {
                Callback callback3;
                Throwable f = ((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite")).f();
                h hVar = this.val$pipeline;
                b[] bVarArr = this.val$requests;
                int i = this.mCurrentIndex;
                this.mCurrentIndex = i + 1;
                if (FrescoHelper.access$000(hVar, bVarArr, i, this) || (callback3 = this.val$callback) == null) {
                    return;
                }
                callback3.onFailure(new RuntimeException(f));
            }
        });
    }

    private static boolean fetchDataImpl(h hVar, b[] bVarArr, int i, e<a<com.facebook.imagepipeline.g.c>> eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        if (i >= bVarArr.length) {
            return false;
        }
        hVar.a(bVarArr[i], (Object) null).a(eVar2, i.b());
        return true;
    }
}
