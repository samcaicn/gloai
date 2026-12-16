package WV;

import java.util.Map;
import org.chromium.support_lib_boundary.NoVarySearchDataBoundaryInterface;
import org.chromium.support_lib_boundary.SpeculativeLoadingParametersBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1543nS {
    public static JI a(SpeculativeLoadingParametersBoundaryInterface speculativeLoadingParametersBoundaryInterface) {
        OF of;
        NoVarySearchDataBoundaryInterface noVarySearchDataBoundaryInterface = (NoVarySearchDataBoundaryInterface) AbstractC0183Hb.a(NoVarySearchDataBoundaryInterface.class, speculativeLoadingParametersBoundaryInterface.getNoVarySearchData());
        Map additionalHeaders = speculativeLoadingParametersBoundaryInterface.getAdditionalHeaders();
        if (noVarySearchDataBoundaryInterface == null) {
            of = null;
        } else {
            of = new OF(noVarySearchDataBoundaryInterface.getVaryOnKeyOrder(), noVarySearchDataBoundaryInterface.getIgnoreDifferencesInParameters(), noVarySearchDataBoundaryInterface.getIgnoredQueryParameters(), noVarySearchDataBoundaryInterface.getConsideredQueryParameters());
        }
        return new JI(additionalHeaders, of, speculativeLoadingParametersBoundaryInterface.isJavaScriptEnabled());
    }
}
