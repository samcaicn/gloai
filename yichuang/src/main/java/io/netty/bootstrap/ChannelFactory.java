package io.netty.bootstrap;

import io.netty.channel.Channel;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ChannelFactory<T extends Channel> {
    T newChannel();
}
