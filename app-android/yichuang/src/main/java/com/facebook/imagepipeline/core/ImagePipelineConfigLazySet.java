package com.facebook.imagepipeline.core;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.memory.ae;
import com.facebook.imagepipeline.producers.af;
import com.facebook.imagepipeline.utils.LazySet;
import com.fackbook.imagepipeline.DefaultImagepipelineConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: ImagePipelineConfigLazySet.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R/\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR;\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R/\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u000b\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R/\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0003\u001a\u0004\u0018\u00010\"8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u000b\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'RG\u0010,\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0018\u00010)2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u000b\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R/\u00103\u001a\u0004\u0018\u0001022\b\u0010\u0003\u001a\u0004\u0018\u0001028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u000b\u001a\u0004\b4\u00105\"\u0004\b6\u00107R/\u00109\u001a\u0004\u0018\u0001022\b\u0010\u0003\u001a\u0004\u0018\u0001028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u000b\u001a\u0004\b:\u00105\"\u0004\b;\u00107R;\u0010=\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\u000b\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R/\u0010B\u001a\u0004\u0018\u00010A2\b\u0010\u0003\u001a\u0004\u0018\u00010A8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010\u000b\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR/\u0010I\u001a\u0004\u0018\u00010H2\b\u0010\u0003\u001a\u0004\u0018\u00010H8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010\u000b\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR/\u0010P\u001a\u0004\u0018\u00010O2\b\u0010\u0003\u001a\u0004\u0018\u00010O8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010\u000b\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR/\u0010W\u001a\u0004\u0018\u00010V2\b\u0010\u0003\u001a\u0004\u0018\u00010V8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\u0010\u000b\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R/\u0010^\u001a\u0004\u0018\u00010]2\b\u0010\u0003\u001a\u0004\u0018\u00010]8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010\u000b\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR/\u0010e\u001a\u0004\u0018\u00010d2\b\u0010\u0003\u001a\u0004\u0018\u00010d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010\u000b\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR/\u0010l\u001a\u0004\u0018\u00010k2\b\u0010\u0003\u001a\u0004\u0018\u00010k8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010\u000b\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR/\u0010s\u001a\u0004\u0018\u00010r2\b\u0010\u0003\u001a\u0004\u0018\u00010r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010\u000b\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR/\u0010y\u001a\u0004\u0018\u00010O2\b\u0010\u0003\u001a\u0004\u0018\u00010O8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010\u000b\u001a\u0004\bz\u0010R\"\u0004\b{\u0010TR<\u0010}\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\f2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0013\n\u0005\b\u0080\u0001\u0010\u000b\u001a\u0004\b~\u0010\u0010\"\u0004\b\u007f\u0010\u0012R5\u0010\u0081\u0001\u001a\u0004\u0018\u00010+2\b\u0010\u0003\u001a\u0004\u0018\u00010+8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0086\u0001\u0010\u000b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R3\u0010\u0087\u0001\u001a\u0004\u0018\u00010O2\b\u0010\u0003\u001a\u0004\u0018\u00010O8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010\u000b\u001a\u0005\b\u0088\u0001\u0010R\"\u0005\b\u0089\u0001\u0010TR7\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00012\t\u0010\u0003\u001a\u0005\u0018\u00010\u008b\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0091\u0001\u0010\u000b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001RI\u0010\u0094\u0001\u001a\u000e\u0012\u0007\b\u0001\u0012\u00030\u0093\u0001\u0018\u00010\u0092\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0007\b\u0001\u0012\u00030\u0093\u0001\u0018\u00010\u0092\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0099\u0001\u0010\u000b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R7\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00012\t\u0010\u0003\u001a\u0005\u0018\u00010\u009a\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b \u0001\u0010\u000b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R7\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\t\u0010\u0003\u001a\u0005\u0018\u00010¡\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b§\u0001\u0010\u000b\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R7\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00012\t\u0010\u0003\u001a\u0005\u0018\u00010¨\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b®\u0001\u0010\u000b\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001RE\u0010±\u0001\u001a\f\u0012\u0005\u0012\u00030°\u0001\u0018\u00010¯\u00012\u0010\u0010\u0003\u001a\f\u0012\u0005\u0012\u00030°\u0001\u0018\u00010¯\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b¶\u0001\u0010\u000b\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R3\u0010·\u0001\u001a\u0004\u0018\u0001022\b\u0010\u0003\u001a\u0004\u0018\u0001028F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bº\u0001\u0010\u000b\u001a\u0005\b¸\u0001\u00105\"\u0005\b¹\u0001\u00107R5\u0010»\u0001\u001a\u0004\u0018\u00010+2\b\u0010\u0003\u001a\u0004\u0018\u00010+8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b¾\u0001\u0010\u000b\u001a\u0006\b¼\u0001\u0010\u0083\u0001\"\u0006\b½\u0001\u0010\u0085\u0001¨\u0006¿\u0001"}, d2 = {"Lcom/facebook/imagepipeline/core/ImagePipelineConfigLazySet;", "", "()V", "<set-?>", "Landroid/graphics/Bitmap$Config;", "mBitmapConfig", "getMBitmapConfig", "()Landroid/graphics/Bitmap$Config;", "setMBitmapConfig", "(Landroid/graphics/Bitmap$Config;)V", "mBitmapConfig$delegate", "Lcom/facebook/imagepipeline/utils/LazySet;", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "mBitmapMemoryCacheParamsSupplier", "getMBitmapMemoryCacheParamsSupplier", "()Lcom/facebook/common/internal/Supplier;", "setMBitmapMemoryCacheParamsSupplier", "(Lcom/facebook/common/internal/Supplier;)V", "mBitmapMemoryCacheParamsSupplier$delegate", "Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;", "mBitmapMemoryCacheTrimStrategy", "getMBitmapMemoryCacheTrimStrategy", "()Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;", "setMBitmapMemoryCacheTrimStrategy", "(Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;)V", "mBitmapMemoryCacheTrimStrategy$delegate", "Lcom/facebook/imagepipeline/cache/CacheKeyFactory;", "mCacheKeyFactory", "getMCacheKeyFactory", "()Lcom/facebook/imagepipeline/cache/CacheKeyFactory;", "setMCacheKeyFactory", "(Lcom/facebook/imagepipeline/cache/CacheKeyFactory;)V", "mCacheKeyFactory$delegate", "Landroid/content/Context;", "mContext", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext$delegate", "Ljava/util/HashMap;", "", "Lcom/facebook/cache/disk/DiskCacheConfig;", "mCustomImageDiskCacheConfigMap", "getMCustomImageDiskCacheConfigMap", "()Ljava/util/HashMap;", "setMCustomImageDiskCacheConfigMap", "(Ljava/util/HashMap;)V", "mCustomImageDiskCacheConfigMap$delegate", "", "mDiskCacheEnabled", "getMDiskCacheEnabled", "()Ljava/lang/Boolean;", "setMDiskCacheEnabled", "(Ljava/lang/Boolean;)V", "mDiskCacheEnabled$delegate", "mDownsampleEnabled", "getMDownsampleEnabled", "setMDownsampleEnabled", "mDownsampleEnabled$delegate", "mEncodedMemoryCacheParamsSupplier", "getMEncodedMemoryCacheParamsSupplier", "setMEncodedMemoryCacheParamsSupplier", "mEncodedMemoryCacheParamsSupplier$delegate", "Lcom/facebook/imagepipeline/core/ExecutorSupplier;", "mExecutorSupplier", "getMExecutorSupplier", "()Lcom/facebook/imagepipeline/core/ExecutorSupplier;", "setMExecutorSupplier", "(Lcom/facebook/imagepipeline/core/ExecutorSupplier;)V", "mExecutorSupplier$delegate", "Lcom/facebook/imagepipeline/core/FileCacheFactory;", "mFileCacheFactory", "getMFileCacheFactory", "()Lcom/facebook/imagepipeline/core/FileCacheFactory;", "setMFileCacheFactory", "(Lcom/facebook/imagepipeline/core/FileCacheFactory;)V", "mFileCacheFactory$delegate", "", "mHttpNetworkTimeout", "getMHttpNetworkTimeout", "()Ljava/lang/Integer;", "setMHttpNetworkTimeout", "(Ljava/lang/Integer;)V", "mHttpNetworkTimeout$delegate", "Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;", "mImageCacheStatsTracker", "getMImageCacheStatsTracker", "()Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;", "setMImageCacheStatsTracker", "(Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;)V", "mImageCacheStatsTracker$delegate", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "mImageDecoder", "getMImageDecoder", "()Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "setMImageDecoder", "(Lcom/facebook/imagepipeline/decoder/ImageDecoder;)V", "mImageDecoder$delegate", "Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;", "mImageDecoderConfig", "getMImageDecoderConfig", "()Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;", "setMImageDecoderConfig", "(Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;)V", "mImageDecoderConfig$delegate", "Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;", "mImagePipelineExperiments", "getMImagePipelineExperiments", "()Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;", "setMImagePipelineExperiments", "(Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;)V", "mImagePipelineExperiments$delegate", "Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;", "mImageTranscoderFactory", "getMImageTranscoderFactory", "()Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;", "setMImageTranscoderFactory", "(Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;)V", "mImageTranscoderFactory$delegate", "mImageTranscoderType", "getMImageTranscoderType", "setMImageTranscoderType", "mImageTranscoderType$delegate", "mIsPrefetchEnabledSupplier", "getMIsPrefetchEnabledSupplier", "setMIsPrefetchEnabledSupplier", "mIsPrefetchEnabledSupplier$delegate", "mMainDiskCacheConfig", "getMMainDiskCacheConfig", "()Lcom/facebook/cache/disk/DiskCacheConfig;", "setMMainDiskCacheConfig", "(Lcom/facebook/cache/disk/DiskCacheConfig;)V", "mMainDiskCacheConfig$delegate", "mMemoryChunkType", "getMMemoryChunkType", "setMMemoryChunkType", "mMemoryChunkType$delegate", "Lcom/facebook/common/memory/MemoryTrimmableRegistry;", "mMemoryTrimmableRegistry", "getMMemoryTrimmableRegistry", "()Lcom/facebook/common/memory/MemoryTrimmableRegistry;", "setMMemoryTrimmableRegistry", "(Lcom/facebook/common/memory/MemoryTrimmableRegistry;)V", "mMemoryTrimmableRegistry$delegate", "Lcom/facebook/imagepipeline/producers/NetworkFetcher;", "Lcom/facebook/imagepipeline/producers/FetchState;", "mNetworkFetcher", "getMNetworkFetcher", "()Lcom/facebook/imagepipeline/producers/NetworkFetcher;", "setMNetworkFetcher", "(Lcom/facebook/imagepipeline/producers/NetworkFetcher;)V", "mNetworkFetcher$delegate", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "mPlatformBitmapFactory", "getMPlatformBitmapFactory", "()Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "setMPlatformBitmapFactory", "(Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;)V", "mPlatformBitmapFactory$delegate", "Lcom/facebook/imagepipeline/memory/PoolFactory;", "mPoolFactory", "getMPoolFactory", "()Lcom/facebook/imagepipeline/memory/PoolFactory;", "setMPoolFactory", "(Lcom/facebook/imagepipeline/memory/PoolFactory;)V", "mPoolFactory$delegate", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "mProgressiveJpegConfig", "getMProgressiveJpegConfig", "()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "setMProgressiveJpegConfig", "(Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;)V", "mProgressiveJpegConfig$delegate", "", "Lcom/facebook/imagepipeline/listener/RequestListener;", "mRequestListeners", "getMRequestListeners", "()Ljava/util/Set;", "setMRequestListeners", "(Ljava/util/Set;)V", "mRequestListeners$delegate", "mResizeAndRotateEnabledForNetwork", "getMResizeAndRotateEnabledForNetwork", "setMResizeAndRotateEnabledForNetwork", "mResizeAndRotateEnabledForNetwork$delegate", "mSmallImageDiskCacheConfig", "getMSmallImageDiskCacheConfig", "setMSmallImageDiskCacheConfig", "mSmallImageDiskCacheConfig$delegate", "imagepipeline_noasanRelease"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.facebook.imagepipeline.core.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ImagePipelineConfigLazySet {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mBitmapConfig", "getMBitmapConfig()Landroid/graphics/Bitmap$Config;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mBitmapMemoryCacheParamsSupplier", "getMBitmapMemoryCacheParamsSupplier()Lcom/facebook/common/internal/Supplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mBitmapMemoryCacheTrimStrategy", "getMBitmapMemoryCacheTrimStrategy()Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mCacheKeyFactory", "getMCacheKeyFactory()Lcom/facebook/imagepipeline/cache/CacheKeyFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mContext", "getMContext()Landroid/content/Context;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mDownsampleEnabled", "getMDownsampleEnabled()Ljava/lang/Boolean;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mFileCacheFactory", "getMFileCacheFactory()Lcom/facebook/imagepipeline/core/FileCacheFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mEncodedMemoryCacheParamsSupplier", "getMEncodedMemoryCacheParamsSupplier()Lcom/facebook/common/internal/Supplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mExecutorSupplier", "getMExecutorSupplier()Lcom/facebook/imagepipeline/core/ExecutorSupplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mImageCacheStatsTracker", "getMImageCacheStatsTracker()Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mImageDecoder", "getMImageDecoder()Lcom/facebook/imagepipeline/decoder/ImageDecoder;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mImageTranscoderFactory", "getMImageTranscoderFactory()Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mImageTranscoderType", "getMImageTranscoderType()Ljava/lang/Integer;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mIsPrefetchEnabledSupplier", "getMIsPrefetchEnabledSupplier()Lcom/facebook/common/internal/Supplier;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mMainDiskCacheConfig", "getMMainDiskCacheConfig()Lcom/facebook/cache/disk/DiskCacheConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mMemoryTrimmableRegistry", "getMMemoryTrimmableRegistry()Lcom/facebook/common/memory/MemoryTrimmableRegistry;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mMemoryChunkType", "getMMemoryChunkType()Ljava/lang/Integer;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mNetworkFetcher", "getMNetworkFetcher()Lcom/facebook/imagepipeline/producers/NetworkFetcher;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mHttpNetworkTimeout", "getMHttpNetworkTimeout()Ljava/lang/Integer;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mPlatformBitmapFactory", "getMPlatformBitmapFactory()Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mPoolFactory", "getMPoolFactory()Lcom/facebook/imagepipeline/memory/PoolFactory;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mProgressiveJpegConfig", "getMProgressiveJpegConfig()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mRequestListeners", "getMRequestListeners()Ljava/util/Set;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mResizeAndRotateEnabledForNetwork", "getMResizeAndRotateEnabledForNetwork()Ljava/lang/Boolean;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mSmallImageDiskCacheConfig", "getMSmallImageDiskCacheConfig()Lcom/facebook/cache/disk/DiskCacheConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mImageDecoderConfig", "getMImageDecoderConfig()Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mImagePipelineExperiments", "getMImagePipelineExperiments()Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mDiskCacheEnabled", "getMDiskCacheEnabled()Ljava/lang/Boolean;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (kotlin.c.h) ZeusTransformUtils.preCheckCast(kotlin.jvm.internal.x.a(new kotlin.jvm.internal.p(kotlin.jvm.internal.x.b(ImagePipelineConfigLazySet.class), "mCustomImageDiskCacheConfigMap", "getMCustomImageDiskCacheConfigMap()Ljava/util/HashMap;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    private final LazySet b = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet c = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet d = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet e = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet f = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet g = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(h.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet h = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(k.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet i = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(i.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet j = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(j.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet k = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(m.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet l = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(n.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet m = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(q.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet n = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(r.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet o = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(s.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet p = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(t.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet q = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(v.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet r = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(u.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet s = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(w.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet t = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(l.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet u = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(x.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet v = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(y.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet w = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(z.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet x = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(aa.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet y = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(ab.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet z = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(ac.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet A = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(o.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet B = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(p.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet C = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(g.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final LazySet D = com.facebook.imagepipeline.utils.c.a((Function0) ZeusTransformUtils.preCheckCast(glide.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<Context> {
        public static final e a = new e();

        e() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Context a() {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DefaultImagepipelineConfig.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap$Config;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<Bitmap.Config> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bitmap.Config invoke() {
            return DefaultImagepipelineConfig.b.b();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<com.facebook.common.internal.k<com.facebook.imagepipeline.c.q>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> invoke() {
            return DefaultImagepipelineConfig.b.c();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<h.a> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h.a invoke() {
            return DefaultImagepipelineConfig.b.d();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/cache/CacheKeyFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.c.f> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.c.f invoke() {
            return DefaultImagepipelineConfig.b.e();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<Boolean> {
        public static final h a = new h();

        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return DefaultImagepipelineConfig.b.f();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/core/FileCacheFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.core.f> {
        public static final k a = new k();

        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.core.f invoke() {
            return DefaultImagepipelineConfig.b.g();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/common/internal/Supplier;", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<com.facebook.common.internal.k<com.facebook.imagepipeline.c.q>> {
        public static final i a = new i();

        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> invoke() {
            return DefaultImagepipelineConfig.b.h();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/core/ExecutorSupplier;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.core.e> {
        public static final j a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.core.e invoke() {
            return DefaultImagepipelineConfig.b.i();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.c.n> {
        public static final m a = new m();

        m() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.c.n invoke() {
            return DefaultImagepipelineConfig.b.j();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.e.c> {
        public static final n a = new n();

        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.e.c invoke() {
            return DefaultImagepipelineConfig.b.k();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class q extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.transcoder.c> {
        public static final q a = new q();

        q() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.transcoder.c invoke() {
            return DefaultImagepipelineConfig.b.l();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class r extends kotlin.jvm.internal.m implements Function0<Integer> {
        public static final r a = new r();

        r() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return DefaultImagepipelineConfig.b.m();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/common/internal/Supplier;", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class s extends kotlin.jvm.internal.m implements Function0<com.facebook.common.internal.k<Boolean>> {
        public static final s a = new s();

        s() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.internal.k<Boolean> invoke() {
            return DefaultImagepipelineConfig.b.n();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/cache/disk/DiskCacheConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class t extends kotlin.jvm.internal.m implements Function0<com.facebook.cache.disk.b> {
        public static final t a = new t();

        t() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.cache.disk.b invoke() {
            return DefaultImagepipelineConfig.b.o();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/common/memory/MemoryTrimmableRegistry;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class v extends kotlin.jvm.internal.m implements Function0<com.facebook.common.f.d> {
        public static final v a = new v();

        v() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.common.f.d invoke() {
            return DefaultImagepipelineConfig.b.p();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class u extends kotlin.jvm.internal.m implements Function0<Integer> {
        public static final u a = new u();

        u() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return DefaultImagepipelineConfig.b.q();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/producers/NetworkFetcher;", "Lcom/facebook/imagepipeline/producers/FetchState;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class w extends kotlin.jvm.internal.m implements Function0<af<? extends com.facebook.imagepipeline.producers.s>> {
        public static final w a = new w();

        w() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final af<? extends com.facebook.imagepipeline.producers.s> invoke() {
            return DefaultImagepipelineConfig.b.r();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<Integer> {
        public static final l a = new l();

        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return DefaultImagepipelineConfig.b.s();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class x extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.b_.f> {
        public static final x a = new x();

        x() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.b_.f invoke() {
            return DefaultImagepipelineConfig.b.t();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/memory/PoolFactory;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class y extends kotlin.jvm.internal.m implements Function0<ae> {
        public static final y a = new y();

        y() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ae invoke() {
            return DefaultImagepipelineConfig.b.u();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class z extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.e.e> {
        public static final z a = new z();

        z() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.e.e invoke() {
            return DefaultImagepipelineConfig.b.v();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/facebook/imagepipeline/listener/RequestListener;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class aa extends kotlin.jvm.internal.m implements Function0<Set<? extends com.facebook.imagepipeline.h.c>> {
        public static final aa a = new aa();

        aa() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<com.facebook.imagepipeline.h.c> invoke() {
            return DefaultImagepipelineConfig.b.w();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ab extends kotlin.jvm.internal.m implements Function0<Boolean> {
        public static final ab a = new ab();

        ab() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return DefaultImagepipelineConfig.b.x();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/cache/disk/DiskCacheConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ac extends kotlin.jvm.internal.m implements Function0<com.facebook.cache.disk.b> {
        public static final ac a = new ac();

        ac() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.cache.disk.b invoke() {
            return DefaultImagepipelineConfig.b.y();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.e.d> {
        public static final o a = new o();

        o() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.e.d invoke() {
            return DefaultImagepipelineConfig.b.z();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class p extends kotlin.jvm.internal.m implements Function0<com.facebook.imagepipeline.core.k> {
        public static final p a = new p();

        p() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.facebook.imagepipeline.core.k invoke() {
            return DefaultImagepipelineConfig.b.A();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<Boolean> {
        public static final g a = new g();

        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return DefaultImagepipelineConfig.b.B();
        }
    }

    /* compiled from: ImagePipelineConfigLazySet.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Lcom/facebook/cache/disk/DiskCacheConfig;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.facebook.imagepipeline.core.j$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<HashMap<String, com.facebook.cache.disk.b>> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, com.facebook.cache.disk.b> invoke() {
            return DefaultImagepipelineConfig.b.C();
        }
    }

    public final void a(Bitmap.Config config) {
        LazySet lazySet = this.b;
        kotlin.c.h hVar = a[0];
        lazySet.a(config);
    }

    public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> a() {
        LazySet lazySet = this.c;
        kotlin.c.h hVar = a[1];
        return (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> kVar) {
        com.facebook.common.internal.k kVar2 = (com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.c;
        kotlin.c.h hVar = a[1];
        lazySet.a(kVar2);
    }

    public final h.a b() {
        LazySet lazySet = this.d;
        kotlin.c.h hVar = a[2];
        return (h.a) ZeusTransformUtils.preCheckCast(lazySet.a(), h.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(h.a aVar) {
        h.a aVar2 = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.d;
        kotlin.c.h hVar = a[2];
        lazySet.a(aVar2);
    }

    public final com.facebook.imagepipeline.c.f c() {
        LazySet lazySet = this.e;
        kotlin.c.h hVar = a[3];
        return (com.facebook.imagepipeline.c.f) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.c.f fVar) {
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.e;
        kotlin.c.h hVar = a[3];
        lazySet.a(fVar2);
    }

    public final Context d() {
        LazySet lazySet = this.f;
        kotlin.c.h hVar = a[4];
        return (Context) ZeusTransformUtils.preCheckCast(lazySet.a(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.f;
        kotlin.c.h hVar = a[4];
        lazySet.a(context2);
    }

    public final Boolean e() {
        LazySet lazySet = this.g;
        kotlin.c.h hVar = a[5];
        return (Boolean) ZeusTransformUtils.preCheckCast(lazySet.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(Boolean bool) {
        LazySet lazySet = this.g;
        kotlin.c.h hVar = a[5];
        lazySet.a(bool);
    }

    public final com.facebook.imagepipeline.core.f f() {
        LazySet lazySet = this.h;
        kotlin.c.h hVar = a[6];
        return (com.facebook.imagepipeline.core.f) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.core.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.core.f fVar) {
        com.facebook.imagepipeline.core.f fVar2 = (com.facebook.imagepipeline.core.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.core.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.h;
        kotlin.c.h hVar = a[6];
        lazySet.a(fVar2);
    }

    public final com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> g() {
        LazySet lazySet = this.i;
        kotlin.c.h hVar = a[7];
        return (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b(com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> kVar) {
        com.facebook.common.internal.k kVar2 = (com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.i;
        kotlin.c.h hVar = a[7];
        lazySet.a(kVar2);
    }

    public final com.facebook.imagepipeline.core.e h() {
        LazySet lazySet = this.j;
        kotlin.c.h hVar = a[8];
        return (com.facebook.imagepipeline.core.e) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.core.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.core.e eVar) {
        com.facebook.imagepipeline.core.e eVar2 = (com.facebook.imagepipeline.core.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.imagepipeline.core.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.j;
        kotlin.c.h hVar = a[8];
        lazySet.a(eVar2);
    }

    public final com.facebook.imagepipeline.c.n i() {
        LazySet lazySet = this.k;
        kotlin.c.h hVar = a[9];
        return (com.facebook.imagepipeline.c.n) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.c.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.c.n nVar) {
        com.facebook.imagepipeline.c.n nVar2 = (com.facebook.imagepipeline.c.n) ZeusTransformUtils.wrapperContextForParams(nVar, com.facebook.imagepipeline.c.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.k;
        kotlin.c.h hVar = a[9];
        lazySet.a(nVar2);
    }

    public final com.facebook.imagepipeline.e.c j() {
        LazySet lazySet = this.l;
        kotlin.c.h hVar = a[10];
        return (com.facebook.imagepipeline.e.c) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.e.c cVar) {
        com.facebook.imagepipeline.e.c cVar2 = (com.facebook.imagepipeline.e.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.l;
        kotlin.c.h hVar = a[10];
        lazySet.a(cVar2);
    }

    public final com.facebook.imagepipeline.transcoder.c k() {
        LazySet lazySet = this.m;
        kotlin.c.h hVar = a[11];
        return (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.transcoder.c cVar) {
        com.facebook.imagepipeline.transcoder.c cVar2 = (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.m;
        kotlin.c.h hVar = a[11];
        lazySet.a(cVar2);
    }

    public final Integer l() {
        LazySet lazySet = this.n;
        kotlin.c.h hVar = a[12];
        return (Integer) ZeusTransformUtils.preCheckCast(lazySet.a(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(Integer num) {
        LazySet lazySet = this.n;
        kotlin.c.h hVar = a[12];
        lazySet.a(num);
    }

    public final com.facebook.common.internal.k<Boolean> m() {
        LazySet lazySet = this.o;
        kotlin.c.h hVar = a[13];
        return (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void c(com.facebook.common.internal.k<Boolean> kVar) {
        com.facebook.common.internal.k kVar2 = (com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.o;
        kotlin.c.h hVar = a[13];
        lazySet.a(kVar2);
    }

    public final com.facebook.cache.disk.b n() {
        LazySet lazySet = this.p;
        kotlin.c.h hVar = a[14];
        return (com.facebook.cache.disk.b) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.cache.disk.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.cache.disk.b bVar) {
        LazySet lazySet = this.p;
        kotlin.c.h hVar = a[14];
        lazySet.a(bVar);
    }

    public final com.facebook.common.f.d o() {
        LazySet lazySet = this.q;
        kotlin.c.h hVar = a[15];
        return (com.facebook.common.f.d) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.common.f.d dVar) {
        com.facebook.common.f.d dVar2 = (com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.q;
        kotlin.c.h hVar = a[15];
        lazySet.a(dVar2);
    }

    public final Integer p() {
        LazySet lazySet = this.r;
        kotlin.c.h hVar = a[16];
        return (Integer) ZeusTransformUtils.preCheckCast(lazySet.a(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b(Integer num) {
        LazySet lazySet = this.r;
        kotlin.c.h hVar = a[16];
        lazySet.a(num);
    }

    public final af<? extends com.facebook.imagepipeline.producers.s> q() {
        LazySet lazySet = this.s;
        kotlin.c.h hVar = a[17];
        return (af) ZeusTransformUtils.preCheckCast(lazySet.a(), af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(af<? extends com.facebook.imagepipeline.producers.s> afVar) {
        af afVar2 = (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.s;
        kotlin.c.h hVar = a[17];
        lazySet.a(afVar2);
    }

    public final Integer r() {
        LazySet lazySet = this.t;
        kotlin.c.h hVar = a[18];
        return (Integer) ZeusTransformUtils.preCheckCast(lazySet.a(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void c(Integer num) {
        LazySet lazySet = this.t;
        kotlin.c.h hVar = a[18];
        lazySet.a(num);
    }

    public final void a(com.facebook.imagepipeline.b_.f fVar) {
        LazySet lazySet = this.u;
        kotlin.c.h hVar = a[19];
        lazySet.a(fVar);
    }

    public final ae s() {
        LazySet lazySet = this.v;
        kotlin.c.h hVar = a[20];
        return (ae) ZeusTransformUtils.preCheckCast(lazySet.a(), ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(ae aeVar) {
        LazySet lazySet = this.v;
        kotlin.c.h hVar = a[20];
        lazySet.a(aeVar);
    }

    public final com.facebook.imagepipeline.e.e t() {
        LazySet lazySet = this.w;
        kotlin.c.h hVar = a[21];
        return (com.facebook.imagepipeline.e.e) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.e.e eVar) {
        com.facebook.imagepipeline.e.e eVar2 = (com.facebook.imagepipeline.e.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.imagepipeline.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.w;
        kotlin.c.h hVar = a[21];
        lazySet.a(eVar2);
    }

    public final Set<com.facebook.imagepipeline.h.c> u() {
        LazySet lazySet = this.x;
        kotlin.c.h hVar = a[22];
        return (Set) ZeusTransformUtils.preCheckCast(lazySet.a(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(Set<? extends com.facebook.imagepipeline.h.c> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LazySet lazySet = this.x;
        kotlin.c.h hVar = a[22];
        lazySet.a(set2);
    }

    public final Boolean v() {
        LazySet lazySet = this.y;
        kotlin.c.h hVar = a[23];
        return (Boolean) ZeusTransformUtils.preCheckCast(lazySet.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b(Boolean bool) {
        LazySet lazySet = this.y;
        kotlin.c.h hVar = a[23];
        lazySet.a(bool);
    }

    public final com.facebook.cache.disk.b w() {
        LazySet lazySet = this.z;
        kotlin.c.h hVar = a[24];
        return (com.facebook.cache.disk.b) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.cache.disk.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b(com.facebook.cache.disk.b bVar) {
        LazySet lazySet = this.z;
        kotlin.c.h hVar = a[24];
        lazySet.a(bVar);
    }

    public final com.facebook.imagepipeline.e.d x() {
        LazySet lazySet = this.A;
        kotlin.c.h hVar = a[25];
        return (com.facebook.imagepipeline.e.d) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.e.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.e.d dVar) {
        LazySet lazySet = this.A;
        kotlin.c.h hVar = a[25];
        lazySet.a(dVar);
    }

    public final com.facebook.imagepipeline.core.k y() {
        LazySet lazySet = this.B;
        kotlin.c.h hVar = a[26];
        return (com.facebook.imagepipeline.core.k) ZeusTransformUtils.preCheckCast(lazySet.a(), com.facebook.imagepipeline.core.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(com.facebook.imagepipeline.core.k kVar) {
        LazySet lazySet = this.B;
        kotlin.c.h hVar = a[26];
        lazySet.a(kVar);
    }

    public final Boolean z() {
        LazySet lazySet = this.C;
        kotlin.c.h hVar = a[27];
        return (Boolean) ZeusTransformUtils.preCheckCast(lazySet.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void c(Boolean bool) {
        LazySet lazySet = this.C;
        kotlin.c.h hVar = a[27];
        lazySet.a(bool);
    }

    public final HashMap<String, com.facebook.cache.disk.b> A() {
        LazySet lazySet = this.D;
        kotlin.c.h hVar = a[28];
        return (HashMap) ZeusTransformUtils.preCheckCast(lazySet.a(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(HashMap<String, com.facebook.cache.disk.b> hashMap) {
        LazySet lazySet = this.D;
        kotlin.c.h hVar = a[28];
        lazySet.a(hashMap);
    }
}
