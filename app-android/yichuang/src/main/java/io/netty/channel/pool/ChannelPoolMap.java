package io.netty.channel.pool;

import io.netty.channel.pool.ChannelPool;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ChannelPoolMap<K, P extends ChannelPool> {
    boolean contains(K k2);

    P get(K k2);
}
