package com.bytedance.android.annie.resource;

import android.app.Application;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.external.AnnieExternalService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: ResourceHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\b\u0010\u000e\u001a\u00020\u0004H\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/resource/ResourceHelper;", "", "()V", "DEFAULT_DEVICE_ID", "", "DEFAULT_REGION", "DEFAULT_RES_ROOT_DIR", "GECKO_BOE_KEY", "GECKO_DEFAULT_HOST", "GECKO_ONLINE_KEY", "GECKO_TEST_KEY", "getAccessKey", "mGeckoConfig", "Lcom/bytedance/android/annie/resource/AnnieGeckoConfig;", "getDeviceId", "getRootDirPath", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ResourceHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final ResourceHelper f1521a = new ResourceHelper();

    private ResourceHelper() {
    }

    @JvmStatic
    public static final String a() {
        File filesDir;
        String b2 = AnnieExternalService.f1722a.b();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || n.a(charSequence))) {
            return b2;
        }
        StringBuilder sb = new StringBuilder();
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        sb.append((application == null || (filesDir = application.getFilesDir()) == null) ? null : filesDir.getAbsolutePath());
        sb.append(File.separator);
        sb.append("offlineX");
        return sb.toString();
    }

    public static /* synthetic */ String a(AnnieGeckoConfig annieGeckoConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            annieGeckoConfig = (AnnieGeckoConfig) ZeusTransformUtils.preCheckCast((Object) null, AnnieGeckoConfig.class, "com.byted.broadcast.lite");
        }
        return a(annieGeckoConfig);
    }

    @JvmStatic
    public static final String a(AnnieGeckoConfig annieGeckoConfig) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(annieGeckoConfig != null ? annieGeckoConfig.getD() : null, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || n.a(charSequence)) {
            return (AnnieEnv.f1249c.b() && AnnieEnv.f1249c.a().getF978c()) ? "68f927652a5370ec9f4ae1dbaf56fd85" : (AnnieEnv.f1249c.b() && AnnieEnv.f1249c.a().getF977b()) ? "36723dc3e85a23e701d1697d57de07ed" : "5fb33cde3ebff01c8433ddc22aac0816";
        }
        String d = annieGeckoConfig != null ? annieGeckoConfig.getD() : null;
        if (d == null) {
            l.a();
        }
        return d;
    }

    @JvmStatic
    public static final String b() {
        if (!AnnieEnv.f1249c.j()) {
            return "test";
        }
        String i = AnnieEnv.f1249c.a().getI();
        return !n.a((CharSequence) ZeusTransformUtils.preCheckCast(i, CharSequence.class, "com.byted.broadcast.lite")) ? i : "test";
    }
}
