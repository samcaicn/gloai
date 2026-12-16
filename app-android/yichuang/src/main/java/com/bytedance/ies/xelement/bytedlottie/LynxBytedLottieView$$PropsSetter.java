package com.bytedance.ies.xelement.bytedlottie;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxBytedLottieView$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        char c;
        LynxBytedLottieView lynxBytedLottieView = (LynxBytedLottieView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxBytedLottieView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        switch (str.hashCode()) {
            case -1796070362:
                if (str.equals("playstatus")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1566748085:
                if (str.equals("startframe")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1489589134:
                if (str.equals("objectfit")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -939482614:
                if (str.equals("only-local")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -795328846:
                if (str.equals("keeplastframe")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -629825370:
                if (str.equals("loop-count")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -261882880:
                if (str.equals("src-format")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 97533:
                if (str.equals("bid")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 114148:
                if (str.equals("src")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 3271912:
                if (str.equals("json")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 3327652:
                if (str.equals("loop")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 109641799:
                if (str.equals("speed")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 508360187:
                if (str.equals("end-frame")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1327968322:
                if (str.equals("start-frame")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 1352104895:
                if (str.equals("ignore-attach-status")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 1688643203:
                if (str.equals("repetcount")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 1731948914:
                if (str.equals("endframe")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 1821306136:
                if (str.equals("src-polyfill")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 1978397892:
                if (str.equals("auto-reverse")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                lynxBytedLottieView.setPlayStatus(qVar.c(str));
                return;
            case 1:
                lynxBytedLottieView.setStartFrame(qVar.a(str, 0));
                return;
            case 2:
                lynxBytedLottieView.setObjectFit(qVar.c(str));
                return;
            case 3:
                lynxBytedLottieView.setProgress(qVar.a(str, 0.0f));
                return;
            case 4:
                lynxBytedLottieView.setOnlyLocal(qVar.a(str, false));
                return;
            case 5:
                lynxBytedLottieView.setKeepLastFrame(qVar.a(str, true));
                return;
            case 6:
                lynxBytedLottieView.setLoopCount(qVar.a(str, 1));
                return;
            case 7:
                lynxBytedLottieView.setSrcFormat(qVar.c(str));
                return;
            case '\b':
                lynxBytedLottieView.setBID(qVar.c(str));
                return;
            case '\t':
                lynxBytedLottieView.setSrc(qVar.c(str));
                return;
            case '\n':
                lynxBytedLottieView.setJson(qVar.c(str));
                return;
            case 11:
                lynxBytedLottieView.setLoop(qVar.a(str, false));
                return;
            case '\f':
                lynxBytedLottieView.setSpeed(qVar.a(str, 0.0f));
                return;
            case '\r':
                lynxBytedLottieView.setEndFrame2(qVar.a(str, -1));
                return;
            case 14:
                lynxBytedLottieView.setStartFrame2(qVar.a(str, 0));
                return;
            case 15:
                lynxBytedLottieView.setIgnoreAttachStatus(qVar.a(str, false));
                return;
            case 16:
                lynxBytedLottieView.setAutoPlay(qVar.a(str, true));
                return;
            case 17:
                lynxBytedLottieView.setRepeat(qVar.a(str, -1));
                return;
            case 18:
                lynxBytedLottieView.setEndFrame(qVar.a(str, -1));
                return;
            case 19:
                lynxBytedLottieView.setSrcPolyfill(qVar.e(str));
                return;
            case 20:
                lynxBytedLottieView.setReverseMode(qVar.a(str, false));
                return;
            default:
                super.a(lynxBaseUI, str, qVar);
                return;
        }
    }
}
