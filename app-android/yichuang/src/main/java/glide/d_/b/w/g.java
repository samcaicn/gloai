package glide.d_.b.w;

import androidx.annotation.Nullable;
import com.apm.insight.entity.Header;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {
    public static final g b = new a();
    public g a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends g {

        /* renamed from: c, reason: collision with root package name */
        public Header f999c = null;

        @Override // glide.d_.b.w.g
        @Nullable
        public Object b(String str) {
            if (this.f999c == null) {
                this.f999c = Header.g(glide.d_.b.n.x());
            }
            return this.f999c.s().opt(str);
        }
    }

    public g() {
        this(b);
    }

    public g(g gVar) {
        this.a = null;
        this.a = gVar;
    }

    @Nullable
    public Object a(String str) {
        g gVar = this.a;
        if (gVar != null) {
            return gVar.a(str);
        }
        return null;
    }

    @Nullable
    public Object b(String str) {
        g gVar = this.a;
        if (gVar != null) {
            return gVar.b(str);
        }
        return null;
    }
}
