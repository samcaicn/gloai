package com.mob.tools.network;

import com.mob.tools.utils.Data;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ByteArrayPart extends HTTPPart {
    private ByteArrayOutputStream a;

    @Override // com.mob.tools.network.HTTPPart
    public InputStream a() {
        ByteArrayOutputStream byteArrayOutputStream = this.a;
        if (byteArrayOutputStream == null) {
            return new ByteArrayInputStream(new byte[0]);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray != null && this.a.size() > 0) {
            return new ByteArrayInputStream(byteArray, 0, this.a.size());
        }
        return new ByteArrayInputStream(new byte[0]);
    }

    public ByteArrayPart append(byte[] bArr) {
        if (this.a == null) {
            this.a = new ByteArrayOutputStream(bArr.length);
        }
        this.a.write(bArr);
        this.a.flush();
        return this;
    }

    @Override // com.mob.tools.network.HTTPPart
    public long b() {
        if (this.a == null) {
            return 0L;
        }
        return r0.size();
    }

    public String toString() {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = this.a;
        if (byteArrayOutputStream == null || (byteArray = byteArrayOutputStream.toByteArray()) == null) {
            return null;
        }
        return Data.byteToHex(byteArray, 0, this.a.size());
    }
}
