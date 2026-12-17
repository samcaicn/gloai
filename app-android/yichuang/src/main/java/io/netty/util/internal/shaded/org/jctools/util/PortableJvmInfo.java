package io.netty.util.internal.shaded.org.jctools.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface PortableJvmInfo {
    public static final int CACHE_LINE_SIZE = Integer.getInteger("jctools.cacheLineSize", 64).intValue();
    public static final int CPUs = (Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().availableProcessors())())())())())())())());
    public static final int RECOMENDED_OFFER_BATCH = (Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().availableProcessors())())())())())())())()) * 4;
    public static final int RECOMENDED_POLL_BATCH = (Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().(Runtime.getRuntime().availableProcessors())())())())())())())()) * 4;

}
