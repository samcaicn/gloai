package com.bytedance.android.openbroadcast.net;

import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SecTools.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/openbroadcast/net/SecTools;", "", "()V", "handle", "", "isPost", "", "urlStr", "", Api.KEY_HEADER, "", "body", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.net.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SecTools {
    public static final SecTools a = new SecTools();

    private SecTools() {
    }

    public final void a(boolean z, String str, Map<String, String> map, byte[] bArr) {
        l.e(map, Api.KEY_HEADER);
        MSManager mSManager = MSManagerUtils.get("219989");
        if (!z) {
            bArr = null;
        }
        Map<String, String> featureHash = mSManager != null ? mSManager.getFeatureHash(str, bArr) : null;
        if (featureHash == null) {
            return;
        }
        map.putAll(featureHash);
    }
}
