package io.netty.channel.nio;

import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface NioTask<C extends SelectableChannel> {
    void channelReady(C c2, SelectionKey selectionKey);

    void channelUnregistered(C c2, Throwable th);
}
