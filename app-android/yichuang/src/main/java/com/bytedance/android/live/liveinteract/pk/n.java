package com.bytedance.android.live.liveinteract.pk;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bo;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdkapi.depend.model.live.BattleMode;
import com.bytedance.android.livesdkapi.depend.model.live.BattleMultipleMatches3;
import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSettingInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PkState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"isPenalFinish", "", "battleSetting", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "serverTime", "", "isPkFinish", "transition", "", "curState", "Lcom/bytedance/android/live/liveinteract/pk/LinkPkState;", "action", "Lcom/bytedance/android/live/liveinteract/pk/IPkAction;", "liveinteract-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class n {
    public static final void a(LinkPkState linkPkState, IPkAction iPkAction) {
        BattleOperationalPlay battleOperationalPlay;
        BattleOperationalPlay battleOperationalPlay2;
        BattleMultipleMatches3 battleMultipleMatches3;
        BattleMultipleMatches3 battleMultipleMatches32;
        BattleMultipleMatches3 battleMultipleMatches33;
        BattleMultipleMatches3 battleMultipleMatches34;
        BattleMultipleMatches3 battleMultipleMatches35;
        BattleMultipleMatches3 battleMultipleMatches36;
        BattleMultipleMatches3 battleMultipleMatches37;
        BattleMultipleMatches3 battleMultipleMatches38;
        BattleMode battleMode;
        BattleMode.StealTowerData stealTowerData;
        IPkAction iPkAction2 = (IPkAction) ZeusTransformUtils.wrapperContextForParams(iPkAction, IPkAction.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(linkPkState, "curState");
        kotlin.jvm.internal.l.d(iPkAction2, "action");
        if (linkPkState.getState() == c.f.a) {
            if (ZeusTransformUtils.instanceOf(iPkAction2, PkStartAction.class)) {
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkInfo());
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime());
                RoomLinkInfo linkInfo = ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkInfo();
                if (linkInfo != null && (battleMode = linkInfo.battleMode) != null && (stealTowerData = battleMode.stealTowerData) != null && stealTowerData.mIsFinished && stealTowerData.mIsAttackerWon != 0) {
                    linkPkState.a(c.f.e);
                    return;
                }
                RoomLinkInfo linkInfo2 = ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkInfo();
                if (linkInfo2 != null) {
                    BattleOperationalPlay battleOperationalPlay3 = linkInfo2.multipleMatches;
                    if (battleOperationalPlay3 != null && battleOperationalPlay3.operationalPlayType == BattleOperationalPlay.OperationalPlayType.OperationalPlayType_MultipleMatches3.ordinal()) {
                        BattleSettingInRoom battleSettingInRoom = linkInfo2.battleSetting;
                        kotlin.jvm.internal.l.b(battleSettingInRoom, "it.battleSetting");
                        if (!a((BattleSetting) ZeusTransformUtils.preCheckCast(battleSettingInRoom, BattleSetting.class, "com.byted.broadcast.lite"), ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                            linkPkState.a(c.f.c);
                        } else {
                            BattleOperationalPlay battleOperationalPlay4 = linkInfo2.multipleMatches;
                            if (battleOperationalPlay4 != null && (battleMultipleMatches38 = battleOperationalPlay4.multipleMatches3) != null && !battleMultipleMatches38.end) {
                                linkPkState.a(c.f.d);
                            } else {
                                BattleSettingInRoom battleSettingInRoom2 = linkInfo2.battleSetting;
                                kotlin.jvm.internal.l.b(battleSettingInRoom2, "it.battleSetting");
                                if (!b((BattleSetting) ZeusTransformUtils.preCheckCast(battleSettingInRoom2, BattleSetting.class, "com.byted.broadcast.lite"), ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                                    linkPkState.a(c.f.e);
                                } else {
                                    linkPkState.a(c.f.f);
                                }
                            }
                        }
                    } else {
                        BattleSettingInRoom battleSettingInRoom3 = linkInfo2.battleSetting;
                        kotlin.jvm.internal.l.b(battleSettingInRoom3, "it.battleSetting");
                        if (!a((BattleSetting) ZeusTransformUtils.preCheckCast(battleSettingInRoom3, BattleSetting.class, "com.byted.broadcast.lite"), ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                            linkPkState.a(c.f.b);
                        } else {
                            BattleSettingInRoom battleSettingInRoom4 = linkInfo2.battleSetting;
                            kotlin.jvm.internal.l.b(battleSettingInRoom4, "it.battleSetting");
                            if (!b((BattleSetting) ZeusTransformUtils.preCheckCast(battleSettingInRoom4, BattleSetting.class, "com.byted.broadcast.lite"), ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                                linkPkState.a(c.f.e);
                            } else {
                                linkPkState.a(c.f.f);
                            }
                        }
                    }
                }
                br linkMicBattleMessage = ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkMicBattleMessage();
                if (linkMicBattleMessage != null) {
                    BattleOperationalPlay battleOperationalPlay5 = linkMicBattleMessage.f;
                    if (battleOperationalPlay5 != null && battleOperationalPlay5.operationalPlayType == BattleOperationalPlay.OperationalPlayType.OperationalPlayType_MultipleMatches3.ordinal()) {
                        BattleSetting battleSetting = linkMicBattleMessage.a;
                        kotlin.jvm.internal.l.b(battleSetting, "it.mBattleSetting");
                        if (!a(battleSetting, ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                            linkPkState.a(c.f.c);
                            return;
                        }
                        BattleOperationalPlay battleOperationalPlay6 = linkMicBattleMessage.f;
                        if (battleOperationalPlay6 != null && (battleMultipleMatches37 = battleOperationalPlay6.multipleMatches3) != null && !battleMultipleMatches37.end) {
                            linkPkState.a(c.f.d);
                            return;
                        }
                        BattleSetting battleSetting2 = linkMicBattleMessage.a;
                        kotlin.jvm.internal.l.b(battleSetting2, "it.mBattleSetting");
                        if (!b(battleSetting2, ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                            linkPkState.a(c.f.e);
                            return;
                        } else {
                            linkPkState.a(c.f.f);
                            return;
                        }
                    }
                    BattleSetting battleSetting3 = linkMicBattleMessage.a;
                    kotlin.jvm.internal.l.b(battleSetting3, "it.mBattleSetting");
                    if (!a(battleSetting3, ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                        linkPkState.a(c.f.b);
                        return;
                    }
                    BattleSetting battleSetting4 = linkMicBattleMessage.a;
                    kotlin.jvm.internal.l.b(battleSetting4, "it.mBattleSetting");
                    if (!b(battleSetting4, ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime())) {
                        linkPkState.a(c.f.e);
                        return;
                    } else {
                        linkPkState.a(c.f.f);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (linkPkState.getState() == c.f.b) {
            if (ZeusTransformUtils.instanceOf(iPkAction2, PkEndAction.class)) {
                linkPkState.a(c.f.e);
                RoomLinkInfo a = ((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getA();
                if (a != null) {
                    linkPkState.a(a);
                }
                linkPkState.a(((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getD());
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkAction2, LinkFinishAction.class)) {
                linkPkState.a(c.f.a);
                linkPkState.a((RoomLinkInfo) ZeusTransformUtils.preCheckCast((Object) null, RoomLinkInfo.class, "com.byted.broadcast.lite"));
                linkPkState.a(0L);
                return;
            } else if (ZeusTransformUtils.instanceOf(iPkAction2, PkCutShortAction.class)) {
                linkPkState.a(c.f.f);
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(iPkAction2, PkEndOptimizeAction.class)) {
                    linkPkState.a(c.f.f);
                    return;
                }
                return;
            }
        }
        if (linkPkState.getState() == c.f.c) {
            if (ZeusTransformUtils.instanceOf(iPkAction2, PkEndAction.class)) {
                linkPkState.a(((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getD());
                RoomLinkInfo a2 = ((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getA();
                if (a2 != null) {
                    linkPkState.a(a2);
                    BattleOperationalPlay battleOperationalPlay7 = a2.multipleMatches;
                    if (battleOperationalPlay7 != null && (battleMultipleMatches36 = battleOperationalPlay7.multipleMatches3) != null && !battleMultipleMatches36.end) {
                        linkPkState.a(c.f.d);
                    } else {
                        linkPkState.a(c.f.e);
                        com.bytedance.android.live.linkpk.c.h().z = true;
                    }
                }
                com.bytedance.android.livesdk.message.model.j b = ((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getB();
                if (b != null) {
                    BattleOperationalPlay battleOperationalPlay8 = b.d;
                    if (battleOperationalPlay8 != null && (battleMultipleMatches35 = battleOperationalPlay8.multipleMatches3) != null && !battleMultipleMatches35.end) {
                        linkPkState.a(c.f.d);
                    } else {
                        linkPkState.a(c.f.e);
                        com.bytedance.android.live.linkpk.c.h().z = true;
                    }
                }
                bo c = ((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getC();
                if (c != null) {
                    BattleOperationalPlay battleOperationalPlay9 = c.c;
                    if (battleOperationalPlay9 != null && (battleMultipleMatches34 = battleOperationalPlay9.multipleMatches3) != null && !battleMultipleMatches34.end) {
                        linkPkState.a(c.f.d);
                        return;
                    } else {
                        linkPkState.a(c.f.e);
                        com.bytedance.android.live.linkpk.c.h().z = true;
                        return;
                    }
                }
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkAction2, LinkFinishAction.class)) {
                linkPkState.a(c.f.a);
                linkPkState.a((RoomLinkInfo) ZeusTransformUtils.preCheckCast((Object) null, RoomLinkInfo.class, "com.byted.broadcast.lite"));
                linkPkState.a(0L);
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(iPkAction2, PkEndOptimizeAction.class)) {
                    linkPkState.a(c.f.f);
                    com.bytedance.android.live.linkpk.c.h().z = true;
                    return;
                }
                return;
            }
        }
        if (linkPkState.getState() == c.f.d) {
            if (ZeusTransformUtils.instanceOf(iPkAction2, PkStartAction.class)) {
                linkPkState.a(c.f.c);
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkInfo());
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime());
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkAction2, PkEndAction.class)) {
                linkPkState.a(((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getD());
                RoomLinkInfo a3 = ((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getA();
                if (a3 != null) {
                    linkPkState.a(a3);
                    BattleOperationalPlay battleOperationalPlay10 = a3.multipleMatches;
                    if (battleOperationalPlay10 != null && (battleMultipleMatches33 = battleOperationalPlay10.multipleMatches3) != null && battleMultipleMatches33.end) {
                        linkPkState.a(c.f.e);
                        com.bytedance.android.live.linkpk.c.h().z = true;
                    }
                }
                com.bytedance.android.livesdk.message.model.j b2 = ((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getB();
                if (b2 != null) {
                    BattleOperationalPlay battleOperationalPlay11 = b2.d;
                    if (battleOperationalPlay11 != null && (battleMultipleMatches32 = battleOperationalPlay11.multipleMatches3) != null && !battleMultipleMatches32.end) {
                        linkPkState.a(c.f.d);
                    } else {
                        linkPkState.a(c.f.e);
                        com.bytedance.android.live.linkpk.c.h().z = true;
                    }
                }
                bo c2 = ((PkEndAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkEndAction.class, "com.byted.broadcast.lite")).getC();
                if (c2 != null) {
                    BattleOperationalPlay battleOperationalPlay12 = c2.c;
                    if (battleOperationalPlay12 != null && (battleMultipleMatches3 = battleOperationalPlay12.multipleMatches3) != null && !battleMultipleMatches3.end) {
                        linkPkState.a(c.f.d);
                        return;
                    } else {
                        linkPkState.a(c.f.e);
                        com.bytedance.android.live.linkpk.c.h().z = true;
                        return;
                    }
                }
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkAction2, LinkFinishAction.class)) {
                linkPkState.a(c.f.a);
                linkPkState.a((RoomLinkInfo) ZeusTransformUtils.preCheckCast((Object) null, RoomLinkInfo.class, "com.byted.broadcast.lite"));
                linkPkState.a(0L);
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(iPkAction2, PkEndOptimizeAction.class)) {
                    linkPkState.a(c.f.f);
                    com.bytedance.android.live.linkpk.c.h().z = true;
                    return;
                }
                return;
            }
        }
        if (linkPkState.getState() == c.f.e) {
            if (ZeusTransformUtils.instanceOf(iPkAction2, PenalFinishAction.class)) {
                linkPkState.a(c.f.f);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkAction2, PkStartAction.class)) {
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkInfo());
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime());
                if (((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkMicBattleMessage() != null) {
                    br linkMicBattleMessage2 = ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkMicBattleMessage();
                    if (linkMicBattleMessage2 != null && (battleOperationalPlay2 = linkMicBattleMessage2.f) != null && battleOperationalPlay2.operationalPlayType == BattleOperationalPlay.OperationalPlayType.OperationalPlayType_MultipleMatches3.ordinal()) {
                        linkPkState.a(c.f.c);
                        return;
                    } else {
                        linkPkState.a(c.f.b);
                        return;
                    }
                }
                linkPkState.a(c.f.b);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkAction2, LinkFinishAction.class)) {
                linkPkState.a(c.f.a);
                return;
            }
            return;
        }
        if (linkPkState.getState() == c.f.f) {
            if (ZeusTransformUtils.instanceOf(iPkAction2, PkStartAction.class)) {
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkInfo());
                linkPkState.a(((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getServerTime());
                if (((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkMicBattleMessage() != null) {
                    br linkMicBattleMessage3 = ((PkStartAction) ZeusTransformUtils.preCheckCast(iPkAction2, PkStartAction.class, "com.byted.broadcast.lite")).getLinkMicBattleMessage();
                    if (linkMicBattleMessage3 != null && (battleOperationalPlay = linkMicBattleMessage3.f) != null && battleOperationalPlay.operationalPlayType == BattleOperationalPlay.OperationalPlayType.OperationalPlayType_MultipleMatches3.ordinal()) {
                        linkPkState.a(c.f.c);
                        return;
                    } else {
                        linkPkState.a(c.f.b);
                        return;
                    }
                }
                linkPkState.a(c.f.b);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkAction2, LinkFinishAction.class)) {
                linkPkState.a(c.f.a);
            }
        }
    }

    public static final boolean a(BattleSetting battleSetting, long j) {
        kotlin.jvm.internal.l.d(battleSetting, "battleSetting");
        return battleSetting.punishStartTimeMs != 0 || j - battleSetting.startTimeMs > ((long) (battleSetting.duration * 1000));
    }

    public static final boolean b(BattleSetting battleSetting, long j) {
        kotlin.jvm.internal.l.d(battleSetting, "battleSetting");
        if (a(battleSetting, j) && battleSetting.needSkipPenal()) {
            return true;
        }
        return battleSetting.punishStartTimeMs != 0 ? j - battleSetting.punishStartTimeMs > battleSetting.punishDuration * ((long) 1000) : j - battleSetting.startTimeMs > (((long) battleSetting.duration) + battleSetting.punishDuration) * ((long) 1000);
    }
}
