package c.a.b.a2;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.OptionsBundle;
import java.util.Comparator;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class k implements Comparator {
    public static final /* synthetic */ k a = new k();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return OptionsBundle.a((Config.Option) obj, (Config.Option) obj2);
    }
}
