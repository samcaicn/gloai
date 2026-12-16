package com.baidu.tiny.yu.UD.ab.z.yu;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
abstract class b {
    public abstract int a(CharSequence charSequence, int i, Writer writer) throws IOException;

    public final String a(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(charSequence.length() * 2);
            a(charSequence, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final void a(CharSequence charSequence, Writer writer) throws IOException {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (charSequence == null) {
            return;
        }
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int a = a(charSequence, i, writer);
            if (a != 0) {
                int i2 = i;
                for (int i3 = 0; i3 < a; i3++) {
                    i2 += Character.charCount(Character.codePointAt(charSequence, i2));
                }
                i = i2;
            } else {
                char[] chars = Character.toChars(Character.codePointAt(charSequence, i));
                writer.write(chars);
                i += chars.length;
            }
        }
    }
}
