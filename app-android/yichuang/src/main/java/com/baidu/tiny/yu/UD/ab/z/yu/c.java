package com.baidu.tiny.yu.UD.ab.z.yu;

import java.io.IOException;
import java.io.Writer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
abstract class c extends b {
    @Override // com.baidu.tiny.yu.UD.ab.z.yu.b
    public final int a(CharSequence charSequence, int i, Writer writer) throws IOException {
        return a(Character.codePointAt(charSequence, i), writer) ? 1 : 0;
    }

    public abstract boolean a(int i, Writer writer) throws IOException;
}
