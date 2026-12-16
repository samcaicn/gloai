package com.bytedance.android.annie.depend;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IHostNetworkDepend.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H'J\u0016\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/depend/IHostNetworkDepend;", "", "createRetrofit", "Lcom/bytedance/android/annie/depend/IRetrofit;", "baseUrl", "", "isUseOkHttp", "", "getAPIParams", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IHostNetworkDepend {
    IRetrofit createRetrofit(String baseUrl, boolean isUseOkHttp);

    Map<String, Object> getAPIParams();

    /* compiled from: IHostNetworkDepend.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static Map<String, Object> a(IHostNetworkDepend iHostNetworkDepend) {
            return null;
        }

        public static /* synthetic */ IRetrofit a(IHostNetworkDepend iHostNetworkDepend, String str, boolean z, int i, Object obj) {
            IHostNetworkDepend iHostNetworkDepend2 = (IHostNetworkDepend) ZeusTransformUtils.wrapperContextForParams(iHostNetworkDepend, IHostNetworkDepend.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRetrofit");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return iHostNetworkDepend2.createRetrofit(str, z);
        }
    }
}
