package ca.da.ca.ja;

import com.apm.applog.network.INetworkClient;
import com.apm.applog.network.NetworkResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DefaultClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements INetworkClient {
    @Override // com.apm.applog.network.INetworkClient
    public NetworkResponse get(String str, Map<String, String> map) throws Exception {
        return null;
    }

    @Override // com.apm.applog.network.INetworkClient
    public NetworkResponse post(String str, byte[] bArr, Map<String, String> map) throws Exception {
        return new NetworkResponse(200, ca.da.ca.ba.a.a(1, str, (HashMap) ZeusTransformUtils.preCheckCast((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), HashMap.class, "com.byted.broadcast.lite"), bArr).getBytes());
    }
}
