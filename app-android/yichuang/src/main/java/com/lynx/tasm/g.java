package com.lynx.tasm;

import com.lynx.react.bridge.JavaOnlyMap;

/* compiled from: ListNodeInfoFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private TemplateAssembler a;

    public g(TemplateAssembler templateAssembler) {
        this.a = templateAssembler;
    }

    public JavaOnlyMap a(int i) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            return templateAssembler.a(i);
        }
        return null;
    }

    public void a(int i, int i2, long j) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            templateAssembler.a(i, i2, j);
        }
    }

    public void a(int i, int i2, int i3, long j) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            templateAssembler.a(i, i2, i3, j);
        }
    }

    public void a(int i, int i2) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            templateAssembler.a(i, i2);
        }
    }

    public int b(int i, int i2, long j) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            return templateAssembler.b(i, i2, j);
        }
        return -1;
    }

    public void b(int i, int i2) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            templateAssembler.b(i, i2);
        }
    }
}
