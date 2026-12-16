package com.bytedance.android.livesdk.utils;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: DebounceOnClickListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u001a\u001a\u0010\b\u001a\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u001a$\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¨\u0006\u000b"}, d2 = {"debounceOnClick", "Lcom/bytedance/android/livesdk/utils/DebounceOnClickListener;", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "", "onClick", "Lkotlin/Function1;", "Landroid/view/View;", "", "debounceOnClickAndFinish", "debounceOnDoubleClick", "Lcom/bytedance/android/livesdk/utils/DebounceOnDoubleClickListener;", "liveutility_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class o {
    public static /* synthetic */ DebounceOnClickListener a(long j, Function1 function1, int i, Object obj) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 1) != 0) {
            j = 500;
        }
        return a(j, function12);
    }

    public static final DebounceOnClickListener a(long j, Function1<? super View, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(function12, "onClick");
        return new DebounceOnClickListener(function12, j);
    }
}
