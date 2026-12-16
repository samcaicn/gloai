package com.baidu.tiny.yu.UD.ab.z.yu;

import java.io.IOException;
import java.io.Writer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class f extends c {
    private final int a;
    private final int b;
    private final boolean c;

    private f(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public static f a(int i, int i2) {
        return new f(i, i2, true);
    }

    @Override // com.baidu.tiny.yu.UD.ab.z.yu.c
    public boolean a(int i, Writer writer) throws IOException {
        if (this.c) {
            if (i < this.a || i > this.b) {
                return false;
            }
        } else if (i >= this.a && i <= this.b) {
            return false;
        }
        writer.write("&#");
        writer.write(Integer.toString(i, 10));
        writer.write(59);
        return true;
    }
}
