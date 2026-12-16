package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IncomeMoreRedDotCommand;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: ToolbarGameRedDotManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0005H\u0007R2\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarGameRedDotManager;", "", "()V", "localSettings", "", "", "kotlin.jvm.PlatformType", "", "hasConsumedRedDot", "", "name", "", "hideRedDot", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ah, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarGameRedDotManager {
    public static final ToolbarGameRedDotManager a = new ToolbarGameRedDotManager();
    private static final Set<String> b;

    static {
        com.bytedance.android.livesdk.ao.c<Set<String>> cVar = com.bytedance.android.livesdk.ao.b.cF;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…BAR_RED_DOT_LOCAL_SETTING");
        b = (Set) ZeusTransformUtils.preCheckCast(cVar.getValue(), Set.class, "com.byted.broadcast.lite");
    }

    private ToolbarGameRedDotManager() {
    }

    @JvmStatic
    public static final boolean a(String str) {
        kotlin.jvm.internal.l.d(str, "name");
        return b.contains(str);
    }

    @JvmStatic
    public static final boolean a(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "name");
        return list2.isEmpty() || b.containsAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void b(String str) {
        kotlin.jvm.internal.l.d(str, "name");
        Set<String> set = b;
        set.add(str);
        com.bytedance.android.livesdk.ao.c<Set<String>> cVar = com.bytedance.android.livesdk.ao.b.cF;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…BAR_RED_DOT_LOCAL_SETTING");
        cVar.setValue(set);
        al.a().a(ToolbarButton.INCOME_MORE, (a) ZeusTransformUtils.preCheckCast(new IncomeMoreRedDotCommand(), a.class, "com.byted.broadcast.lite"));
    }
}
