package com.fackbook.imagepipeline;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.memory.ae;
import com.facebook.imagepipeline.producers.af;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: DefaultImagepipelineConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0087\u0001J\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0004J\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\nJ\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000fJ\u0015\u0010\u0094\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014J\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010!J\u000e\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010!J\u000f\u0010\u0098\u0001\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'J\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010-J\t\u0010\u009a\u0001\u001a\u0004\u0018\u000102J\u000e\u0010\u009b\u0001\u001a\u0004\u0018\u000107¢\u0006\u0002\u00109J\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010<J\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010AJ\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010FJ\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010KJ\n\u0010 \u0001\u001a\u0005\u0018\u00010\u008c\u0001J\t\u0010¡\u0001\u001a\u0004\u0018\u00010PJ\u000e\u0010¢\u0001\u001a\u0004\u0018\u000107¢\u0006\u0002\u00109J\u000f\u0010£\u0001\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010'J\u000f\u0010¤\u0001\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'J\u000e\u0010¥\u0001\u001a\u0004\u0018\u000107¢\u0006\u0002\u00109J\t\u0010¦\u0001\u001a\u0004\u0018\u00010aJ\u0011\u0010§\u0001\u001a\f\u0012\u0006\b\u0001\u0012\u00020g\u0018\u00010fJ\t\u0010¨\u0001\u001a\u0004\u0018\u00010lJ\t\u0010©\u0001\u001a\u0004\u0018\u00010qJ\t\u0010ª\u0001\u001a\u0004\u0018\u00010vJ\u000f\u0010«\u0001\u001a\n\u0012\u0004\u0012\u00020|\u0018\u00010{J\u000e\u0010¬\u0001\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010!J\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0016R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R)\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\b\u001a\u0004\b \u0010!R\u001d\u0010#\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\b\u001a\u0004\b$\u0010!R#\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\b\u001a\u0004\b)\u0010*R\u001d\u0010,\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\b\u001a\u0004\b.\u0010/R\u001d\u00101\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\b\u001a\u0004\b3\u00104R\u001d\u00106\u001a\u0004\u0018\u0001078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\b\u001a\u0004\b8\u00109R\u001d\u0010;\u001a\u0004\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\b\u001a\u0004\b=\u0010>R\u001d\u0010@\u001a\u0004\u0018\u00010A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\b\u001a\u0004\bB\u0010CR\u001d\u0010E\u001a\u0004\u0018\u00010F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\b\u001a\u0004\bG\u0010HR\u001d\u0010J\u001a\u0004\u0018\u00010K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\b\u001a\u0004\bL\u0010MR\u001d\u0010O\u001a\u0004\u0018\u00010P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010\b\u001a\u0004\bQ\u0010RR\u001d\u0010T\u001a\u0004\u0018\u0001078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010\b\u001a\u0004\bU\u00109R#\u0010W\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010\b\u001a\u0004\bX\u0010*R#\u0010Z\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\u0010\b\u001a\u0004\b[\u0010*R\u001d\u0010]\u001a\u0004\u0018\u0001078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010\b\u001a\u0004\b^\u00109R\u001d\u0010`\u001a\u0004\u0018\u00010a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\b\u001a\u0004\bb\u0010cR%\u0010e\u001a\f\u0012\u0006\b\u0001\u0012\u00020g\u0018\u00010f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010\b\u001a\u0004\bh\u0010iR\u001d\u0010k\u001a\u0004\u0018\u00010l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010\b\u001a\u0004\bm\u0010nR\u001d\u0010p\u001a\u0004\u0018\u00010q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010\b\u001a\u0004\br\u0010sR\u001d\u0010u\u001a\u0004\u0018\u00010v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010\b\u001a\u0004\bw\u0010xR#\u0010z\u001a\n\u0012\u0004\u0012\u00020|\u0018\u00010{8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u007f\u0010\b\u001a\u0004\b}\u0010~R \u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010\b\u001a\u0005\b\u0081\u0001\u0010!R \u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010\b\u001a\u0005\b\u0084\u0001\u0010\u001cR\"\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\"\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006®\u0001"}, d2 = {"Lcom/fackbook/imagepipeline/DefaultImagepipelineConfig;", "", "()V", "lazy_CacheKeyFactory", "Lcom/facebook/imagepipeline/cache/CacheKeyFactory;", "getLazy_CacheKeyFactory", "()Lcom/facebook/imagepipeline/cache/CacheKeyFactory;", "lazy_CacheKeyFactory$delegate", "Lkotlin/Lazy;", "lazy_CacheTrimStrategy", "Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;", "getLazy_CacheTrimStrategy", "()Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;", "lazy_CacheTrimStrategy$delegate", "lazy_Context", "Landroid/content/Context;", "getLazy_Context", "()Landroid/content/Context;", "lazy_Context$delegate", "lazy_CustomImageDiskCacheConfigMap", "Ljava/util/HashMap;", "", "Lcom/facebook/cache/disk/DiskCacheConfig;", "getLazy_CustomImageDiskCacheConfigMap", "()Ljava/util/HashMap;", "lazy_CustomImageDiskCacheConfigMap$delegate", "lazy_DiskCacheConfig", "getLazy_DiskCacheConfig", "()Lcom/facebook/cache/disk/DiskCacheConfig;", "lazy_DiskCacheConfig$delegate", "lazy_DiskCacheEnabled", "", "getLazy_DiskCacheEnabled", "()Ljava/lang/Boolean;", "lazy_DiskCacheEnabled$delegate", "lazy_DownsampleEnabled", "getLazy_DownsampleEnabled", "lazy_DownsampleEnabled$delegate", "lazy_EncodedMemoryCacheParams", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "getLazy_EncodedMemoryCacheParams", "()Lcom/facebook/common/internal/Supplier;", "lazy_EncodedMemoryCacheParams$delegate", "lazy_ExecutorSupplier", "Lcom/facebook/imagepipeline/core/ExecutorSupplier;", "getLazy_ExecutorSupplier", "()Lcom/facebook/imagepipeline/core/ExecutorSupplier;", "lazy_ExecutorSupplier$delegate", "lazy_FileCacheFactory", "Lcom/facebook/imagepipeline/core/FileCacheFactory;", "getLazy_FileCacheFactory", "()Lcom/facebook/imagepipeline/core/FileCacheFactory;", "lazy_FileCacheFactory$delegate", "lazy_HttpNetworkTimeout", "", "getLazy_HttpNetworkTimeout", "()Ljava/lang/Integer;", "lazy_HttpNetworkTimeout$delegate", "lazy_ImageCacheStatsTracker", "Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;", "getLazy_ImageCacheStatsTracker", "()Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;", "lazy_ImageCacheStatsTracker$delegate", "lazy_ImageDecoder", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "getLazy_ImageDecoder", "()Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "lazy_ImageDecoder$delegate", "lazy_ImageDecoderConfig", "Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;", "getLazy_ImageDecoderConfig", "()Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;", "lazy_ImageDecoderConfig$delegate", "lazy_ImagePipelineExperiments", "Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;", "getLazy_ImagePipelineExperiments", "()Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;", "lazy_ImagePipelineExperiments$delegate", "lazy_ImageTranscoderFactory", "Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;", "getLazy_ImageTranscoderFactory", "()Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;", "lazy_ImageTranscoderFactory$delegate", "lazy_ImageTranscoderType", "getLazy_ImageTranscoderType", "lazy_ImageTranscoderType$delegate", "lazy_IsPrefetchEnabledSupplier", "getLazy_IsPrefetchEnabledSupplier", "lazy_IsPrefetchEnabledSupplier$delegate", "lazy_MemoryCacheParams", "getLazy_MemoryCacheParams", "lazy_MemoryCacheParams$delegate", "lazy_MemoryChunkType", "getLazy_MemoryChunkType", "lazy_MemoryChunkType$delegate", "lazy_MemoryTrimmableRegistry", "Lcom/facebook/common/memory/MemoryTrimmableRegistry;", "getLazy_MemoryTrimmableRegistry", "()Lcom/facebook/common/memory/MemoryTrimmableRegistry;", "lazy_MemoryTrimmableRegistry$delegate", "lazy_NetworkFetcher", "Lcom/facebook/imagepipeline/producers/NetworkFetcher;", "Lcom/facebook/imagepipeline/producers/FetchState;", "getLazy_NetworkFetcher", "()Lcom/facebook/imagepipeline/producers/NetworkFetcher;", "lazy_NetworkFetcher$delegate", "lazy_PlatformBitmapFactory", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "getLazy_PlatformBitmapFactory", "()Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "lazy_PlatformBitmapFactory$delegate", "lazy_PoolFactory", "Lcom/facebook/imagepipeline/memory/PoolFactory;", "getLazy_PoolFactory", "()Lcom/facebook/imagepipeline/memory/PoolFactory;", "lazy_PoolFactory$delegate", "lazy_ProgressiveJpegConfig", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "getLazy_ProgressiveJpegConfig", "()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "lazy_ProgressiveJpegConfig$delegate", "lazy_RequestListeners", "", "Lcom/facebook/imagepipeline/listener/RequestListener;", "getLazy_RequestListeners", "()Ljava/util/Set;", "lazy_RequestListeners$delegate", "lazy_ResizeAndRotateEnabledForNetwork", "getLazy_ResizeAndRotateEnabledForNetwork", "lazy_ResizeAndRotateEnabledForNetwork$delegate", "lazy_SmallImageDiskCacheConfig", "getLazy_SmallImageDiskCacheConfig", "lazy_SmallImageDiskCacheConfig$delegate", "lazy_bitmapConfig", "Landroid/graphics/Bitmap$Config;", "getLazy_bitmapConfig", "()Landroid/graphics/Bitmap$Config;", "lazy_bitmapConfig$delegate", "lazy_initializer", "Lcom/facebook/imagepipeline/core/ImagePipelineFactory;", "getLazy_initializer", "()Lcom/facebook/imagepipeline/core/ImagePipelineFactory;", "lazy_initializer$delegate", "getBitmapConfig", "getCacheKeyFactory", "getCacheTrimStrategy", "getContext", "getCustomImageDiskCacheConfigMap", "getDiskCacheConfig", "getDiskCacheEnabled", "getDownsampleEnabled", "getEncodedMemoryCacheParams", "getExecutorSupplier", "getFileCacheFactory", "getHttpNetworkTimeout", "getImageCacheStatsTracker", "getImageDecoder", "getImageDecoderConfig", "getImagePipelineExperiments", "getImagePipelineFactory", "getImageTranscoderFactory", "getImageTranscoderType", "getIsPrefetchEnabledSupplier", "getMemoryCacheParams", "getMemoryChunkType", "getMemoryTrimmableRegistry", "getNetworkFetcher", "getPlatformBitmapFactory", "getPoolFactory", "getProgressiveJpegConfig", "getRequestListeners", "getResizeAndRotateEnabledForNetwork", "getSmallImageDiskCacheConfig", "imagepipeline_noasanRelease"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.fackbook.imagepipeline.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultImagepipelineConfig {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_initializer", "getLazy_initializer()Lcom/facebook/imagepipeline/core/ImagePipelineFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_bitmapConfig", "getLazy_bitmapConfig()Landroid/graphics/Bitmap$Config;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_MemoryCacheParams", "getLazy_MemoryCacheParams()Lcom/facebook/common/internal/Supplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_CacheTrimStrategy", "getLazy_CacheTrimStrategy()Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_CacheKeyFactory", "getLazy_CacheKeyFactory()Lcom/facebook/imagepipeline/cache/CacheKeyFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_Context", "getLazy_Context()Landroid/content/Context;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_DownsampleEnabled", "getLazy_DownsampleEnabled()Ljava/lang/Boolean;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_FileCacheFactory", "getLazy_FileCacheFactory()Lcom/facebook/imagepipeline/core/FileCacheFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_EncodedMemoryCacheParams", "getLazy_EncodedMemoryCacheParams()Lcom/facebook/common/internal/Supplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ExecutorSupplier", "getLazy_ExecutorSupplier()Lcom/facebook/imagepipeline/core/ExecutorSupplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ImageCacheStatsTracker", "getLazy_ImageCacheStatsTracker()Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ImageDecoder", "getLazy_ImageDecoder()Lcom/facebook/imagepipeline/decoder/ImageDecoder;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ImageTranscoderFactory", "getLazy_ImageTranscoderFactory()Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ImageTranscoderType", "getLazy_ImageTranscoderType()Ljava/lang/Integer;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_IsPrefetchEnabledSupplier", "getLazy_IsPrefetchEnabledSupplier()Lcom/facebook/common/internal/Supplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_DiskCacheConfig", "getLazy_DiskCacheConfig()Lcom/facebook/cache/disk/DiskCacheConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_MemoryTrimmableRegistry", "getLazy_MemoryTrimmableRegistry()Lcom/facebook/common/memory/MemoryTrimmableRegistry;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_MemoryChunkType", "getLazy_MemoryChunkType()Ljava/lang/Integer;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_NetworkFetcher", "getLazy_NetworkFetcher()Lcom/facebook/imagepipeline/producers/NetworkFetcher;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_HttpNetworkTimeout", "getLazy_HttpNetworkTimeout()Ljava/lang/Integer;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_PlatformBitmapFactory", "getLazy_PlatformBitmapFactory()Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_PoolFactory", "getLazy_PoolFactory()Lcom/facebook/imagepipeline/memory/PoolFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ProgressiveJpegConfig", "getLazy_ProgressiveJpegConfig()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_RequestListeners", "getLazy_RequestListeners()Ljava/util/Set;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ResizeAndRotateEnabledForNetwork", "getLazy_ResizeAndRotateEnabledForNetwork()Ljava/lang/Boolean;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_SmallImageDiskCacheConfig", "getLazy_SmallImageDiskCacheConfig()Lcom/facebook/cache/disk/DiskCacheConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ImageDecoderConfig", "getLazy_ImageDecoderConfig()Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_ImagePipelineExperiments", "getLazy_ImagePipelineExperiments()Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_DiskCacheEnabled", "getLazy_DiskCacheEnabled()Ljava/lang/Boolean;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.v(kotlin.jvm.internal.x.b(DefaultImagepipelineConfig.class), "lazy_CustomImageDiskCacheConfigMap", "getLazy_CustomImageDiskCacheConfigMap()Ljava/util/HashMap;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    public static final DefaultImagepipelineConfig b = new DefaultImagepipelineConfig();
    private static final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(ad.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(ac.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(s.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g h = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(g.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g j = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(j.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g k = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(h.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(i.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g m = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(l.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g n = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(m.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g o = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(p.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g p = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(q.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g q = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(r.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g r = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g s = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(u.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g t = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(t.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g u = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(v.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g v = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(k.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g w = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(w.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g x = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(x.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g y = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(y.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g z = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(z.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g A = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(aa.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g B = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(ab.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g C = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(n.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g D = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(o.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g E = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(glide.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final kotlin.g F = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    private final com.facebook.imagepipeline.core.l D() {
        kotlin.g gVar = c;
        kotlin.c.h hVar = a[0];
        return (com.facebook.imagepipeline.core.l) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.core.l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Bitmap.Config E() {
        kotlin.g gVar = d;
        kotlin.c.h hVar = a[1];
        return (Bitmap.Config) ZeusTransformUtils.preCheckCast(gVar.a(), Bitmap.Config.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> F() {
        kotlin.g gVar = e;
        kotlin.c.h hVar = a[2];
        return (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final h.a G() {
        kotlin.g gVar = f;
        kotlin.c.h hVar = a[3];
        return (h.a) ZeusTransformUtils.preCheckCast(gVar.a(), h.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.c.f H() {
        kotlin.g gVar = g;
        kotlin.c.h hVar = a[4];
        return (com.facebook.imagepipeline.c.f) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Context I() {
        kotlin.g gVar = h;
        kotlin.c.h hVar = a[5];
        return (Context) ZeusTransformUtils.preCheckCast(gVar.a(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Boolean J() {
        kotlin.g gVar = i;
        kotlin.c.h hVar = a[6];
        return (Boolean) ZeusTransformUtils.preCheckCast(gVar.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.core.f K() {
        kotlin.g gVar = j;
        kotlin.c.h hVar = a[7];
        return (com.facebook.imagepipeline.core.f) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.core.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> L() {
        kotlin.g gVar = k;
        kotlin.c.h hVar = a[8];
        return (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.core.e M() {
        kotlin.g gVar = l;
        kotlin.c.h hVar = a[9];
        return (com.facebook.imagepipeline.core.e) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.core.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.c.n N() {
        kotlin.g gVar = m;
        kotlin.c.h hVar = a[10];
        return (com.facebook.imagepipeline.c.n) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.c.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.e.c O() {
        kotlin.g gVar = n;
        kotlin.c.h hVar = a[11];
        return (com.facebook.imagepipeline.e.c) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.transcoder.c P() {
        kotlin.g gVar = o;
        kotlin.c.h hVar = a[12];
        return (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Integer Q() {
        kotlin.g gVar = p;
        kotlin.c.h hVar = a[13];
        return (Integer) ZeusTransformUtils.preCheckCast(gVar.a(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.common.internal.k<Boolean> R() {
        kotlin.g gVar = q;
        kotlin.c.h hVar = a[14];
        return (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.cache.disk.b S() {
        kotlin.g gVar = r;
        kotlin.c.h hVar = a[15];
        return (com.facebook.cache.disk.b) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.cache.disk.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.common.f.d T() {
        kotlin.g gVar = s;
        kotlin.c.h hVar = a[16];
        return (com.facebook.common.f.d) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Integer U() {
        kotlin.g gVar = t;
        kotlin.c.h hVar = a[17];
        return (Integer) ZeusTransformUtils.preCheckCast(gVar.a(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final af<? extends com.facebook.imagepipeline.producers.s> V() {
        kotlin.g gVar = u;
        kotlin.c.h hVar = a[18];
        return (af) ZeusTransformUtils.preCheckCast(gVar.a(), af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Integer W() {
        kotlin.g gVar = v;
        kotlin.c.h hVar = a[19];
        return (Integer) ZeusTransformUtils.preCheckCast(gVar.a(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.b_.f X() {
        kotlin.g gVar = w;
        kotlin.c.h hVar = a[20];
        return (com.facebook.imagepipeline.b_.f) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.b_.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final ae Y() {
        kotlin.g gVar = x;
        kotlin.c.h hVar = a[21];
        return (ae) ZeusTransformUtils.preCheckCast(gVar.a(), ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.e.e Z() {
        kotlin.g gVar = y;
        kotlin.c.h hVar = a[22];
        return (com.facebook.imagepipeline.e.e) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Set<com.facebook.imagepipeline.h.c> aa() {
        kotlin.g gVar = z;
        kotlin.c.h hVar = a[23];
        return (Set) ZeusTransformUtils.preCheckCast(gVar.a(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Boolean ab() {
        kotlin.g gVar = A;
        kotlin.c.h hVar = a[24];
        return (Boolean) ZeusTransformUtils.preCheckCast(gVar.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.cache.disk.b ac() {
        kotlin.g gVar = B;
        kotlin.c.h hVar = a[25];
        return (com.facebook.cache.disk.b) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.cache.disk.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.e.d ad() {
        kotlin.g gVar = C;
        kotlin.c.h hVar = a[26];
        return (com.facebook.imagepipeline.e.d) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.e.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final com.facebook.imagepipeline.core.k ae() {
        kotlin.g gVar = D;
        kotlin.c.h hVar = a[27];
        return (com.facebook.imagepipeline.core.k) ZeusTransformUtils.preCheckCast(gVar.a(), com.facebook.imagepipeline.core.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Boolean af() {
        kotlin.g gVar = E;
        kotlin.c.h hVar = a[28];
        return (Boolean) ZeusTransformUtils.preCheckCast(gVar.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final HashMap<String, com.facebook.cache.disk.b> ag() {
        kotlin.g gVar = F;
        kotlin.c.h hVar = a[29];
        return (HashMap) ZeusTransformUtils.preCheckCast(gVar.a(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<Context> {
        public static final c a = new c();

        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Context a() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iImagePipelineOutService.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return null;
        }
    }

    private DefaultImagepipelineConfig() {
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/core/ImagePipelineFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ad extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.core.l> {
        public static final ad a = new ad();

        ad() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.core.l invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getImagePipelineFactory();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap$Config;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ac extends kotlin.jvm.internal.m implements Function0<Bitmap.Config> {
        public static final ac a = new ac();

        ac() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bitmap.Config invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getBitmapConfig();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class s extends kotlin.jvm.internal.m implements Function0<com.facebook.common.internal.k<com.facebook.imagepipeline.c.q>> {
        public static final s a = new s();

        s() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getMemoryCacheParams();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<h.a> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h.a invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getCacheTrimStrategy();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/cache/CacheKeyFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.c.f> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.c.f invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getCacheKeyFactory();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<Boolean> {
        public static final g a = new g();

        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getDownsampleEnabled();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/core/FileCacheFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.core.f> {
        public static final j a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.core.f invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getFileCacheFactory();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<com.facebook.common.internal.k<com.facebook.imagepipeline.c.q>> {
        public static final h a = new h();

        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getEncodedMemoryCacheParams();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/core/ExecutorSupplier;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.core.e> {
        public static final i a = new i();

        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.core.e invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getExecutorSupplier();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.c.n> {
        public static final l a = new l();

        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.c.n invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getImageCacheStatsTracker();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.e.c> {
        public static final m a = new m();

        m() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.e.c invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getImageDecoder();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class p extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.transcoder.c> {
        public static final p a = new p();

        p() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.transcoder.c invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getImageTranscoderFactory();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class q extends kotlin.jvm.internal.m implements Function0<Integer> {
        public static final q a = new q();

        q() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getImageTranscoderType();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/common/internal/Supplier;", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class r extends kotlin.jvm.internal.m implements Function0<com.facebook.common.internal.k<Boolean>> {
        public static final r a = new r();

        r() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.internal.k<Boolean> invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getIsPrefetchEnabledSupplier();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/cache/disk/DiskCacheConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<com.facebook.cache.disk.b> {
        public static final e a = new e();

        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.cache.disk.b invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getDiskCacheConfig();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/common/memory/MemoryTrimmableRegistry;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class u extends kotlin.jvm.internal.m implements Function0<com.facebook.common.f.d> {
        public static final u a = new u();

        u() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.f.d invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getMemoryTrimmableRegistry();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class t extends kotlin.jvm.internal.m implements Function0<Integer> {
        public static final t a = new t();

        t() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getMemoryChunkType();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/producers/NetworkFetcher;", "Lcom/facebook/imagepipeline/producers/FetchState;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class v extends kotlin.jvm.internal.m implements Function0<af<? extends com.facebook.imagepipeline.producers.s>> {
        public static final v a = new v();

        v() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final af<? extends com.facebook.imagepipeline.producers.s> invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getNetworkFetcher();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function0<Integer> {
        public static final k a = new k();

        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getHttpNetworkTimeout();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class w extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.b_.f> {
        public static final w a = new w();

        w() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.b_.f invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getPlatformBitmapFactory();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/memory/PoolFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class x extends kotlin.jvm.internal.m implements Function0<ae> {
        public static final x a = new x();

        x() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ae invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getPoolFactory();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class y extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.e.e> {
        public static final y a = new y();

        y() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.e.e invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getProgressiveJpegConfig();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/facebook/imagepipeline/listener/RequestListener;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class z extends kotlin.jvm.internal.m implements Function0<Set<? extends com.facebook.imagepipeline.h.c>> {
        public static final z a = new z();

        z() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<com.facebook.imagepipeline.h.c> invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getRequestListeners();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class aa extends kotlin.jvm.internal.m implements Function0<Boolean> {
        public static final aa a = new aa();

        aa() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getResizeAndRotateEnabledForNetwork();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/cache/disk/DiskCacheConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ab extends kotlin.jvm.internal.m implements Function0<com.facebook.cache.disk.b> {
        public static final ab a = new ab();

        ab() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.cache.disk.b invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getSmallImageDiskCacheConfig();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.e.d> {
        public static final n a = new n();

        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.e.d invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getImageDecoderConfig();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.core.k> {
        public static final o a = new o();

        o() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.core.k invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getImagePipelineExperiments();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<Boolean> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getDiskCacheEnabled();
            }
            return null;
        }
    }

    /* compiled from: DefaultImagepipelineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Lcom/facebook/cache/disk/DiskCacheConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.fackbook.imagepipeline.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<HashMap<String, com.facebook.cache.disk.b>> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, com.facebook.cache.disk.b> invoke() {
            IImagePipelineOutService iImagePipelineOutService = (IImagePipelineOutService) ZeusTransformUtils.preCheckCast(com.ss.android.ugc.aweme.framework.services.e.a().a(IImagePipelineOutService.class), IImagePipelineOutService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iImagePipelineOutService != null) {
                return iImagePipelineOutService.getCustomImageDiskCacheConfigMap();
            }
            return null;
        }
    }

    public final com.facebook.imagepipeline.core.l a() {
        return D();
    }

    public final Bitmap.Config b() {
        return E();
    }

    public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> c() {
        return F();
    }

    public final h.a d() {
        return G();
    }

    public final com.facebook.imagepipeline.c.f e() {
        return H();
    }

    public final Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(I(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Boolean f() {
        return J();
    }

    public final com.facebook.imagepipeline.core.f g() {
        return K();
    }

    public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> h() {
        return L();
    }

    public final com.facebook.imagepipeline.core.e i() {
        return M();
    }

    public final com.facebook.imagepipeline.c.n j() {
        return N();
    }

    public final com.facebook.imagepipeline.e.c k() {
        return O();
    }

    public final com.facebook.imagepipeline.transcoder.c l() {
        return P();
    }

    public final Integer m() {
        return Q();
    }

    public final com.facebook.common.internal.k<Boolean> n() {
        return R();
    }

    public final com.facebook.cache.disk.b o() {
        return S();
    }

    public final com.facebook.common.f.d p() {
        return T();
    }

    public final Integer q() {
        return U();
    }

    public final af<? extends com.facebook.imagepipeline.producers.s> r() {
        return V();
    }

    public final Integer s() {
        return W();
    }

    public final com.facebook.imagepipeline.b_.f t() {
        return X();
    }

    public final ae u() {
        return Y();
    }

    public final com.facebook.imagepipeline.e.e v() {
        return Z();
    }

    public final Set<com.facebook.imagepipeline.h.c> w() {
        return aa();
    }

    public final Boolean x() {
        return ab();
    }

    public final com.facebook.cache.disk.b y() {
        return ac();
    }

    public final com.facebook.imagepipeline.e.d z() {
        return ad();
    }

    public final com.facebook.imagepipeline.core.k A() {
        return ae();
    }

    public final Boolean B() {
        return af();
    }

    public final HashMap<String, com.facebook.cache.disk.b> C() {
        return ag();
    }
}
