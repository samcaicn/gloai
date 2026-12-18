package com.fackbook.imagepipeline;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.cache.disk.b;
import com.facebook.common.internal.k;
import com.facebook.imagepipeline.c.f;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.c.n;
import com.facebook.imagepipeline.c.q;
import com.facebook.imagepipeline.core.e;
import com.facebook.imagepipeline.core.l;
import com.facebook.imagepipeline.e.c;
import com.facebook.imagepipeline.e.d;
import com.facebook.imagepipeline.memory.ae;
import com.facebook.imagepipeline.producers.af;
import com.facebook.imagepipeline.producers.s;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: IImagePipelineOutService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\rH&J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0002\u0010\u001cJ\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\n\u0010\u001f\u001a\u0004\u0018\u00010 H&J\n\u0010!\u001a\u0004\u0018\u00010\"H&J\n\u0010#\u001a\u0004\u0018\u00010$H&J\n\u0010%\u001a\u0004\u0018\u00010&H&J\n\u0010'\u001a\u0004\u0018\u00010(H&J\u000f\u0010)\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0002\u0010\u001cJ\u0010\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014H&J\u0010\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H&J\u000f\u0010,\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0002\u0010\u001cJ\n\u0010-\u001a\u0004\u0018\u00010.H&J\u0012\u0010/\u001a\f\u0012\u0006\b\u0001\u0012\u000201\u0018\u000100H&J\n\u00102\u001a\u0004\u0018\u000103H&J\n\u00104\u001a\u0004\u0018\u000105H&J\n\u00106\u001a\u0004\u0018\u000107H&J\u0010\u00108\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109H&J\u000f\u0010;\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011J\n\u0010<\u001a\u0004\u0018\u00010\rH&¨\u0006="}, d2 = {"Lcom/fackbook/imagepipeline/IImagePipelineOutService;", "", "getBitmapConfig", "Landroid/graphics/Bitmap$Config;", "getCacheKeyFactory", "Lcom/facebook/imagepipeline/cache/CacheKeyFactory;", "getCacheTrimStrategy", "Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;", "getContext", "Landroid/content/Context;", "getCustomImageDiskCacheConfigMap", "Ljava/util/HashMap;", "", "Lcom/facebook/cache/disk/DiskCacheConfig;", "getDiskCacheConfig", "getDiskCacheEnabled", "", "()Ljava/lang/Boolean;", "getDownsampleEnabled", "getEncodedMemoryCacheParams", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "getExecutorSupplier", "Lcom/facebook/imagepipeline/core/ExecutorSupplier;", "getFileCacheFactory", "Lcom/facebook/imagepipeline/core/FileCacheFactory;", "getHttpNetworkTimeout", "", "()Ljava/lang/Integer;", "getImageCacheStatsTracker", "Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;", "getImageDecoder", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "getImageDecoderConfig", "Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;", "getImagePipelineExperiments", "Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;", "getImagePipelineFactory", "Lcom/facebook/imagepipeline/core/ImagePipelineFactory;", "getImageTranscoderFactory", "Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;", "getImageTranscoderType", "getIsPrefetchEnabledSupplier", "getMemoryCacheParams", "getMemoryChunkType", "getMemoryTrimmableRegistry", "Lcom/facebook/common/memory/MemoryTrimmableRegistry;", "getNetworkFetcher", "Lcom/facebook/imagepipeline/producers/NetworkFetcher;", "Lcom/facebook/imagepipeline/producers/FetchState;", "getPlatformBitmapFactory", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "getPoolFactory", "Lcom/facebook/imagepipeline/memory/PoolFactory;", "getProgressiveJpegConfig", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "getRequestListeners", "", "Lcom/facebook/imagepipeline/listener/RequestListener;", "getResizeAndRotateEnabledForNetwork", "getSmallImageDiskCacheConfig", "imagepipeline_noasanRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IImagePipelineOutService {
    Bitmap.Config getBitmapConfig();

    f getCacheKeyFactory();

    h.a getCacheTrimStrategy();

    Context getContext();

    HashMap<String, b> getCustomImageDiskCacheConfigMap();

    b getDiskCacheConfig();

    Boolean getDiskCacheEnabled();

    Boolean getDownsampleEnabled();

    k<q> getEncodedMemoryCacheParams();

    e getExecutorSupplier();

    com.facebook.imagepipeline.core.f getFileCacheFactory();

    Integer getHttpNetworkTimeout();

    n getImageCacheStatsTracker();

    c getImageDecoder();

    d getImageDecoderConfig();

    com.facebook.imagepipeline.core.k getImagePipelineExperiments();

    l getImagePipelineFactory();

    com.facebook.imagepipeline.transcoder.c getImageTranscoderFactory();

    Integer getImageTranscoderType();

    k<Boolean> getIsPrefetchEnabledSupplier();

    k<q> getMemoryCacheParams();

    Integer getMemoryChunkType();

    com.facebook.common.f.d getMemoryTrimmableRegistry();

    af<? extends s> getNetworkFetcher();

    com.facebook.imagepipeline.b_.f getPlatformBitmapFactory();

    ae getPoolFactory();

    com.facebook.imagepipeline.e.e getProgressiveJpegConfig();

    Set<com.facebook.imagepipeline.h.c> getRequestListeners();

    Boolean getResizeAndRotateEnabledForNetwork();

    b getSmallImageDiskCacheConfig();
}
