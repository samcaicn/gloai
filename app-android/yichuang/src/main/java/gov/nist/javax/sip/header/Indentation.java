package gov.nist.javax.sip.header;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class Indentation {
    private int indentation;

    protected Indentation() {
        this.indentation = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Indentation(int i2) {
        this.indentation = i2;
    }

    protected void decrement() {
        this.indentation--;
    }

    protected int getCount() {
        return this.indentation;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getIndentation() {
        char[] cArr = new char[this.indentation];
        Arrays.fill(cArr, ' ');
        return new String(cArr);
    }

    protected void increment() {
        this.indentation++;
    }

    protected void setIndentation(int i2) {
        this.indentation = i2;
    }
}
