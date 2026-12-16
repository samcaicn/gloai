package com.mob.tools.network;

import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.ReflectHelper;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class HTTPPart implements PublicMemberKeeper {
    private long a;
    private OnReadListener b;

    public abstract InputStream a();

    public abstract long b();

    public Object getInputStreamEntity() {
        InputStream inputStream = toInputStream();
        long b = b() - this.a;
        ReflectHelper.importClass("org.apache.http.entity.InputStreamEntity");
        return ReflectHelper.newInstance("InputStreamEntity", inputStream, Long.valueOf(b));
    }

    public void setOffset(long j) {
        this.a = j;
    }

    public void setOnReadListener(OnReadListener onReadListener) {
        this.b = onReadListener;
    }

    public InputStream toInputStream() {
        return new ByteCounterInputStream(a());
    }
}
