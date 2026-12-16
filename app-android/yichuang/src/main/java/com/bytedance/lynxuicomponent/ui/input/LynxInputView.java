package com.bytedance.lynxuicomponent.ui.input;

import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.widget.EditText;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lynxuicomponent.ui.textarea.LynxTextAreaView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxInputView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/lynxuicomponent/ui/input/LynxInputView;", "Lcom/bytedance/lynxuicomponent/ui/textarea/LynxTextAreaView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "customConfig", "", "editText", "Landroid/widget/EditText;", "customInputTypeSetting", "type", "", "lynxuicomponent_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxInputView extends LynxTextAreaView {
    @Override // com.bytedance.lynxuicomponent.ui.textarea.LynxTextAreaView
    public void a(EditText editText) {
        l.d(editText, "editText");
        editText.setLines(1);
        editText.setSingleLine(true);
        editText.setHorizontallyScrolling(true);
    }

    @Override // com.bytedance.lynxuicomponent.ui.textarea.LynxTextAreaView
    public void a(EditText editText, String str) {
        l.d(editText, "editText");
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1034364087:
                if (str.equals("number")) {
                    editText.setInputType(2);
                    return;
                }
                return;
            case 3556653:
                if (str.equals(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)) {
                    editText.setInputType(1);
                    return;
                }
                return;
            case 95582509:
                if (str.equals("digit")) {
                    editText.setInputType(8194);
                    return;
                }
                return;
            case 1216985755:
                if (str.equals("password")) {
                    editText.setInputType(RoomErrorKt.ERROR_CODE_TEEN_MODE);
                    editText.setTransformationMethod((TransformationMethod) ZeusTransformUtils.preCheckCast(PasswordTransformationMethod.getInstance(), TransformationMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                }
                return;
            default:
                return;
        }
    }
}
