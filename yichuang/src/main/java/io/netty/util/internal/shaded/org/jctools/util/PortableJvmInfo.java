package io.netty.util.internal.shaded.org.jctools.util;

/** 原类来自 netty 内嵌的 jctools（接口静态块在 dex 中合法、javac 不接受），此处改写为字段内联初始化。 */
public interface PortableJvmInfo {
    int CACHE_LINE_SIZE = Integer.getInteger("jctools.cacheLineSize", 64);
    int CPUs = Runtime.getRuntime().availableProcessors();
    int RECOMENDED_OFFER_BATCH = CPUs * 4;
    int RECOMENDED_POLL_BATCH = CPUs * 4;
}
