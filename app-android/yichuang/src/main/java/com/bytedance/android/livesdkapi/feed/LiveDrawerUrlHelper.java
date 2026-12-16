package com.bytedance.android.livesdkapi.feed;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveDrawerUrlHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007J*\u0010\t\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/LiveDrawerUrlHelper;", "", "()V", "getSourceKey", "", "enterFromMerge", "enterMethod", "sourceList", "", "isParamInList", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveDrawerUrlHelper {
    public static final LiveDrawerUrlHelper INSTANCE = new LiveDrawerUrlHelper();

    private LiveDrawerUrlHelper() {
    }

    @JvmStatic
    public static final boolean isParamInList(String enterFromMerge, String enterMethod, List<String> sourceList) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(sourceList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "sourceList");
        return !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(getSourceKey(enterFromMerge, enterMethod, r4), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @JvmStatic
    public static final String getSourceKey(String enterFromMerge, String enterMethod, List<String> sourceList) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(sourceList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(list, "sourceList");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(enterFromMerge, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(enterMethod, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            String str = enterFromMerge + "_" + enterMethod;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (l.a(str2, "*")) {
                    return "*";
                }
                if (l.a(str, str2)) {
                    return str2;
                }
                if (n.b(str2, "*", false, 2, (Object) null) && n.c(str, n.a(str2, "*", "", false, 4, (Object) null), false, 2, (Object) null)) {
                    return str2;
                }
                if (n.c(str2, "*", false, 2, (Object) null) && n.b(str, n.a(str2, "*", "", false, 4, (Object) null), false, 2, (Object) null)) {
                    return str2;
                }
            }
        }
        return "";
    }
}
