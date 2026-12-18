package com.bytedance.android.livesdk.gift.effect.entry.asset;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.b.e;
import com.facebook.cache.a.d;
import com.facebook.common.b.i;
import com.facebook.imagepipeline.c.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LocalImageProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider;", "", "()V", "Companion", "PrefetchTask", "PreparationCallback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.effect.entry.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LocalImageProvider {
    public static final a a = new a(null);

    /* compiled from: LocalImageProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider$PreparationCallback;", "", "onFailure", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "onSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.effect.entry.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        void a(ImageModel imageModel);

        void b(ImageModel imageModel);
    }

    /* compiled from: LocalImageProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider$Companion;", "", "()V", "TAG", "", "isCached", "", IHostAction.BUNDLE_URL, "prepare", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "callback", "Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider$PreparationCallback;", "provide", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.effect.entry.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a(ImageModel imageModel) {
            Object obj;
            l.d(imageModel, "imageModel");
            List urls = imageModel.getUrls();
            l.b(urls, "imageModel.urls");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(urls, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
                a aVar = LocalImageProvider.a;
                l.b(str, "it");
                if (aVar.a(str)) {
                    break;
                }
            }
            return (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        }

        public final void a(ImageModel imageModel, c cVar) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            l.d(imageModel, "imageModel");
            l.d(cVar2, "callback");
            new b(imageModel, cVar2).a();
        }

        private final boolean a(String str) {
            d c = j.a().c(com.facebook.imagepipeline.k.b.a(str), (Object) null);
            com.facebook.imagepipeline.core.l a = com.facebook.imagepipeline.core.l.a();
            l.b(a, "ImagePipelineFactory.getInstance()");
            return a.i().d(c);
        }
    }

    /* compiled from: LocalImageProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0014J\u0018\u0010\u0013\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0014J\u0006\u0010\u0014\u001a\u00020\u0010R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider$PrefetchTask;", "Lcom/facebook/datasource/BaseDataSubscriber;", "Ljava/lang/Void;", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "callback", "Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider$PreparationCallback;", "(Lcom/bytedance/android/live/base/model/ImageModel;Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider$PreparationCallback;)V", "alternatives", "", "", "getCallback", "()Lcom/bytedance/android/livesdk/gift/effect/entry/asset/LocalImageProvider$PreparationCallback;", "getImageModel", "()Lcom/bytedance/android/live/base/model/ImageModel;", "onFailureImpl", "", "dataSource", "Lcom/facebook/datasource/DataSource;", "onNewResultImpl", "startNext", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.effect.entry.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.facebook.b.b<Void> {
        private final List<String> a;
        private final ImageModel b;
        private final c c;

        public b(ImageModel imageModel, c cVar) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            l.d(imageModel, "imageModel");
            l.d(cVar2, "callback");
            this.b = imageModel;
            this.c = cVar2;
            List urls = imageModel.getUrls();
            l.b(urls, "imageModel.urls");
            this.a = s.d((Collection) ZeusTransformUtils.preCheckCast(urls, Collection.class, "com.byted.broadcast.lite"));
        }

        public final void a() {
            if (this.a.isEmpty()) {
                com.bytedance.android.live.core.b_.a.e("LocalImageProvider", "Failed to fetch resource " + this.b.getUri());
                this.c.b(this.b);
                return;
            }
            String str = (String) ZeusTransformUtils.preCheckCast(this.a.remove(0), String.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.b_.a.c("LocalImageProvider", "Trying alternative " + str + " of resource " + this.b.getUri());
            com.facebook.drawee.backends.pipeline.c.c().d(com.facebook.imagepipeline.k.b.a(str), (Object) null).a((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite"), (Executor) ZeusTransformUtils.preCheckCast(i.b(), Executor.class, "com.byted.broadcast.lite"));
        }

        public void onFailureImpl(com.facebook.b.c<Void> cVar) {
            com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
            if (cVar2 != null && cVar2.f() != null) {
                com.bytedance.android.live.core.b_.a.a("LocalImageProvider", "Alternative failed", cVar2.f());
            } else {
                com.bytedance.android.live.core.b_.a.d("LocalImageProvider", "Alternative failed");
            }
            a();
        }

        public void onNewResultImpl(com.facebook.b.c<Void> cVar) {
            com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
            if (cVar2 == null) {
                l.a();
            }
            if (cVar2.b()) {
                com.bytedance.android.live.core.b_.a.c("LocalImageProvider", "Resource " + this.b.getUri() + " fetched from network");
                this.c.a(this.b);
            }
        }
    }
}
