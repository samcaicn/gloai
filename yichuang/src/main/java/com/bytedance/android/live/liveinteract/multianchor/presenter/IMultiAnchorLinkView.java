package com.bytedance.android.live.liveinteract.multianchor.presenter;

import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import kotlin.Metadata;

/* compiled from: MultiAnchorLinkPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u001a\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0010H&J\u001c\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/presenter/IMultiAnchorLinkView;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/IWidget;", "finishInternal", "", "runnable", "Ljava/lang/Runnable;", "reqSrc", "", "getAnchorLinkRematchView", "Landroid/view/ViewGroup;", "loadPkWidget", "battleSetting", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "onAnchorStateChanged", "senderInteractId", "isForeGround", "", "switchToPk", "rtcExtInfo", "liveCoreExtInfo", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IMultiAnchorLinkView extends j {
    void a(BattleSetting battleSetting);

    void a(Runnable runnable, String str);

    void a(String str, String str2);

    void a(String str, boolean z);

    ViewGroup f();
}
