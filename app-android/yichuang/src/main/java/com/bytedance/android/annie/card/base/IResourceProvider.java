package com.bytedance.android.annie.card.base;

import android.os.AsyncTask;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IResourceProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/card/base/IResourceProvider;", "", "getPendingRequest", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "release", "", "setRequestInterceptor", "interceptor", "Lcom/bytedance/android/annie/card/base/IRequestInterceptor;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IResourceProvider {
    ConcurrentHashMap<String, RequestTask> a();

    /* compiled from: IResourceProvider.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static void a(IResourceProvider iResourceProvider) {
            IResourceProvider iResourceProvider2 = (IResourceProvider) ZeusTransformUtils.wrapperContextForParams(iResourceProvider, IResourceProvider.class, "com.byted.broadcast.lite");
            d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.E;
            l.b(dVar, "AnnieConfigSettingKeys.CANCEL_CDN_PENDING_REQUEST");
            Boolean a2 = dVar.a();
            l.b(a2, "AnnieConfigSettingKeys.C…CDN_PENDING_REQUEST.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Collection<RequestTask> values = iResourceProvider2.a().values();
                l.b(values, "getPendingRequest().values");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    AsyncTask.THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.preCheckCast(new RunnableC0058a((RequestTask) ZeusTransformUtils.preCheckCast(it.next(), RequestTask.class, "com.byted.broadcast.lite")), Runnable.class, "com.byted.broadcast.lite"));
                }
            }
            iResourceProvider2.a().clear();
        }

        /* compiled from: IResourceProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.card.a.f$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class RunnableC0058a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RequestTask f1359a;

            RunnableC0058a(RequestTask requestTask) {
                this.f1359a = requestTask;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f1359a.b();
            }
        }
    }
}
