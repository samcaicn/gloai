package WV;

import com.google.android.gms.common.Feature;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0557Vm {
    public static final Feature a;
    public static final Feature[] b;

    static {
        Feature feature = new Feature(1L, "name_ulr_private");
        Feature feature2 = new Feature(1L, "name_sleep_segment_request");
        Feature feature3 = new Feature(1L, "get_last_activity_feature_id");
        Feature feature4 = new Feature(1L, "support_context_feature_id");
        Feature feature5 = new Feature(2L, "get_current_location");
        Feature feature6 = new Feature(1L, "get_last_location_with_request");
        Feature feature7 = new Feature(1L, "set_mock_mode_with_callback");
        Feature feature8 = new Feature(1L, "set_mock_location_with_callback");
        Feature feature9 = new Feature(1L, "inject_location_with_callback");
        Feature feature10 = new Feature(1L, "location_updates_with_callback");
        a = feature10;
        b = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10, new Feature(1L, "use_safe_parcelable_in_intents"), new Feature(1L, "flp_debug_updates"), new Feature(1L, "google_location_accuracy_enabled"), new Feature(1L, "geofences_with_callback"), new Feature(1L, "location_enabled")};
    }
}
