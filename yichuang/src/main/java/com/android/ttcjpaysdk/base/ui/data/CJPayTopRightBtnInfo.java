package com.android.ttcjpaysdk.base.ui.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CJPayTopRightBtnInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nR\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/data/CJPayTopRightBtnInfo;", "Lcom/android/ttcjpaysdk/base/json/CJPayObject;", "()V", "action", "", "bio_type", "desc", "getActionType", "Lcom/android/ttcjpaysdk/base/ui/data/CJPayTopRightBtnInfo$ActionType;", "getBioType", "Lcom/android/ttcjpaysdk/base/ui/data/CJPayTopRightBtnInfo$BioType;", "ActionType", "BioType", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayTopRightBtnInfo implements CJPayObject {
    public String desc = "";
    public String action = "";
    public String bio_type = "";

    /* compiled from: CJPayTopRightBtnInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/data/CJPayTopRightBtnInfo$ActionType;", "", "(Ljava/lang/String;I)V", "BIO_VERIFY", "FACE_VERIFY", "DEFAULT", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum ActionType {
        BIO_VERIFY,
        FACE_VERIFY,
        DEFAULT;

        public static ActionType valueOf(String str) {
            return (ActionType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ActionType.class, str), ActionType.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CJPayTopRightBtnInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/data/CJPayTopRightBtnInfo$BioType;", "", "(Ljava/lang/String;I)V", "FINGER", "DEFAULT", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum BioType {
        FINGER,
        DEFAULT;

        public static BioType valueOf(String str) {
            return (BioType) ZeusTransformUtils.preCheckCast(Enum.valueOf(BioType.class, str), BioType.class, "com.byted.broadcast.lite");
        }
    }

    public final ActionType getActionType() {
        String str = this.action;
        int hashCode = str.hashCode();
        if (hashCode != -815673456) {
            if (hashCode == 2103775565 && str.equals("forget_pwd_verify")) {
                return ActionType.FACE_VERIFY;
            }
        } else if (str.equals("bio_verify")) {
            return ActionType.BIO_VERIFY;
        }
        return ActionType.DEFAULT;
    }

    public final BioType getBioType() {
        String str = this.bio_type;
        if (str.hashCode() == 2073851753 && str.equals("FINGER")) {
            return BioType.FINGER;
        }
        return BioType.DEFAULT;
    }
}
