package f.a.e;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.List;

/* compiled from: PushObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface l {
    public static final l a = new l() { // from class: f.a.e.l.1
        @Override // f.a.e.l
        public void a(int i, b bVar) {
        }

        @Override // f.a.e.l
        public boolean a(int i, List<c> list) {
            return true;
        }

        @Override // f.a.e.l
        public boolean a(int i, List<c> list, boolean z) {
            return true;
        }

        @Override // f.a.e.l
        public boolean a(int i, g.e eVar, int i2, boolean z) throws IOException {
            ((g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite")).h(i2);
            return true;
        }
    };

    void a(int i, b bVar);

    boolean a(int i, g.e eVar, int i2, boolean z) throws IOException;

    boolean a(int i, List<c> list);

    boolean a(int i, List<c> list, boolean z);
}
