package glide.g_.a.j.l;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import glide.g_.a.j.l.n;
import java.io.InputStream;

/* compiled from: AssetUriLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a<Data> implements n<Uri, Data> {

    /* renamed from: c, reason: collision with root package name */
    public static final int f1192c = 22;
    public final AssetManager a;
    public final InterfaceC0053a<Data> b;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: glide.g_.a.j.l.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface InterfaceC0053a<Data> {
        glide.g_.a.j.j.d<Data> a(AssetManager assetManager, String str);
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b implements o<Uri, ParcelFileDescriptor>, InterfaceC0053a<ParcelFileDescriptor> {
        public final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // glide.g_.a.j.l.a.InterfaceC0053a
        public glide.g_.a.j.j.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new glide.g_.a.j.j.h(assetManager, str);
        }

        @Override // glide.g_.a.j.l.o
        @NonNull
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.a, this);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class c implements o<Uri, InputStream>, InterfaceC0053a<InputStream> {
        public final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // glide.g_.a.j.l.a.InterfaceC0053a
        public glide.g_.a.j.j.d<InputStream> a(AssetManager assetManager, String str) {
            return new glide.g_.a.j.j.n(assetManager, str);
        }

        @Override // glide.g_.a.j.l.o
        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new a(this.a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0053a<Data> interfaceC0053a) {
        this.a = assetManager;
        this.b = interfaceC0053a;
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> b(@NonNull Uri uri, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        return new n.a<>(new glide.g_.a.o.d(uri), this.b.a(this.a, uri.toString().substring(f1192c)));
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
