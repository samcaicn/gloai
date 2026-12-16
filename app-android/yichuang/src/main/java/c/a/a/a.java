package c.a.a;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.impl.UseCaseConfigFactory;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class a implements UseCaseConfigFactory.Provider {
    public static final /* synthetic */ a a = new a();

    public final UseCaseConfigFactory newInstance(Context context) {
        return Camera2Config.b(context);
    }
}
