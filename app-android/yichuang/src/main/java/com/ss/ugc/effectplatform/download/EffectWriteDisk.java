package com.ss.ugc.effectplatform.download;

import c.a.d.a.c;
import com.ss.ugc.effectplatform.cache.EffectCacheManager;
import com.ss.ugc.effectplatform.cache.EffectDiskLruCache;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.cache.disklrucache.DiskLruCache;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.util.FileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectWriteDisk.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/ss/ugc/effectplatform/download/EffectWriteDisk;", "Lcom/ss/ugc/effectplatform/download/IWriteDisk;", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "(Lcom/ss/ugc/effectplatform/model/Effect;)V", "getEffect", "()Lcom/ss/ugc/effectplatform/model/Effect;", "execWrite", "", "inputStream", "Lbytekn/foundation/io/file/FileInputStream;", "contentLength", "", "listener", "Lcom/ss/ugc/effectplatform/download/DownloadListener;", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.d.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectWriteDisk implements IWriteDisk {
    public static final a a = new a(null);
    private final Effect b;

    /* compiled from: EffectWriteDisk.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "progress", "", "contentLength", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.d.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class b extends Lambda implements Function2<Integer, Long, ab> {
        final /* synthetic */ DownloadListener a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(DownloadListener downloadListener) {
            super(2);
            this.a = (DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, "com.byted.broadcast.lite");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ ab invoke(Integer num, Long l) {
            a(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue());
            return ab.a;
        }

        public final void a(int i, long j) {
            DownloadListener downloadListener = this.a;
            if (downloadListener != null) {
                downloadListener.a(i, j);
            }
        }
    }

    public EffectWriteDisk(Effect effect) {
        l.d(effect, "effect");
        this.b = effect;
    }

    /* compiled from: EffectWriteDisk.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/download/EffectWriteDisk$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.d.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.ss.ugc.effectplatform.download.IWriteDisk
    public String a(c inputStream, long j, DownloadListener downloadListener) {
        DownloadListener downloadListener2 = (DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, "com.byted.broadcast.lite");
        l.d(inputStream, "inputStream");
        String b2 = FileUtils.a.b(this.b.getZipPath());
        if (b2 == null) {
            return null;
        }
        ICache a2 = EffectCacheManager.a.a(b2);
        if (ZeusTransformUtils.instanceOf(a2, EffectDiskLruCache.class)) {
            EffectDiskLruCache effectDiskLruCache = (EffectDiskLruCache) ZeusTransformUtils.preCheckCast(a2, EffectDiskLruCache.class, "com.byted.broadcast.lite");
            Effect effect = this.b;
            return effectDiskLruCache.a(effect, inputStream, effect.getFile_url().getUri(), j, (Function2<? super Integer, ? super Long, ab>) ZeusTransformUtils.preCheckCast(new b(downloadListener2), Function2.class, "com.byted.broadcast.lite"));
        }
        String a3 = DiskLruCache.a.a(this.b.getId() + ".zip");
        if (a2 != null) {
            a2.a(a3, inputStream);
        }
        return this.b.getZipPath();
    }
}
