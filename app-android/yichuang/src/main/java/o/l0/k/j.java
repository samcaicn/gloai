package o.l0.k;

import java.util.List;
import okhttp3.internal.http2.ErrorCode;

/* compiled from: PushObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface j {
    public static final j a = new a();

    /* compiled from: PushObserver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements j {
        @Override // o.l0.k.j
        public boolean a(int i2, List<o.l0.k.a> list) {
            return true;
        }

        @Override // o.l0.k.j
        public boolean b(int i2, List<o.l0.k.a> list, boolean z) {
            return true;
        }

        @Override // o.l0.k.j
        public void c(int i2, ErrorCode errorCode) {
        }

        @Override // o.l0.k.j
        public boolean d(int i2, p.e eVar, int i3, boolean z) {
            eVar.skip(i3);
            return true;
        }
    }

    boolean a(int i2, List<o.l0.k.a> list);

    boolean b(int i2, List<o.l0.k.a> list, boolean z);

    void c(int i2, ErrorCode errorCode);

    boolean d(int i2, p.e eVar, int i3, boolean z);
}
