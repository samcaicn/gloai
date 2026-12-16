package io.netty.handler.codec.redis;

import io.netty.util.internal.StringUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class RedisConstants {
    public static final int EOL_LENGTH = 2;
    public static final int LONG_MAX_LENGTH = 20;
    public static final int NULL_LENGTH = 2;
    public static final int NULL_VALUE = -1;
    public static final int POSITIVE_LONG_MAX_LENGTH = 19;
    public static final int REDIS_INLINE_MESSAGE_MAX_LENGTH = 65536;
    public static final int REDIS_MESSAGE_MAX_LENGTH = 536870912;
    public static final int TYPE_LENGTH = 1;
    public static final short NULL_SHORT = RedisCodecUtil.makeShort('-', '1');
    public static final short EOL_SHORT = RedisCodecUtil.makeShort(StringUtil.CARRIAGE_RETURN, '\n');

    private RedisConstants() {
    }
}
