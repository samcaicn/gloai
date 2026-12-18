package glide.g_.a.j.j;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.InputStream;

/* compiled from: StreamAssetPathFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n extends b<InputStream> {
    public n(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // glide.g_.a.j.j.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // glide.g_.a.j.j.b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(InputStream inputStream) {
        inputStream.close();
    }

    @Override // glide.g_.a.j.j.b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public InputStream e(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
