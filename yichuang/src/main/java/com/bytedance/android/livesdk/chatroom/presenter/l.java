package com.bytedance.android.livesdk.chatroom.presenter;

import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;

/* compiled from: StickerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class l extends n<a> {
    protected static final String a = "l";
    protected q b;
    private CompositeDisposable e = new CompositeDisposable();

    /* compiled from: StickerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void b(List<RoomDecoration> list);

        int[] d();
    }

    public void f() {
    }

    @Override // 
    public a k() {
        return (a) ZeusTransformUtils.preCheckCast(super.getViewInterface(), a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        super.detachView();
        CompositeDisposable compositeDisposable = this.e;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public final void a(q qVar) {
        this.b = qVar;
    }

    public void a(RoomDecoration roomDecoration) {
        if (roomDecoration.isTimeDecoration()) {
            HashMap hashMap = new HashMap();
            hashMap.put("enter_from_merge", "live_sticker");
            com.bytedance.android.livesdk.log.h.a().a("live_timetable_show", hashMap, new Object[0]);
        }
    }

    public void h() {
        com.bytedance.android.livesdk.ao.b.aX.setValue("");
        com.bytedance.android.livesdk.ao.b.aY.setValue(31);
    }

    public final String a(int i) {
        String a2 = an.a(i);
        return TextUtils.isEmpty(a2) ? "" : a2;
    }
}
