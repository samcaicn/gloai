package com.bytedance.android.livesdkapi.calendar;

import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ICalendarManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/reflect/Field;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class ICalendarManager$EventRecord$toString$1 extends m implements Function1<Field, String> {
    final /* synthetic */ ICalendarManager.EventRecord this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ICalendarManager$EventRecord$toString$1(ICalendarManager.EventRecord eventRecord) {
        super(1);
        this.this$0 = eventRecord;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return invoke((Field) ZeusTransformUtils.preCheckCast(obj, Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final String invoke(Field field) {
        l.b(field, "it");
        field.setAccessible(true);
        return field.getName() + '=' + field.get(this.this$0);
    }
}
