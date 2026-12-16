package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.entity.Header;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static final f f841b = new f() { // from class: com.apm.insight.runtime.f.1

        /* renamed from: a, reason: collision with root package name */
        Header f843a = null;

        @Override // com.apm.insight.runtime.f
        public Object b(String str) {
            if (this.f843a == null) {
                this.f843a = Header.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            return this.f843a.g().opt(str);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private f f842a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f() {
        this(f841b);
    }

    f(f fVar) {
        this.f842a = null;
        this.f842a = fVar;
    }

    public Object a(String str) {
        f fVar = this.f842a;
        if (fVar != null) {
            return fVar.a(str);
        }
        return null;
    }

    public Object b(String str) {
        f fVar = this.f842a;
        if (fVar != null) {
            return fVar.b(str);
        }
        return null;
    }
}
