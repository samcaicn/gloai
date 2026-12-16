package com.baidu.tiny.yu.UD.ab.z.yu;

import java.io.IOException;
import java.io.Writer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class a extends b {
    private final b[] a;

    public a(b... bVarArr) {
        this.a = bVarArr;
    }

    @Override // com.baidu.tiny.yu.UD.ab.z.yu.b
    public int a(CharSequence charSequence, int i, Writer writer) throws IOException {
        for (b bVar : this.a) {
            int a = bVar.a(charSequence, i, writer);
            if (a != 0) {
                return a;
            }
        }
        return 0;
    }
}
