package android.app;

import com.oplus.compactwindow.OplusCompactWindowManager;
import com.oplus.content.OplusFeatureConfigManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class EmbeddedActivityExtImpl implements IEmbeddedActivityExt {
    private static volatile EmbeddedActivityExtImpl sInstance = null;
    private static final boolean FEATURE_GOOGLE_EXTENSION_LAYOUT = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.display.google_extension_layout");
    private static final boolean FEATURE_GOOGLE_EXTENSION_EMBEDDING = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.display.google_extension_embedding");

    public static EmbeddedActivityExtImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (EmbeddedActivityExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new EmbeddedActivityExtImpl();
                }
            }
        }
        return sInstance;
    }

    private EmbeddedActivityExtImpl() {
    }

    public boolean blockEmbeddingIfNeeded() {
        return OplusCompactWindowManager.getInstance().blockEmbeddingIfNeeded();
    }

    public boolean hasFeatureEmbedding() {
        return FEATURE_GOOGLE_EXTENSION_EMBEDDING;
    }

    public boolean hasFeatureLayout() {
        return FEATURE_GOOGLE_EXTENSION_LAYOUT;
    }
}
