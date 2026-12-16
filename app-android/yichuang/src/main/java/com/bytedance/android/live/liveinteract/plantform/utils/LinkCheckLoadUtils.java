package com.bytedance.android.live.liveinteract.plantform.utils;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.c.c;
import com.bytedance.android.live.liveinteract.api.c.f;
import com.bytedance.android.live.liveinteract.api.data.a.a.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LinkCheckLoadUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,J\u0012\u0010-\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010.H\u0016J)\u0010/\u001a\u00020&2\u0010\u00100\u001a\f\u0012\u0006\b\u0001\u0012\u00020,\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0002\u00104R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/utils/LinkCheckLoadUtils;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "presenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/LinkControlPresenter;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/LinkControlPresenter;)V", "GAP", "", "getGAP", "()I", "MAX_COUNT", "getMAX_COUNT", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "count", "initTs", "", "getInitTs", "()J", "setInitTs", "(J)V", "getPresenter", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/LinkControlPresenter;", "setPresenter", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/LinkControlPresenter;)V", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "seiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "getSeiHelper", "()Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "setSeiHelper", "(Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;)V", "timeStamp", "dispose", "", "isVersionSupported", "", "ver", "onSei", "sei", "", "onSeiUpdated", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onTalkStateUpdated", "var1", "", "var2", "", "([Ljava/lang/String;[Z)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.g.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkCheckLoadUtils implements a.a {
    private f a;
    private long b;
    private final int c;
    private int d;
    private final int e;
    private CompositeDisposable f;
    private long g;
    private Room h;
    private n i;

    public boolean isVersionSupported(int ver) {
        return true;
    }

    public LinkCheckLoadUtils(Room room, n nVar) {
        l.d(room, "room");
        l.d(nVar, "presenter");
        this.h = room;
        this.i = nVar;
        this.a = new f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, "com.byted.broadcast.lite"));
        this.c = 3000;
        this.e = 3;
        this.f = new CompositeDisposable();
        this.g = System.currentTimeMillis();
    }

    public final void a(String str) {
        g s = g.CC.s();
        Integer valueOf = s != null ? Integer.valueOf(s.k()) : null;
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        h linkUserInfoCenter = ((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getLinkUserInfoCenter();
        boolean z = valueOf != null && valueOf.intValue() == 2 && Lists.isEmpty(linkUserInfoCenter != null ? linkUserInfoCenter.c() : null);
        if (((valueOf != null && valueOf.intValue() == 0) || z) && System.currentTimeMillis() - this.g >= this.c && str != null) {
            this.a.a(str);
        }
    }

    public void onSeiUpdated(SeiAppData sei) {
        String channelId;
        if (System.currentTimeMillis() - this.b < this.c) {
            return;
        }
        this.b = System.currentTimeMillis();
        int i = this.d;
        if (i > this.e) {
            return;
        }
        this.d = i + 1;
        Long d = (sei == null || (channelId = sei.getChannelId()) == null) ? null : kotlin.e.n.d(channelId);
        if (sei != null && sei.getVersion() == 2) {
            this.i.b(this.h);
            return;
        }
        if (sei != null && sei.getVersion() == 6) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_MULTI_ANCHOR_SEI_LOAD_BACKUP_ENABLE;
            l.b(settingKey, "LiveConfigSettingKeys.LI…OR_SEI_LOAD_BACKUP_ENABLE");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…_LOAD_BACKUP_ENABLE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && d != null) {
                this.i.a(d);
                com.bytedance.android.live.core.b.a.c("ttlive_link", "multiAnchorSeiBackup roomId:" + this.h.getId() + " channelId:" + d);
                return;
            }
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error_code", sei != null ? Integer.valueOf(sei.getVersion()) : null);
        c.a("link_check_load", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void a() {
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }
}
