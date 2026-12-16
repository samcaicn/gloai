package libcore.net.http;

import android.annotation.SystemApi;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public interface Dns extends com.android.okhttp.internalandroidapi.Dns {
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    List<InetAddress> lookup(String str) throws UnknownHostException;
}
