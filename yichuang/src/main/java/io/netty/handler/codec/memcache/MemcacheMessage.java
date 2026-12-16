package io.netty.handler.codec.memcache;

import io.netty.util.ReferenceCounted;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface MemcacheMessage extends MemcacheObject, ReferenceCounted {
    MemcacheMessage retain();

    MemcacheMessage retain(int i2);

    MemcacheMessage touch();

    MemcacheMessage touch(Object obj);
}
