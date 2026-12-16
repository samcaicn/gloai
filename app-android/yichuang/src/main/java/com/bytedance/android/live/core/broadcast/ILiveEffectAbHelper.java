package com.bytedance.android.live.core.broadcast;

import android.content.Context;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ILiveEffectAbHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/core/broadcast/ILiveEffectAbHelper;", "", "getEffectAbData", "", "Lcom/bytedance/android/live/core/setting/SettingKey;", "context", "Landroid/content/Context;", "filter", "", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.broadcast.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveEffectAbHelper {
    List<SettingKey<Object>> a(Context context, boolean z);
}
