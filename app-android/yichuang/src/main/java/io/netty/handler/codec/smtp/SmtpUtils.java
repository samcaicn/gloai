package io.netty.handler.codec.smtp;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class SmtpUtils {
    private SmtpUtils() {
    }

    public static List<CharSequence> toUnmodifiableList(CharSequence... charSequenceArr) {
        if (charSequenceArr != null && charSequenceArr.length != 0) {
            return Collections.unmodifiableList(Arrays.asList(charSequenceArr));
        }
        return Collections.emptyList();
    }
}
