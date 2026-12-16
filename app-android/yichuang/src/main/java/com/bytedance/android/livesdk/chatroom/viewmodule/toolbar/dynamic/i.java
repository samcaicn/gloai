package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.en;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarConvert.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006\u001a\u001c\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0006¨\u0006\r"}, d2 = {"convert2Model", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lcom/bytedance/android/livesdk/message/model/ToolBarControlMessage;", "toLocalData", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "isAnchor", "", "isInMore", "toLocalExtData", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", "toModel", "Lcom/bytedance/android/livesdkapi/depend/model/live/ToolbarComponentData;", "fromMsg", "liveroom-api_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class i {
    public static final NewToolbarModel a(ToolbarComponentData toolbarComponentData, boolean z) {
        l.d(toolbarComponentData, "$this$toModel");
        return NewToolbarModel.a.a(toolbarComponentData, z);
    }

    public static final ToolbarButton a(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        l.d(newToolbarModel, "$this$toLocalData");
        return ToolbarComponentConfig.a.a(newToolbarModel.getB(), z, z2);
    }

    public static final ExtendedToolbarButton b(NewToolbarModel newToolbarModel, boolean z, boolean z2) {
        l.d(newToolbarModel, "$this$toLocalExtData");
        ToolbarButton a = a(newToolbarModel, z, z2);
        if (a != null) {
            return a.extended();
        }
        return null;
    }

    public static final NewToolbarModel a(en enVar) {
        l.d(enVar, "$this$convert2Model");
        NewToolbarModel newToolbarModel = new NewToolbarModel();
        newToolbarModel.a(enVar.a);
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(enVar.d, CharSequence.class, "com.byted.broadcast.lite"))) {
            String str = enVar.d;
            if (str == null) {
                str = "";
            }
            newToolbarModel.a(str);
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(enVar.f, CharSequence.class, "com.byted.broadcast.lite"))) {
            String str2 = enVar.f;
            if (str2 == null) {
                str2 = "";
            }
            newToolbarModel.c(str2);
        }
        newToolbarModel.a(enVar.e);
        String str3 = enVar.g;
        newToolbarModel.b(str3 != null ? str3 : "");
        newToolbarModel.b(enVar.h);
        newToolbarModel.getI().a(true);
        newToolbarModel.c(enVar.i);
        return newToolbarModel;
    }
}
