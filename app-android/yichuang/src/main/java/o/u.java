package o;

import java.net.InetAddress;
import java.util.List;

/* compiled from: Dns.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface u {
    public static final u a = new u() { // from class: o.c
        @Override // o.u
        public final List lookup(String str) {
            return t.a(str);
        }
    };

    List<InetAddress> lookup(String str);
}
