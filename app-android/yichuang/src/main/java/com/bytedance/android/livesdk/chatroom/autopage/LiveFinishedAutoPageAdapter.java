package com.bytedance.android.livesdk.chatroom.autopage;

import android.os.Bundle;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveFinishedAutoPageConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveFinishedAutoPageAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u001a\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u001a\u0010\u0011\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/autopage/LiveFinishedAutoPageAdapter;", "Lcom/bytedance/android/livesdk/chatroom/autopage/IAutoPageAdapter;", "()V", "mAutoPageChangeCount", "", "mConfig", "Lcom/bytedance/android/livesdk/config/LiveFinishedAutoPageConfig;", "autoPageAnimDuration", "autoPageTimesLimit", "", "logRoomSkip", "", "bundle", "Landroid/os/Bundle;", "onAutoPageResult", "status", "reset", "shouldAutoPageChange", "isSlideUp", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveFinishedAutoPageAdapter implements IAutoPageAdapter {
    public static final a a = new a(null);
    private int b;
    private LiveFinishedAutoPageConfig c;

    @Override // com.bytedance.android.livesdk.chatroom.autopage.IAutoPageAdapter
    public int a() {
        return 0;
    }

    public LiveFinishedAutoPageAdapter() {
        SettingKey<LiveFinishedAutoPageConfig> settingKey = LiveConfigSettingKeys.LIVE_FINISH_AUTO_PAGE_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_FINISH_AUTO_PAGE_CONFIG");
        this.c = (LiveFinishedAutoPageConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveFinishedAutoPageConfig.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveFinishedAutoPageAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/autopage/LiveFinishedAutoPageAdapter$Companion;", "", "()V", "ENTER_ROOM_SUCCEED_TAG", "", "FIRST_ENTER_ROOM", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c2, code lost:
    
        if (r7.contains(r3 + "_" + r4) == false) goto L58;
     */
    @Override // com.bytedance.android.livesdk.chatroom.autopage.IAutoPageAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(android.os.Bundle r7, boolean r8) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Le8
            com.bytedance.android.livesdk.config.y r1 = r6.c
            if (r1 == 0) goto Le8
            java.lang.String r1 = "enter_room_succeed_tag"
            boolean r1 = r7.getBoolean(r1, r0)
            if (r1 != 0) goto Le8
            com.bytedance.android.livesdk.config.y r1 = r6.c
            if (r1 != 0) goto L16
            kotlin.jvm.internal.l.a()
        L16:
            boolean r1 = r1.getB()
            if (r1 != 0) goto L1e
            goto Le8
        L1e:
            java.lang.String r1 = "live.intent.extra.ENTER_LIVE_EXTRA"
            android.os.Bundle r1 = r7.getBundle(r1)
            java.lang.String r2 = "enter_from_merge"
            java.lang.String r3 = r7.getString(r2)
            r4 = 0
            if (r3 == 0) goto L2e
            goto L36
        L2e:
            if (r1 == 0) goto L35
            java.lang.String r3 = r1.getString(r2)
            goto L36
        L35:
            r3 = r4
        L36:
            java.lang.String r2 = "enter_method"
            java.lang.String r5 = r7.getString(r2)
            if (r5 == 0) goto L40
            r4 = r5
            goto L46
        L40:
            if (r1 == 0) goto L46
            java.lang.String r4 = r1.getString(r2)
        L46:
            if (r3 == 0) goto Le8
            if (r4 != 0) goto L4c
            goto Le8
        L4c:
            if (r8 != 0) goto L4f
            return r0
        L4f:
            com.bytedance.android.livesdk.config.y r8 = r6.c
            if (r8 != 0) goto L56
            kotlin.jvm.internal.l.a()
        L56:
            java.util.List r8 = r8.d()
            r1 = 1
            java.lang.String r2 = "_"
            if (r8 == 0) goto L8f
            com.bytedance.android.livesdk.config.y r8 = r6.c
            if (r8 != 0) goto L66
            kotlin.jvm.internal.l.a()
        L66:
            java.util.List r8 = r8.d()
            if (r8 != 0) goto L6f
            kotlin.jvm.internal.l.a()
        L6f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r2)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            boolean r8 = r8.contains(r5)
            if (r8 == 0) goto L8f
            java.lang.String r8 = "first_enter_room"
            boolean r7 = r7.getBoolean(r8, r0)
            r7 = r7 ^ r1
            return r7
        L8f:
            com.bytedance.android.livesdk.config.y r7 = r6.c
            if (r7 != 0) goto L96
            kotlin.jvm.internal.l.a()
        L96:
            java.util.List r7 = r7.c()
            if (r7 == 0) goto Lc4
            com.bytedance.android.livesdk.config.y r7 = r6.c
            if (r7 != 0) goto La3
            kotlin.jvm.internal.l.a()
        La3:
            java.util.List r7 = r7.c()
            if (r7 != 0) goto Lac
            kotlin.jvm.internal.l.a()
        Lac:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            r8.append(r2)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            boolean r7 = r7.contains(r8)
            if (r7 != 0) goto Le7
        Lc4:
            com.bytedance.android.livesdk.config.y r7 = r6.c
            if (r7 != 0) goto Lcb
            kotlin.jvm.internal.l.a()
        Lcb:
            java.util.List r7 = r7.c()
            if (r7 == 0) goto Le8
            com.bytedance.android.livesdk.config.y r7 = r6.c
            if (r7 != 0) goto Ld8
            kotlin.jvm.internal.l.a()
        Ld8:
            java.util.List r7 = r7.c()
            if (r7 != 0) goto Le1
            kotlin.jvm.internal.l.a()
        Le1:
            boolean r7 = r7.contains(r4)
            if (r7 == 0) goto Le8
        Le7:
            return r1
        Le8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.autopage.LiveFinishedAutoPageAdapter.a(android.os.Bundle, boolean):boolean");
    }

    @Override // com.bytedance.android.livesdk.chatroom.autopage.IAutoPageAdapter
    public boolean b() {
        LiveFinishedAutoPageConfig liveFinishedAutoPageConfig = this.c;
        if (liveFinishedAutoPageConfig != null) {
            int i = this.b;
            if (liveFinishedAutoPageConfig == null) {
                l.a();
            }
            if (i < liveFinishedAutoPageConfig.getA()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.autopage.IAutoPageAdapter
    public void a(Bundle bundle, int i) {
        if (i == 1 || i == 2) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_room_auto_page_toast, "string", "ttlive_live_room_auto_page_toast")));
            this.b++;
            a(bundle);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.autopage.IAutoPageAdapter
    public void c() {
        this.b = 0;
    }

    private final void a(Bundle bundle) {
        h.a().a("room_skip", new Object[]{Room.class, s.class});
    }
}
