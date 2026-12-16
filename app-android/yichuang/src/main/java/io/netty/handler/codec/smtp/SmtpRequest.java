package io.netty.handler.codec.smtp;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface SmtpRequest {
    SmtpCommand command();

    List<CharSequence> parameters();
}
