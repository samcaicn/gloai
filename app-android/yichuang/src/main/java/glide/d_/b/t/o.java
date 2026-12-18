package glide.d_.b.t;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o {
    public final int a;
    public byte[] b;

    public o(int i) {
        this.a = i;
    }

    public o(int i, Throwable th) {
        this.a = i;
        if (th != null) {
            th.getMessage();
        }
    }

    public o(int i, JSONObject jSONObject) {
        this.a = i;
    }

    public o(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public boolean a() {
        return this.a != 207;
    }

    @Nullable
    public byte[] b() {
        return this.b;
    }
}
