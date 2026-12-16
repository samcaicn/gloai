package io.netty.channel.pool;

import io.netty.channel.Channel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ChannelPoolHandler {
    void channelAcquired(Channel channel);

    void channelCreated(Channel channel);

    void channelReleased(Channel channel);
}
