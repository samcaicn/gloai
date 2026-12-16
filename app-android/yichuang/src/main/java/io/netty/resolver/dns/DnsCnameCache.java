package io.netty.resolver.dns;

import io.netty.channel.EventLoop;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface DnsCnameCache {
    void cache(String str, String str2, long j2, EventLoop eventLoop);

    void clear();

    boolean clear(String str);

    String get(String str);
}
