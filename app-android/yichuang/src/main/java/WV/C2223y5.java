package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.y5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2223y5 {
    public final C1051fo a;
    public final C0984em b;

    public C2223y5(C1051fo c1051fo, C0984em c0984em) {
        if (c1051fo != null) {
            this.a = c1051fo;
            if (c0984em != null) {
                this.b = c0984em;
                return;
            }
            throw new NullPointerException("Null extensionRegistryLite");
        }
        throw new NullPointerException("Null defaultValue");
    }

    public final AbstractC1823rr a(InputStream inputStream) {
        InterfaceC1851sH interfaceC1851sH = (InterfaceC1851sH) this.a.h(EnumC1760qr.g, null, null);
        C0984em c0984em = this.b;
        C1440lr c1440lr = (C1440lr) interfaceC1851sH;
        c1440lr.getClass();
        AbstractC0471Se g = AbstractC0471Se.g(inputStream);
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) c1440lr.a.h(EnumC1760qr.d, null, null);
        try {
            InterfaceC1154hN b = C2109wJ.c.b(abstractC1823rr);
            C0497Te c0497Te = g.c;
            if (c0497Te == null) {
                c0497Te = new C0497Te(g);
            }
            b.g(abstractC1823rr, c0497Te, c0984em);
            b.i(abstractC1823rr);
            g.a(0);
            if (AbstractC1823rr.j(abstractC1823rr, true)) {
                return abstractC1823rr;
            }
            throw new UninitializedMessageException().a();
        } catch (InvalidProtocolBufferException e) {
            if (e.a) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (UninitializedMessageException e2) {
            throw e2.a();
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new IOException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C2223y5) {
                C2223y5 c2223y5 = (C2223y5) obj;
                if (this.a.equals(c2223y5.a) && this.b.equals(c2223y5.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        C1051fo c1051fo = this.a;
        if (c1051fo.k()) {
            i = c1051fo.f();
        } else {
            if (c1051fo.a == 0) {
                c1051fo.a = c1051fo.f();
            }
            i = c1051fo.a;
        }
        return this.b.hashCode() ^ ((i ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ProtoSerializer{defaultValue=" + String.valueOf(this.a) + ", extensionRegistryLite=" + String.valueOf(this.b) + "}";
    }
}
