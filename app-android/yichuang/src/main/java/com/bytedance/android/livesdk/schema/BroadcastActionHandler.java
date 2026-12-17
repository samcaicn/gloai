package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.monitor.a;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: BroadcastActionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/schema/BroadcastActionHandler;", "Lcom/bytedance/android/livesdk/schema/interfaces/ISchemaHandler;", "Lcom/bytedance/android/livesdk/schema/interfaces/BaseSchemaModel;", "()V", "canHandle", "", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "handle", "context", "Landroid/content/Context;", "model", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.schema.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastActionHandler implements com.bytedance.android.livesdk.schema.interfaces.d<BaseSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        return uri != null && kotlin.jvm.internal.l.a(uri.getHost(), "videoRecord") && kotlin.jvm.internal.l.a(uri.getPath(), "/live");
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean handle(Context context, Uri uri, BaseSchemaModel model) {
        if (uri == null) {
            return false;
        }
        com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor.a(a.a.c, g.b.j, "开播未打入", uri.toString(), "BroadcastActionHandler", (JSONObject) null, 32, (Object) null);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_disable, "string", "ttlive_broadcast_disable"));
        return true;
    }
}
