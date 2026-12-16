package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface DnsRecordDecoder {
    public static final DnsRecordDecoder DEFAULT = new DefaultDnsRecordDecoder();

    DnsQuestion decodeQuestion(ByteBuf byteBuf);

    <T extends DnsRecord> T decodeRecord(ByteBuf byteBuf);
}
