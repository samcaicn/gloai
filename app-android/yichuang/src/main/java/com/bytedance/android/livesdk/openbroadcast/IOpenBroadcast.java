package com.bytedance.android.livesdk.openbroadcast;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.api.IBroadcastCallbackWrapper;
import com.bytedance.android.live.base.api.IBroadcastLocationViewWrapper;
import com.bytedance.android.live.base.api.IBroadcastPageCallbackWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastDialog;
import com.bytedance.android.live.base.api.IOuterBroadcastDialogCallback;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IOpenBroadcast.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H&¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\u001a\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\b\u0010\u001d\u001a\u00020\u000fH&J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010\"\u001a\u00020\u000fH&J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0015H&J\u0018\u0010%\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020&H&¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/openbroadcast/IOpenBroadcast;", "", "callExpandMethod", "methodName", "", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", "createBroadcastView", "Lcom/bytedance/android/live/base/api/ILiveOuterBroadcastViewWrapper;", "context", "Landroid/content/Context;", "cb", "Lcom/bytedance/android/live/base/api/IBroadcastCallbackWrapper;", "exitView", "", "getBroadcastDialog", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialog;", "activity", "Landroid/app/Activity;", "isGame", "", "callback", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialogCallback;", "getBroadcastLocationView", "Lcom/bytedance/android/live/base/api/IBroadcastLocationViewWrapper;", "initBroadcastLocationView", "bundle", "Landroid/os/Bundle;", "onAnotherDeviceStartBroadcast", "onCreateConfig", MetadataParser.ParserState.START_CONFIG, "Lorg/json/JSONObject;", "onCreateViewConfig", "showBroadcastView", "showBroadcastViewBg", "show", "startBroadcast", "Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.z.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IOpenBroadcast {
    ILiveOuterBroadcastViewWrapper a(Context context, IBroadcastCallbackWrapper iBroadcastCallbackWrapper);

    IOuterBroadcastDialog a(Activity activity, boolean z, IOuterBroadcastDialogCallback iOuterBroadcastDialogCallback);

    Object a(String str, Object... objArr);

    void a();

    void a(Activity activity, Bundle bundle);

    void a(Context context, IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper);

    void a(JSONObject jSONObject);

    void a(boolean z);

    void b();

    void b(JSONObject jSONObject);

    void c();

    IBroadcastLocationViewWrapper d();
}
