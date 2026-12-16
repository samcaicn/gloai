package com.bytedance.android.live.browser.webview.fragment;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveAnnieFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/LiveAnnieFragment;", "Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "Lcom/bytedance/android/livesdkapi/view/IVideoFloatManager$AutoFloatEnable;", "Lcom/bytedance/android/live/browser/webview/fragment/IMuteLiveRoomControl;", "()V", "mIsMute", "", "finish", "", "getRequestPage", "", "handleChangeMuteStatus", "isMute", "inIgnoreArea", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "isAutoFloatEnable", "onDestroyView", "pullUpAdapterStatusBar", "setMuteStatus", "mute", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.b.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveAnnieFragment extends AnnieFragment implements IVideoFloatManager.AutoFloatEnable {

    /* renamed from: b, reason: collision with root package name */
    private boolean f3185b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f3186c;

    @Override // com.bytedance.android.annie.c.fragment.AnnieFragment
    public boolean a(MotionEvent motionEvent) {
        l.d(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    @Override // com.bytedance.android.annie.c.fragment.AnnieFragment
    public View c(int i) {
        if (this.f3186c == null) {
            this.f3186c = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f3186c.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f3186c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public String getRequestPage() {
        return "LiveAnnieFragment";
    }

    public boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.annie.c.fragment.AnnieFragment
    public boolean o() {
        return true;
    }

    @Override // com.bytedance.android.annie.c.fragment.AnnieFragment
    public void q() {
        HashMap hashMap = this.f3186c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public void finish() {
        d();
    }

    @Override // com.bytedance.android.annie.c.fragment.AnnieFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f3185b) {
            e(false);
        }
        q();
    }

    private final void e(boolean z) {
        if (z) {
            a.a().a(new y(47));
        } else {
            a.a().a(new y(48));
        }
        ((ILiveVideoFloatWindowService) ZeusTransformUtils.preCheckCast(e.a(ILiveVideoFloatWindowService.class), ILiveVideoFloatWindowService.class, "com.byted.broadcast.lite")).toggleLiveAudio(z);
    }
}
