package com.bytedance.android.dy.saas.utuid.network;

import java.util.Map;
import kotlin.Metadata;

/* compiled from: IUtUidNetwork.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010%\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J0\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/dy/saas/utuid/network/IUtUidNetwork;", "", "getSdkVersion", "", "post", "url", "data", "", "requestHeaders", "", "ds_uid_fetcher_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.utuid.network.IUtUidNetwork, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IUtUidNetwork {
    String getSdkVersion();

    String post(String url, byte[] data, Map<String, String> requestHeaders);
}
