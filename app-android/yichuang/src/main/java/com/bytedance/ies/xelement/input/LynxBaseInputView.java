package com.bytedance.ies.xelement.input;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.text.z;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.utils.ColorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.k;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: LynxBaseInputView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\b\u0016\u0018\u0000 Æ\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006Æ\u0001Ç\u0001È\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001c\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\b\u0010\\\u001a\u00020WH\u0016J\u0012\u0010]\u001a\u00020W2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\u001c\u0010^\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\u0012\u0010_\u001a\u00020\u000e2\b\u0010`\u001a\u0004\u0018\u00010aH\u0014J\u0010\u0010b\u001a\u00020W2\u0006\u0010c\u001a\u00020\u0002H\u0016J\u001a\u0010d\u001a\u00020W2\u0006\u0010c\u001a\u00020\u00022\b\u0010e\u001a\u0004\u0018\u00010AH\u0016J\u0010\u0010f\u001a\u00020\u00102\u0006\u0010g\u001a\u00020\u0010H\u0016J\b\u0010h\u001a\u00020WH\u0016J\u0012\u0010i\u001a\u00020W2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\u001a\u0010j\u001a\u0004\u0018\u00010k2\u0006\u0010\u0003\u001a\u00020a2\u0006\u0010l\u001a\u00020\u0010H\u0002J\u0006\u0010m\u001a\u00020\u000eJ\b\u0010n\u001a\u00020WH\u0004J\b\u0010o\u001a\u00020\u0010H\u0016J\u0012\u0010p\u001a\u00020W2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\b\u0010q\u001a\u00020\u0007H\u0004J\b\u0010r\u001a\u00020WH\u0002J\b\u0010s\u001a\u00020\u0007H\u0016J\b\u0010t\u001a\u00020WH\u0016J\b\u0010u\u001a\u00020WH\u0004J\u0018\u0010v\u001a\u00020W2\u0006\u0010w\u001a\u00020\u00072\u0006\u0010x\u001a\u00020\u0007H\u0016J\u0006\u0010y\u001a\u00020WJ)\u0010z\u001a\u00020W2\u0006\u0010{\u001a\u00020A2\b\u0010|\u001a\u0004\u0018\u00010\u00102\b\u0010Z\u001a\u0004\u0018\u00010[H\u0002¢\u0006\u0002\u0010}J\b\u0010~\u001a\u00020WH\u0014J\u0012\u0010\u007f\u001a\u00020W2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\u001d\u0010\u0080\u0001\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0017J\u0014\u0010\u0081\u0001\u001a\u00020W2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010AH\u0007J\u0012\u0010\u0083\u0001\u001a\u00020W2\u0007\u0010\u0084\u0001\u001a\u00020\u0007H\u0007J\u0012\u0010\u0085\u0001\u001a\u00020W2\u0007\u0010\u0086\u0001\u001a\u00020\u0007H\u0007J\u0012\u0010\u0087\u0001\u001a\u00020W2\u0007\u0010\u0088\u0001\u001a\u00020\u0007H\u0007J\u0014\u0010\u0089\u0001\u001a\u00020W2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010AH\u0007J\u0012\u0010\u008a\u0001\u001a\u00020W2\u0007\u0010\u008b\u0001\u001a\u00020\u0007H\u0007J\u0014\u0010\u008c\u0001\u001a\u00020W2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010AH\u0007J\u0014\u0010\u008d\u0001\u001a\u00020W2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010AH\u0007J\u001b\u0010\u008f\u0001\u001a\u00020W2\u0007\u0010c\u001a\u00030\u0090\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010\u0091\u0001\u001a\u00020W2\u0007\u0010\u0092\u0001\u001a\u00020\u0007H\u0007J\u0014\u0010\u0093\u0001\u001a\u00020W2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010AH\u0002J!\u0010\u0095\u0001\u001a\u00020W2\u0016\u0010`\u001a\u0012\u0012\u0004\u0012\u00020A\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010\u0096\u0001H\u0016J\u0012\u0010\u0098\u0001\u001a\u00020W2\u0007\u0010\u0099\u0001\u001a\u00020\u0007H\u0007J\u0013\u0010\u009a\u0001\u001a\u00020W2\b\u0010\u008e\u0001\u001a\u00030\u009b\u0001H\u0007J\u0014\u0010\u009c\u0001\u001a\u00020W2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010AH\u0007J\u0015\u0010\u009d\u0001\u001a\u00020W2\n\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0007J\u0013\u0010\u009f\u0001\u001a\u00020W2\b\u0010 \u0001\u001a\u00030¡\u0001H\u0002J\u0012\u0010¢\u0001\u001a\u00020W2\u0007\u0010£\u0001\u001a\u00020\u0010H\u0007J\u0013\u0010¤\u0001\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010YH\u0007J\u0014\u0010¥\u0001\u001a\u00020W2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010AH\u0007J\u0014\u0010¦\u0001\u001a\u00020W2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010AH\u0007J\u0012\u0010§\u0001\u001a\u00020W2\u0007\u0010¨\u0001\u001a\u00020\u0007H\u0007J\u0012\u0010©\u0001\u001a\u00020W2\u0007\u0010ª\u0001\u001a\u00020\u0007H\u0007J\u0012\u0010«\u0001\u001a\u00020W2\u0007\u0010¬\u0001\u001a\u00020\u0007H\u0007J\u0012\u0010\u00ad\u0001\u001a\u00020W2\u0007\u0010\u0082\u0001\u001a\u00020SH\u0007J\u0012\u0010®\u0001\u001a\u00020W2\u0007\u0010¯\u0001\u001a\u00020\u0010H\u0017J\u0015\u0010°\u0001\u001a\u00020W2\n\u0010±\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0007J\u0014\u0010²\u0001\u001a\u00020W2\t\u0010³\u0001\u001a\u0004\u0018\u00010YH\u0007J\u0014\u0010´\u0001\u001a\u00020W2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010AH\u0007J\u0015\u0010µ\u0001\u001a\u00020W2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0007J\u0015\u0010¶\u0001\u001a\u00020W2\n\u0010·\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0007J\u0015\u0010¸\u0001\u001a\u00020W2\n\u0010¹\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0007J\u001d\u0010º\u0001\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\u0012\u0010»\u0001\u001a\u00020W2\u0007\u0010¼\u0001\u001a\u00020\u0007H\u0007J\u0012\u0010½\u0001\u001a\u00020W2\u0007\u0010¾\u0001\u001a\u00020\u0007H\u0007J\u0011\u0010¿\u0001\u001a\u00020W2\u0006\u0010g\u001a\u00020\u0010H\u0007J\u001d\u0010À\u0001\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\t\u0010Á\u0001\u001a\u00020WH\u0002J\u001b\u0010Â\u0001\u001a\u00020k2\u0007\u0010Ã\u0001\u001a\u00020k2\u0007\u0010\u008e\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010Ä\u0001\u001a\u00020W2\u0007\u0010Å\u0001\u001a\u00020\u0010H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR\u001a\u0010\"\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\fR\u001a\u0010%\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR\u001a\u0010(\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR$\u0010+\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b,\u0010-\u001a\u0004\b.\u0010\n\"\u0004\b/\u0010\fR\u001a\u00100\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\n\"\u0004\b2\u0010\fR\u001a\u00103\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\n\"\u0004\b5\u0010\fR\u000e\u00106\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\n\"\u0004\b9\u0010\fR\u000e\u0010:\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u00020\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010\u001dR\u000e\u0010?\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010G\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010HR\u000e\u0010I\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010L\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\n\"\u0004\bN\u0010\fR\u001a\u0010O\u001a\u00020\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u001b\"\u0004\bQ\u0010\u001dR\u000e\u0010R\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006É\u0001"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxBaseInputView;", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "Landroid/widget/EditText;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mBlurWhenKeyboardHide", "", "mCompatNumberType", "getMCompatNumberType", "()Z", "setMCompatNumberType", "(Z)V", "mEditText", "Lcom/bytedance/ies/xelement/input/LynxEditText;", "mFontWeight", "", "mInputFilter", "Lcom/bytedance/ies/xelement/input/LynxInputFilter;", "mInputScrollHelper", "Lcom/bytedance/ies/xelement/input/LynxInputScrollHelper;", "getMInputScrollHelper", "()Lcom/bytedance/ies/xelement/input/LynxInputScrollHelper;", "setMInputScrollHelper", "(Lcom/bytedance/ies/xelement/input/LynxInputScrollHelper;)V", "mInputTypeStash", "getMInputTypeStash", "()I", "setMInputTypeStash", "(I)V", "mIsAutoFillEnabled", "mIsBindBlur", "getMIsBindBlur", "setMIsBindBlur", "mIsBindConfirm", "getMIsBindConfirm", "setMIsBindConfirm", "mIsBindFocus", "getMIsBindFocus", "setMIsBindFocus", "mIsBindInput", "getMIsBindInput", "setMIsBindInput", "mIsBindLength", "mIsBindLength$annotations", "()V", "getMIsBindLength", "setMIsBindLength", "mIsBindLine", "getMIsBindLine", "setMIsBindLine", "mIsChangeFromLynx", "getMIsChangeFromLynx", "setMIsChangeFromLynx", "mIsFocus", "mIsLineFilterLoop", "getMIsLineFilterLoop", "setMIsLineFilterLoop", "mIsScrolled", "mMaxLengthValue", "mMaxLines", "getMMaxLines", "setMMaxLines", "mNeedFocusAfterHasSize", "mPlaceHolder", "", "getMPlaceHolder", "()Ljava/lang/String;", "setMPlaceHolder", "(Ljava/lang/String;)V", "mPlaceHolderFontWeight", "mPlaceHolderTextSize", "Ljava/lang/Integer;", "mPlaceHolderUseCustomWeight", "mSoftInputModeStateStash", "mStartScrollY", "mStashChangeStateInFilterLoop", "getMStashChangeStateInFilterLoop", "setMStashChangeStateInFilterLoop", "mTextHeight", "getMTextHeight", "setMTextHeight", "mTouchStartX", "", "mTouchStartY", "mUseCustomKeyboard", "addText", "", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "callback", "Lcom/lynx/react/bridge/Callback;", "applyCompatNumberType", "blur", "controlKeyBoard", "createView", "p0", "Landroid/content/Context;", "customConfig", "editText", "customInputTypeSetting", "type", "customTextAlignSetting", "align", "destroy", "focus", "getDrawable", "Landroid/graphics/drawable/Drawable;", "id", "getEditText", "getFocus", "getOverflow", "getSelection", "hasSize", "hideSoftInput", "isFocusable", "layout", "lostFocus", "onFocusChanged", "hasFocus", "isFocusTransition", "onKeyboardGlobalLayout", "replaceText", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "index", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/lynx/react/bridge/Callback;)V", "resetPlaceHolder", "select", "sendDelEvent", "setAdjustMode", "value", "setAutoFill", "enableAutoFill", "setAutoFit", "isAutoFit", "setBlurKeyboardHide", "hideKeyboard", "setBottomInset", "setCompatNumberType", "compatNumberType", "setConfirmType", "setCursorColor", "color", "setCursorDrawableColor", "Landroid/widget/TextView;", "setDisable", "disabled", "setEditTextColorWithColorString", "colorString", "setEvents", "", "Lcom/lynx/tasm/event/EventsListener;", "setFocus", "isFocused", "setFontColor", "Lcom/lynx/react/bridge/Dynamic;", "setFontFamily", "setFontTextSize", "fontSize", "setFontTypeface", "font", "Landroid/graphics/Typeface;", "setFontWeight", "fontWeightNumberic", "setInputFilter", "setInputType", "setInputValue", "setIsAutoFillEnabled", "isAutoFillEnabled", "setIsReadOnly", "isReadOnly", "setKeyBoardFullscreenMode", "isFullscreenMode", "setLetterSpacing", "setLynxDirection", "direction", "setMaxLength", "maxLength", "setPlaceHolderStyle", "map", "setPlaceholder", "setPlaceholderColor", "setPlaceholderTextSize", "size", "setPlaceholderTextWeight", "weight", "setSelectionRange", "setShowSoftInputOnFocus", "isShowSoftInputOnFocus", "setSmartScroll", "isSmartScroll", "setTextAlign", "setValue", "showSoftInput", "tintDrawable", "drawable", "updateFontWeight", "fontWeight", "Companion", "mKeyBoardAction", "showSoftInputRetryRunnable", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxBaseInputView extends LynxUI<EditText> {
    public static final a a = new a(null);
    private boolean A;
    private int B;
    private int C;
    private LynxInputScrollHelper D;
    private boolean E;
    private boolean F;
    private boolean G;
    private LynxEditText b;
    private int c;
    private String d;
    private Integer e;
    private int f;
    private boolean g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private float q;
    private float r;
    private int s;
    private boolean t;
    private int u;
    private int v;
    private boolean w;
    private boolean x;
    private LynxInputFilter y;
    private boolean z;

    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxBaseInputView$mKeyBoardAction;", "", "(Ljava/lang/String;I)V", "SHOW", "HIDE", "KEEP", "BLUR", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private enum g {
        SHOW,
        HIDE,
        KEEP,
        BLUR;

        public static g valueOf(String str) {
            return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public void a(EditText editText) {
        l.d(editText, "editText");
    }

    public void a(EditText editText, String str) {
        l.d(editText, "editText");
    }

    public int d(int i2) {
        return 0;
    }

    public void u() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxBaseInputView(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r3 = 140(0x8c, float:1.96E-43)
            r2.c = r3
            r3 = 400(0x190, float:5.6E-43)
            r2.f = r3
            r2.h = r3
            r3 = 2147483647(0x7fffffff, float:NaN)
            r2.v = r3
            r3 = 1
            r2.B = r3
            com.bytedance.ies.xelement.input.f r3 = new com.bytedance.ies.xelement.input.f
            r3.<init>(r2)
            r2.D = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.<init>(com.lynx.tasm.behavior.j):void");
    }

    public static final /* synthetic */ LynxEditText a(LynxBaseInputView lynxBaseInputView) {
        LynxEditText lynxEditText = lynxBaseInputView.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        return lynxEditText;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View, android.widget.EditText] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ EditText createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxBaseInputView$Companion;", "", "()V", "CONFIRM_TYPE_DONE", "", "CONFIRM_TYPE_GO", "CONFIRM_TYPE_NEXT", "CONFIRM_TYPE_SEARCH", "CONFIRM_TYPE_SEND", "DEFAULT_MAX_LENGTH", "", "EMOJI_PATTERN", "EVENT_BIND_BLUR", "EVENT_BIND_CONFIRM", "EVENT_BIND_FOCUS", "EVENT_BIND_INPUT", "EVENT_BIND_LENGTH", "SCROLL_THRESHOLD", "TAG", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final String getD() {
        return this.d;
    }

    public final void a(boolean z) {
        this.j = z;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getJ() {
        return this.j;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getK() {
        return this.k;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getL() {
        return this.l;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getM() {
        return this.m;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getN() {
        return this.n;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    public final void b(boolean z) {
        this.p = z;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getP() {
        return this.p;
    }

    public final void a(int i2) {
        this.u = i2;
    }

    /* renamed from: i, reason: from getter */
    public final int getU() {
        return this.u;
    }

    public final void b(int i2) {
        this.v = i2;
    }

    /* renamed from: j, reason: from getter */
    public final int getV() {
        return this.v;
    }

    public final void c(boolean z) {
        this.w = z;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getW() {
        return this.w;
    }

    public final void d(boolean z) {
        this.x = z;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    public final void c(int i2) {
        this.B = i2;
    }

    /* renamed from: m, reason: from getter */
    public final int getB() {
        return this.B;
    }

    /* renamed from: n, reason: from getter */
    public final LynxInputScrollHelper getD() {
        return this.D;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getG() {
        return this.G;
    }

    public LynxEditText a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            l.a();
        }
        this.b = new LynxEditText(context2);
        this.y = (LynxInputFilter) ZeusTransformUtils.preCheckCast(new d(), LynxInputFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        InputFilter[] inputFilterArr = new InputFilter[1];
        LynxInputFilter lynxInputFilter = this.y;
        if (lynxInputFilter == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.ies.xelement.input.LynxInputFilter");
        }
        inputFilterArr[0] = (InputFilter) ZeusTransformUtils.preCheckCast(lynxInputFilter, InputFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        lynxEditText.setFilters(inputFilterArr);
        lynxEditText.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new b(), TextWatcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        lynxEditText.setOnFocusChangeListener((View.OnFocusChangeListener) ZeusTransformUtils.preCheckCast(new c(lynxEditText, this), View.OnFocusChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        lynxEditText.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        lynxEditText.setImeOptions(1);
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        a((EditText) ZeusTransformUtils.preCheckCast(lynxEditText2, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        lynxEditText3.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new e(), View.OnTouchListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (Build.VERSION.SDK_INT >= 26) {
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar, "lynxContext");
            if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class)) {
                LynxEditText lynxEditText4 = this.b;
                if (lynxEditText4 == null) {
                    l.c("mEditText");
                }
                lynxEditText4.setImportantForAutofill(2);
            }
        }
        LynxEditText lynxEditText5 = this.b;
        if (lynxEditText5 == null) {
            l.c("mEditText");
        }
        lynxEditText5.setTextSize(0, com.lynx.tasm.utils.l.a("14px", 0.0f, 0.0f, 0.0f, 0.0f));
        LynxEditText lynxEditText6 = this.b;
        if (lynxEditText6 == null) {
            l.c("mEditText");
        }
        lynxEditText6.setTextColor(-16777216);
        LynxEditText lynxEditText7 = this.b;
        if (lynxEditText7 == null) {
            l.c("mEditText");
        }
        return lynxEditText7;
    }

    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"com/bytedance/ies/xelement/input/LynxBaseInputView$createView$1", "Lcom/bytedance/ies/xelement/input/LynxInputFilter;", "mFilterPattern", "", "mMax", "", "filter", ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, "start", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "getMax", "setFilterPattern", "pattern", "", "setMax", "max", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements LynxInputFilter {
        private int b = IDegradeManager.BUSINESS_BASIC_PULL;
        private CharSequence c = (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

        d() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            Editable text;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(source, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Spanned spanned = (Spanned) ZeusTransformUtils.wrapperContextForParams(dest, Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(charSequence, ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE);
            l.d(spanned, "dest");
            if (!(ZeusTransformUtils.instanceOf(charSequence, SpannableStringBuilder.class) && ((UnderlineSpan[]) ((SpannableStringBuilder) ZeusTransformUtils.preCheckCast(charSequence, SpannableStringBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpans(start, end, UnderlineSpan.class)) != null) && (!n.a(this.c))) {
                charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(new k(this.c.toString()).a(charSequence, ""), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                end = charSequence.length();
            }
            int length = this.b - (spanned.length() - (dend - dstart));
            if (length > 0) {
                if (length >= end - start) {
                    return charSequence;
                }
                kotlin.d.e a = k.a(new k("(?:[🌀-🗿]|[🤀-🧿]|[😀-🙏]|[🚀-\u1f6ff]|[☀-⛿]️?|[✀-➿]️?|Ⓜ️?|[🇦-🇿]{1,2}|[🅰🅱🅾🅿🆎🆑-🆚]️?|[#*0-9]️?⃣|[↔-↙↩-↪]️?|[⬅-⬇⬛⬜⭐⭕]️?|[⤴⤵]️?|[〰〽]️?|[㊗㊙]️?|[🈁🈂🈚🈯🈲-🈺🉐🉑]️?|[‼⁉]️?|[▪▫▶◀◻-◾]️?|[©®]️?|[™ℹ]️?|🀄️?|🃏️?|[⌚⌛⌨⏏⏩-⏳⏸-⏺]️?)"), charSequence, 0, 2, (Object) null);
                w.d dVar = new w.d();
                Iterator a2 = a.a();
                while (a2.hasNext()) {
                    kotlin.e.i iVar = (kotlin.e.i) ZeusTransformUtils.preCheckCast(a2.next(), kotlin.e.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (iVar.a().getFirst() + iVar.b().length() > length + start) {
                        dVar.a = charSequence.subSequence(start, iVar.a().getFirst());
                        return (CharSequence) ZeusTransformUtils.preCheckCast(dVar.a, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                }
                return charSequence.subSequence(start, length + start);
            }
            if (LynxBaseInputView.this.getO() && (text = LynxBaseInputView.a(LynxBaseInputView.this).getText()) != null && text.length() == LynxBaseInputView.this.c) {
                LynxBaseInputView.a(LynxBaseInputView.this);
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxBaseInputView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new com.lynx.tasm.b.c(LynxBaseInputView.this.getSign(), "length"), com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (LynxBaseInputView.this.getK()) {
                LynxEditText a3 = LynxBaseInputView.a(LynxBaseInputView.this);
                j jVar2 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxBaseInputView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar2, "lynxContext");
                com.lynx.tasm.c j = jVar2.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxBaseInputView.this.getSign(), "input");
                cVar.a("value", String.valueOf(a3.getText()));
                cVar.a("cursor", Integer.valueOf(a3.getSelectionEnd()));
                cVar.a("textLength", Integer.valueOf(String.valueOf(a3.getText()).length()));
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.xelement.input.LynxInputFilter
        public LynxInputFilter a(int i) {
            this.b = i;
            return (LynxInputFilter) ZeusTransformUtils.preCheckCast(this, LynxInputFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ies.xelement.input.LynxInputFilter
        public LynxInputFilter a(String str) {
            l.d(str, "pattern");
            this.c = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return (LynxInputFilter) ZeusTransformUtils.preCheckCast(this, LynxInputFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J*\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016J*\u0010\r\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/input/LynxBaseInputView$createView$2$1", "Landroid/text/TextWatcher;", "mTextLengthAfterChanged", "", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "count", "after", "onTextChanged", "before", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements TextWatcher {
        private int b;

        b() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = charSequence != null ? charSequence.length() - (count - after) : after - count;
            if (LynxBaseInputView.this.g && this.b == 0) {
                LynxBaseInputView lynxBaseInputView = LynxBaseInputView.this;
                lynxBaseInputView.e(lynxBaseInputView.f);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            Editable editable = (Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (LynxBaseInputView.this.getK() && !LynxBaseInputView.this.getP() && editable != null) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxBaseInputView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                com.lynx.tasm.c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxBaseInputView.this.getSign(), "input");
                cVar.a("value", editable.toString());
                cVar.a("cursor", Integer.valueOf(LynxBaseInputView.a(LynxBaseInputView.this).getSelectionEnd()));
                cVar.a("textLength", Integer.valueOf(editable.toString().length()));
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (LynxBaseInputView.this.getP()) {
                LynxBaseInputView.this.b(false);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (LynxBaseInputView.this.g && this.b > 0 && before == 0) {
                LynxBaseInputView lynxBaseInputView = LynxBaseInputView.this;
                lynxBaseInputView.e(lynxBaseInputView.h);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "hasFocus", "", "onFocusChange", "com/bytedance/ies/xelement/input/LynxBaseInputView$createView$2$2"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements View.OnFocusChangeListener {
        final /* synthetic */ LynxEditText a;
        final /* synthetic */ LynxBaseInputView b;

        c(LynxEditText lynxEditText, LynxBaseInputView lynxBaseInputView) {
            this.a = lynxEditText;
            this.b = lynxBaseInputView;
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (z) {
                if (this.b.getL()) {
                    j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(jVar, "lynxContext");
                    com.lynx.tasm.c j = jVar.j();
                    com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(this.b.getSign(), "focus");
                    Editable text = this.a.getText();
                    cVar.a("value", text != null ? text.toString() : null);
                    j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                if (this.b.getD().b()) {
                    this.b.getD().c();
                    return;
                }
                return;
            }
            if (this.b.getM()) {
                j jVar2 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar2, "lynxContext");
                com.lynx.tasm.c j2 = jVar2.j();
                com.lynx.tasm.b.c cVar2 = new com.lynx.tasm.b.c(this.b.getSign(), "blur");
                Editable text2 = this.a.getText();
                cVar2.a("value", text2 != null ? text2.toString() : null);
                j2.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar2, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", Api.KEY_V1, "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            l.b(motionEvent, Api.KEY_V1);
            int action = motionEvent.getAction();
            if (action == 0) {
                l.b(view, "view");
                view.getParent().requestDisallowInterceptTouchEvent(true);
                LynxBaseInputView.this.q = motionEvent.getX();
                LynxBaseInputView.this.r = motionEvent.getY();
                LynxBaseInputView.this.s = view.getScrollY();
            } else if (action == 1) {
                l.b(view, "view");
                view.getParent().requestDisallowInterceptTouchEvent(false);
                LynxBaseInputView.this.q = 0.0f;
                LynxBaseInputView.this.r = 0.0f;
                LynxBaseInputView.this.t = Math.abs(view.getScrollY() - LynxBaseInputView.this.s) > 10;
            } else if (action != 2) {
                if (action == 3) {
                    l.b(view, "view");
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                    LynxBaseInputView.this.q = 0.0f;
                    LynxBaseInputView.this.r = 0.0f;
                    LynxBaseInputView.this.t = Math.abs(view.getScrollY() - LynxBaseInputView.this.s) > 10;
                }
            } else if ((!LynxBaseInputView.a(LynxBaseInputView.this).canScrollVertically(1) && motionEvent.getY() < LynxBaseInputView.this.r) || (!LynxBaseInputView.a(LynxBaseInputView.this).canScrollVertically(-1) && motionEvent.getY() > LynxBaseInputView.this.r)) {
                l.b(view, "view");
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        this.D.a();
        super.destroy();
    }

    @LynxProp(name = "adjust-mode")
    public final void setAdjustMode(String value) {
        if (value == null) {
            value = "end";
        }
        this.D.a(value);
    }

    @LynxProp(defaultBoolean = true, name = "auto-fit")
    public final void setAutoFit(boolean isAutoFit) {
        this.D.a(isAutoFit);
    }

    @LynxProp(name = "bottom-inset")
    public final void setBottomInset(String value) {
        if (value == null) {
            value = "0px";
        }
        this.D.b(value);
    }

    @LynxProp(defaultBoolean = true, name = "smart-scroll")
    public final void setSmartScroll(boolean isSmartScroll) {
        this.D.b(isSmartScroll);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(defaultInt = 3, name = "direction")
    public void setLynxDirection(int direction) {
        this.mLynxDirection = direction;
        if (Build.VERSION.SDK_INT >= 17) {
            int i2 = this.mLynxDirection;
            if (i2 == 0) {
                LynxEditText lynxEditText = this.b;
                if (lynxEditText == null) {
                    l.c("mEditText");
                }
                lynxEditText.setTextDirection(5);
                return;
            }
            if (i2 == 2) {
                LynxEditText lynxEditText2 = this.b;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                lynxEditText2.setTextDirection(4);
                return;
            }
            if (i2 != 3) {
                return;
            }
            LynxEditText lynxEditText3 = this.b;
            if (lynxEditText3 == null) {
                l.c("mEditText");
            }
            lynxEditText3.setTextDirection(3);
            return;
        }
        Log.w("LynxBaseInputView", "This version of Android does not support direction");
    }

    @LynxProp(defaultInt = -16777216, name = "color")
    public final void setFontColor(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "color");
        ReadableType type = aVar2.getType();
        if (type != null) {
            int i2 = com.bytedance.ies.xelement.input.b.a[type.ordinal()];
            if (i2 == 1) {
                LynxEditText lynxEditText = this.b;
                if (lynxEditText == null) {
                    l.c("mEditText");
                }
                lynxEditText.setTextColor(aVar2.d());
                return;
            }
            if (i2 == 2) {
                LynxEditText lynxEditText2 = this.b;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                lynxEditText2.setTextColor(ColorUtils.a(aVar2.f()));
                return;
            }
        }
        Log.w("LynxBaseInputView", "Not supported color type: " + aVar2.getType().name());
    }

    @LynxProp(name = "caret-color")
    public final void setCursorColor(String color) {
        if (color == null) {
            return;
        }
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        a((TextView) ZeusTransformUtils.preCheckCast(lynxEditText, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ColorUtils.a(color));
        if (l.a(color, "transparent")) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mTextSelectHandleRes");
                l.b(declaredField, "fTextSelectHandleRes");
                declaredField.setAccessible(true);
                LynxEditText lynxEditText2 = this.b;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                declaredField.setInt(lynxEditText2, R.color.transparent);
            } catch (Throwable unused) {
                Log.w("LynxBaseInputView", "Failed to set transparent text select handle");
            }
        }
    }

    @LynxProp(defaultBoolean = true, name = "fullscreen-mode")
    public final void setKeyBoardFullscreenMode(boolean isFullscreenMode) {
        if (!isFullscreenMode) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            LynxEditText lynxEditText2 = this.b;
            if (lynxEditText2 == null) {
                l.c("mEditText");
            }
            lynxEditText.setImeOptions(lynxEditText2.getImeOptions() | 33554432 | 268435456);
            return;
        }
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        lynxEditText3.setImeOptions(1);
    }

    @LynxProp(name = "font-size")
    public final void setFontTextSize(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            lynxEditText.setTextSize(0, com.lynx.tasm.utils.l.a("14px", 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        ReadableType type = aVar2.getType();
        if (type == null) {
            return;
        }
        int i2 = com.bytedance.ies.xelement.input.b.b[type.ordinal()];
        if (i2 == 1) {
            LynxEditText lynxEditText2 = this.b;
            if (lynxEditText2 == null) {
                l.c("mEditText");
            }
            lynxEditText2.setTextSize(0, (float) aVar2.c());
            return;
        }
        if (i2 != 2) {
            return;
        }
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        lynxEditText3.setTextSize(0, com.lynx.tasm.utils.l.a(aVar2.f(), 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @LynxProp(name = "value")
    public final void setInputValue(String value) {
        if (value == null) {
            value = "";
        }
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (l.a(value, String.valueOf(lynxEditText.getText()))) {
            return;
        }
        a(value, null, null);
    }

    @LynxProp(defaultBoolean = false, name = "disabled")
    public final void setDisable(boolean disabled) {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.setEnabled(!disabled);
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        lynxEditText2.setFocusable(!disabled);
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        lynxEditText3.setFocusableInTouchMode(!disabled);
    }

    @LynxProp(name = "maxlength")
    public final void setMaxLength(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            this.c = IDegradeManager.BUSINESS_BASIC_PULL;
        } else {
            ReadableType type = aVar2.getType();
            if (type != null) {
                int i2 = com.bytedance.ies.xelement.input.b.c[type.ordinal()];
                if (i2 == 1) {
                    String f2 = aVar2.f();
                    l.b(f2, "maxLength.asString()");
                    this.c = Integer.parseInt(f2);
                } else if (i2 == 2 || i2 == 3 || i2 == 4) {
                    this.c = aVar2.d();
                }
            }
            Log.w("LynxBaseInputView", "Not supported length type: " + aVar2.getType().name());
        }
        if (this.c < 0) {
            this.c = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        }
        LynxInputFilter lynxInputFilter = this.y;
        if (lynxInputFilter != null) {
            lynxInputFilter.a(this.c);
        }
    }

    @LynxProp(name = "type")
    public final void setInputType(String value) {
        if (value == null) {
            value = FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL;
        }
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        a((EditText) ZeusTransformUtils.preCheckCast(lynxEditText, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), value);
    }

    @LynxProp(defaultBoolean = false, name = "focus")
    public final void setFocus(boolean isFocused) {
        if (!s() && isFocused) {
            this.F = true;
            return;
        }
        this.i = isFocused;
        if (isFocused) {
            q();
            if (this.z) {
                x();
                return;
            } else {
                w();
                return;
            }
        }
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (lynxEditText.isFocused()) {
            r();
            if (this.z) {
                return;
            }
            x();
        }
    }

    @LynxProp(name = "placeholder-style")
    public final void setPlaceHolderStyle(ReadableMap map) {
        com.lynx.react.bridge.a dynamic;
        com.lynx.react.bridge.a dynamic2;
        com.lynx.react.bridge.a dynamic3;
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(map, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey("color") && (dynamic3 = readableMap.getDynamic("color")) != null) {
            setPlaceholderColor(dynamic3);
        }
        if (readableMap.hasKey("font-size") && (dynamic2 = readableMap.getDynamic("font-size")) != null) {
            setPlaceholderTextSize(dynamic2);
        }
        if (!readableMap.hasKey("font-weight") || (dynamic = readableMap.getDynamic("font-weight")) == null) {
            return;
        }
        setPlaceholderTextWeight(dynamic);
    }

    @LynxProp(name = "placeholder-color")
    public final void setPlaceholderColor(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            lynxEditText.setHintTextColor(0);
            return;
        }
        ReadableType type = aVar2.getType();
        if (type != null) {
            int i2 = com.bytedance.ies.xelement.input.b.d[type.ordinal()];
            if (i2 == 1 || i2 == 2) {
                LynxEditText lynxEditText2 = this.b;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                lynxEditText2.setHintTextColor(aVar2.d());
                return;
            }
            if (i2 == 3) {
                a(aVar2.f());
                return;
            }
        }
        Log.w("LynxBaseInputView", "Not supported color type: " + aVar2.getType().name());
    }

    @LynxProp(name = "placeholder-font-size")
    public final void setPlaceholderTextSize(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            this.e = Integer.valueOf((int) com.lynx.tasm.utils.l.a("14px", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            ReadableType type = aVar2.getType();
            if (type != null) {
                int i2 = com.bytedance.ies.xelement.input.b.e[type.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    this.e = Integer.valueOf(aVar2.d());
                } else if (i2 == 3) {
                    this.e = Integer.valueOf((int) aVar2.c());
                } else if (i2 == 4) {
                    this.e = Integer.valueOf((int) com.lynx.tasm.utils.l.a(aVar2.f(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
                }
            }
            Log.w("LynxBaseInputView", "Not supported placeholder-font-size type: " + aVar2.getType().name());
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    @com.lynx.tasm.behavior.LynxProp(name = "placeholder-font-weight")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPlaceholderTextWeight(com.lynx.react.bridge.a r6) {
        /*
            r5 = this;
            java.lang.Class<com.lynx.react.bridge.a> r0 = com.lynx.react.bridge.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.lynx.react.bridge.a r6 = (com.lynx.react.bridge.a) r6
            if (r6 != 0) goto L10
            r6 = 0
            r5.g = r6
            return
        L10:
            com.lynx.react.bridge.ReadableType r0 = r6.getType()
            r1 = 1
            if (r0 != 0) goto L18
            goto L2f
        L18:
            int[] r2 = com.bytedance.ies.xelement.input.b.f
            int r0 = r0.ordinal()
            r0 = r2[r0]
            r2 = 700(0x2bc, float:9.81E-43)
            r3 = 400(0x190, float:5.6E-43)
            if (r0 == r1) goto L6c
            r4 = 2
            if (r0 == r4) goto L6c
            r4 = 3
            if (r0 == r4) goto L6c
            r4 = 4
            if (r0 == r4) goto L4e
        L2f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Not supported placeholder-font-weight type: "
            r0.append(r2)
            com.lynx.react.bridge.ReadableType r6 = r6.getType()
            java.lang.String r6 = r6.name()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "LynxBaseInputView"
            android.util.Log.w(r0, r6)
            goto L80
        L4e:
            java.lang.String r0 = r6.f()
            java.lang.String r4 = "bold"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L5d
            r5.f = r2
            goto L80
        L5d:
            java.lang.String r6 = r6.f()
            java.lang.String r0 = "normal"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L80
            r5.f = r3
            goto L80
        L6c:
            int r0 = r6.d()
            if (r0 == 0) goto L7c
            if (r0 == r1) goto L7e
            int r6 = r6.d()
            int r6 = r6 - r1
            int r2 = r6 * 100
            goto L7e
        L7c:
            r2 = 400(0x190, float:5.6E-43)
        L7e:
            r5.f = r2
        L80:
            r5.g = r1
            r5.p()
            com.bytedance.ies.xelement.input.c r6 = r5.b
            if (r6 != 0) goto L8e
            java.lang.String r0 = "mEditText"
            kotlin.jvm.internal.l.c(r0)
        L8e:
            android.text.Editable r6 = r6.getText()
            if (r6 == 0) goto L9f
            int r6 = r6.length()
            if (r6 != 0) goto L9f
            int r6 = r5.f
            r5.e(r6)
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.setPlaceholderTextWeight(com.lynx.react.bridge.a):void");
    }

    @LynxProp(name = "placeholder")
    public final void setPlaceholder(String value) {
        if (value == null) {
            value = "";
        }
        this.d = value;
        p();
    }

    @LynxProp(name = "confirm-type")
    public final void setConfirmType(String value) {
        if (value == null) {
            value = "done";
        }
        switch (value.hashCode()) {
            case -906336856:
                if (value.equals("search")) {
                    LynxEditText lynxEditText = this.b;
                    if (lynxEditText == null) {
                        l.c("mEditText");
                    }
                    lynxEditText.setImeOptions(3);
                    return;
                }
                return;
            case 3304:
                if (value.equals("go")) {
                    LynxEditText lynxEditText2 = this.b;
                    if (lynxEditText2 == null) {
                        l.c("mEditText");
                    }
                    lynxEditText2.setImeOptions(2);
                    return;
                }
                return;
            case 3089282:
                if (value.equals("done")) {
                    LynxEditText lynxEditText3 = this.b;
                    if (lynxEditText3 == null) {
                        l.c("mEditText");
                    }
                    lynxEditText3.setImeOptions(6);
                    return;
                }
                return;
            case 3377907:
                if (value.equals("next")) {
                    LynxEditText lynxEditText4 = this.b;
                    if (lynxEditText4 == null) {
                        l.c("mEditText");
                    }
                    lynxEditText4.setImeOptions(5);
                    return;
                }
                return;
            case 3526536:
                if (value.equals("send")) {
                    LynxEditText lynxEditText5 = this.b;
                    if (lynxEditText5 == null) {
                        l.c("mEditText");
                    }
                    lynxEditText5.setImeOptions(4);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @LynxProp(defaultInt = 0, name = "text-align")
    public final void setTextAlign(int align) {
        int d2 = d(align);
        if (align == 0) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            lynxEditText.setGravity(d2 | 3);
            return;
        }
        if (align == 1) {
            LynxEditText lynxEditText2 = this.b;
            if (lynxEditText2 == null) {
                l.c("mEditText");
            }
            lynxEditText2.setGravity(d2 | 17);
            return;
        }
        if (align != 2) {
            return;
        }
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        lynxEditText3.setGravity(d2 | 5);
    }

    @LynxProp(defaultBoolean = true, name = "show-soft-input-onfocus")
    public final void setShowSoftInputOnFocus(boolean isShowSoftInputOnFocus) {
        Method method = (Method) ZeusTransformUtils.preCheckCast((Object) null, Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            method = LynxEditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
        } catch (Exception unused) {
        }
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "lynxContext");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(context, Activity.class)) {
            if (!isShowSoftInputOnFocus) {
                this.z = true;
                Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(window, "context.window");
                this.C = window.getAttributes().softInputMode & 15;
                Window window2 = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(window2, "context.window");
                ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).setSoftInputMode((window2.getAttributes().softInputMode ^ 15) | 3);
                if (method != null) {
                    LynxEditText lynxEditText = this.b;
                    if (lynxEditText == null) {
                        l.c("mEditText");
                    }
                    method.invoke(lynxEditText, false);
                    return;
                }
                return;
            }
            this.z = false;
            Window window3 = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(window3, "context.window");
            ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).setSoftInputMode((window3.getAttributes().softInputMode ^ 15) | this.C);
            if (method != null) {
                LynxEditText lynxEditText2 = this.b;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                method.invoke(lynxEditText2, true);
            }
        }
    }

    @LynxProp(defaultFloat = 0.0f, name = "letter-spacing")
    public final void setLetterSpacing(float value) {
        if (Build.VERSION.SDK_INT >= 21) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            if (lynxEditText.getTextSize() != 0.0f) {
                LynxEditText lynxEditText2 = this.b;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                LynxEditText lynxEditText3 = this.b;
                if (lynxEditText3 == null) {
                    l.c("mEditText");
                }
                lynxEditText2.setLetterSpacing(value / lynxEditText3.getTextSize());
                return;
            }
            Log.w("LynxBaseInputView", "Input's textSize is 0f.");
            return;
        }
        Log.w("LynxBaseInputView", "This version of Android does not support letter-spacing.");
    }

    @LynxProp(defaultBoolean = false, name = "enableAutoFill")
    public final void setIsAutoFillEnabled(boolean isAutoFillEnabled) {
        this.E = isAutoFillEnabled;
        if (Build.VERSION.SDK_INT >= 26) {
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(jVar, "lynxContext");
            if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class)) {
                if (this.E) {
                    j jVar2 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(jVar2, "lynxContext");
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar2.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (context == null) {
                        throw new u("null cannot be cast to non-null type android.app.Activity");
                    }
                    Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.b(window, "(lynxContext.baseContext as Activity).window");
                    View decorView = window.getDecorView();
                    l.b(decorView, "(lynxContext.baseContext…ctivity).window.decorView");
                    decorView.setImportantForAutofill(1);
                    return;
                }
                j jVar3 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar3, "lynxContext");
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar3.getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (context2 == null) {
                    throw new u("null cannot be cast to non-null type android.app.Activity");
                }
                Window window2 = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(window2, "(lynxContext.baseContext as Activity).window");
                View decorView2 = window2.getDecorView();
                l.b(decorView2, "(lynxContext.baseContext…ctivity).window.decorView");
                decorView2.setImportantForAutofill(8);
            }
        }
    }

    @LynxProp(defaultBoolean = false, name = "readonly")
    public final void setIsReadOnly(boolean isReadOnly) {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.setFocusable(!isReadOnly);
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        lynxEditText2.setFocusableInTouchMode(!isReadOnly);
    }

    @LynxProp(defaultInt = 0, name = "font-weight")
    public final void setFontWeight(int fontWeightNumberic) {
        this.h = fontWeightNumberic != 0 ? fontWeightNumberic != 1 ? (fontWeightNumberic - 1) * 100 : 700 : 400;
        if (this.g) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            Editable text = lynxEditText.getText();
            if (text != null && text.length() == 0) {
                e(this.f);
                return;
            }
        }
        e(this.h);
    }

    @LynxProp(defaultBoolean = false, name = "compat-number-type")
    public final void setCompatNumberType(boolean compatNumberType) {
        this.G = compatNumberType;
        u();
    }

    @LynxProp(name = "font-family")
    public final void setFontFamily(String value) {
        if (value == null) {
            return;
        }
        Typeface a2 = z.a((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), value, 0);
        if (a2 == null) {
            Log.i("LynxBaseInputView", "font-face is not found in TypafaceCache");
            Typeface a3 = com.lynx.tasm.c.c.a().a((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), value, 0, (z.b) ZeusTransformUtils.preCheckCast(new h(), z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a3 == null) {
                Log.i("LynxBaseInputView", "font-face is not loaded");
                return;
            }
            a2 = a3;
        }
        Typeface create = Typeface.create(a2, 0);
        l.b(create, "Typeface.create(typeFace, Typeface.NORMAL)");
        a(create);
    }

    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "typeface", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "style", "", "onTypefaceUpdate"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h implements z.b {
        h() {
        }

        @Override // com.lynx.tasm.behavior.shadow.text.z.b
        public final void a(Typeface typeface, int i) {
            Log.i("LynxBaseInputView", "font-face is loaded successfully");
            LynxBaseInputView lynxBaseInputView = LynxBaseInputView.this;
            Typeface create = Typeface.create(typeface, i);
            l.b(create, "Typeface.create(typeface, style)");
            lynxBaseInputView.a(create);
        }
    }

    @LynxProp(defaultBoolean = false, name = "auto-fill")
    public final void setAutoFill(boolean enableAutoFill) {
        if (Build.VERSION.SDK_INT < 26) {
            Log.w("LynxBaseInputView", "auto fill require android version above 8");
            return;
        }
        if (!enableAutoFill) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            lynxEditText.setImportantForAutofill(2);
            return;
        }
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        lynxEditText2.setImportantForAutofill(1);
    }

    @LynxProp(defaultBoolean = false, name = "keyboard-hide-blur")
    public final void setBlurKeyboardHide(boolean hideKeyboard) {
        this.A = hideKeyboard;
    }

    @LynxUIMethod
    public final void setValue(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            if (callback2 != null) {
                callback2.invoke(4, "Param is not a map.");
            }
        } else {
            String string = readableMap.hasKey("value") ? readableMap.getString("value") : "";
            Integer valueOf = readableMap.hasKey("index") ? Integer.valueOf(readableMap.getInt("index")) : null;
            l.b(string, FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL);
            a(string, valueOf, callback2);
        }
    }

    @LynxUIMethod
    public final void addText(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            return;
        }
        String string = readableMap.getString(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        LynxInputConnectionWrapper a2 = lynxEditText.a();
        if (a2 != null) {
            a2.finishComposingText();
        }
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        LynxInputConnectionWrapper a3 = lynxEditText2.a();
        if (a3 != null) {
            a3.commitText((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
        }
        if (callback2 != null) {
            callback2.invoke(0);
        }
    }

    @LynxUIMethod
    public void sendDelEvent(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            return;
        }
        try {
            int i2 = readableMap.getInt("action");
            if (i2 == 0) {
                int i3 = readableMap.getInt("length");
                LynxEditText lynxEditText = this.b;
                if (lynxEditText == null) {
                    l.c("mEditText");
                }
                LynxInputConnectionWrapper a2 = lynxEditText.a();
                if (a2 != null) {
                    a2.deleteSurroundingText(i3, 0);
                }
            } else if (i2 == 1) {
                ((EditText) ZeusTransformUtils.preCheckCast(this.mView, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dispatchKeyEvent(new KeyEvent(0, 67));
            }
            if (callback2 != null) {
                callback2.invoke(0);
            }
        } catch (Throwable th) {
            if (callback2 != null) {
                callback2.invoke(1, th);
            }
        }
    }

    @LynxUIMethod
    public final void setInputFilter(ReadableMap params) {
        LynxInputFilter lynxInputFilter;
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null || (lynxInputFilter = this.y) == null) {
            return;
        }
        String string = readableMap.getString("pattern");
        l.b(string, "params.getString(\"pattern\")");
        lynxInputFilter.a(string);
    }

    @LynxUIMethod
    public final void controlKeyBoard(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            return;
        }
        int i2 = readableMap.getInt("action");
        int length = g.values().length;
        if (i2 < 0 || length <= i2) {
            if (callback2 != null) {
                callback2.invoke(4);
                return;
            }
            return;
        }
        q();
        if (i2 == g.SHOW.ordinal()) {
            w();
        } else if (i2 == g.HIDE.ordinal()) {
            x();
        } else if (i2 != g.KEEP.ordinal() && i2 == g.BLUR.ordinal()) {
            r();
            x();
        }
        if (callback2 != null) {
            callback2.invoke(0);
        }
    }

    @LynxUIMethod
    public final void setSelectionRange(ReadableMap params, Callback callback) {
        int i2;
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            if (callback2 != null) {
                callback2.invoke(4, "Param is not a map.");
                return;
            }
            return;
        }
        int i3 = readableMap.hasKey("selectionStart") ? readableMap.getInt("selectionStart") : -1;
        int i4 = readableMap.hasKey("selectionEnd") ? readableMap.getInt("selectionEnd") : -1;
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (lynxEditText.getText() != null) {
            LynxEditText lynxEditText2 = this.b;
            if (lynxEditText2 == null) {
                l.c("mEditText");
            }
            Editable text = lynxEditText2.getText();
            if (text == null) {
                l.a();
            }
            i2 = text.length();
        } else {
            i2 = -1;
        }
        if (i2 == -1 || i3 > i2 || i4 > i2 || i3 < 0 || i4 < 0) {
            if (callback2 != null) {
                callback2.invoke(4, "Range does not meet expectations.");
                return;
            }
            return;
        }
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        lynxEditText3.setSelection(i3, i4);
        if (callback2 != null) {
            callback2.invoke(0, "Success.");
        }
    }

    @LynxUIMethod
    public final void select(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (lynxEditText.getText() == null) {
            if (callback2 != null) {
                callback2.invoke(1, "Input is not ready.");
                return;
            }
            return;
        }
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        Editable text = lynxEditText3.getText();
        if (text == null) {
            l.a();
        }
        lynxEditText2.setSelection(0, text.length());
        if (callback2 != null) {
            callback2.invoke(0, "Success.");
        }
    }

    @LynxUIMethod
    public final void focus(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        setFocus(true);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (lynxEditText.isFocused()) {
            if (callback2 != null) {
                callback2.invoke(0, "Success to focus.");
            }
        } else if (callback2 != null) {
            callback2.invoke(1, "Fail to focus.");
        }
    }

    @LynxUIMethod
    public final void blur(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (!lynxEditText.isFocused()) {
            if (callback2 != null) {
                callback2.invoke(1, "Target is not focused now.");
                return;
            }
            return;
        }
        setFocus(false);
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        if (lynxEditText2.isFocused()) {
            if (callback2 != null) {
                callback2.invoke(1, "Fail to blur.");
            }
        } else if (callback2 != null) {
            callback2.invoke(0, "Success to blur.");
        }
    }

    @LynxUIMethod
    public final void getSelection(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (!lynxEditText.isFocused()) {
            if (callback2 != null) {
                callback2.invoke(1, "Target is not focused now.");
                return;
            }
            return;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        javaOnlyMap.putInt("selectionStart", lynxEditText2.getSelectionStart());
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        javaOnlyMap.putInt("selectionEnd", lynxEditText3.getSelectionEnd());
        if (callback2 != null) {
            callback2.invoke(0, javaOnlyMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> p0) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(p0, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        if (map != null) {
            this.m = map.containsKey("blur");
            this.n = map.containsKey("confirm");
            this.l = map.containsKey("focus");
            this.k = map.containsKey("input");
            this.o = map.containsKey("length");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0057 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:20:0x0012, B:8:0x0025, B:10:0x0057, B:12:0x0061, B:15:0x006e, B:18:0x0021), top: B:19:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0021 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:20:0x0012, B:8:0x0025, B:10:0x0057, B:12:0x0061, B:15:0x006e, B:18:0x0021), top: B:19:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(android.widget.TextView r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com.byted.broadcast.lite"
            r1 = 1
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.String r3 = "mEditor"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.Throwable -> Lf
            r2.setAccessible(r1)     // Catch: java.lang.Throwable -> Lf
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L1b
            java.lang.Object r3 = r2.get(r7)     // Catch: java.lang.Throwable -> L19
            if (r3 == 0) goto L1b
            goto L1c
        L19:
            r7 = move-exception
            goto L84
        L1b:
            r3 = r7
        L1c:
            if (r2 != 0) goto L21
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            goto L25
        L21:
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Throwable -> L19
        L25:
            java.lang.Class<android.widget.TextView> r4 = android.widget.TextView.class
            java.lang.String r5 = "mCursorDrawableRes"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r5)     // Catch: java.lang.Throwable -> L19
            r4.setAccessible(r1)     // Catch: java.lang.Throwable -> L19
            int r7 = r4.getInt(r7)     // Catch: java.lang.Throwable -> L19
            com.lynx.tasm.behavior.j r4 = r6.getLynxContext()     // Catch: java.lang.Throwable -> L19
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r0)     // Catch: java.lang.Throwable -> L19
            java.lang.Class<com.lynx.tasm.behavior.j> r5 = com.lynx.tasm.behavior.j.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Throwable -> L19
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4     // Catch: java.lang.Throwable -> L19
            java.lang.String r5 = "lynxContext"
            kotlin.jvm.internal.l.b(r4, r5)     // Catch: java.lang.Throwable -> L19
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r0)     // Catch: java.lang.Throwable -> L19
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L19
            android.graphics.drawable.Drawable r7 = r6.a(r0, r7)     // Catch: java.lang.Throwable -> L19
            if (r7 == 0) goto L83
            android.graphics.drawable.Drawable r7 = r6.a(r7, r8)     // Catch: java.lang.Throwable -> L19
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L19
            r0 = 28
            if (r8 < r0) goto L6e
            java.lang.String r8 = "mDrawableForCursor"
            java.lang.reflect.Field r8 = r2.getDeclaredField(r8)     // Catch: java.lang.Throwable -> L19
            r8.setAccessible(r1)     // Catch: java.lang.Throwable -> L19
            r8.set(r3, r7)     // Catch: java.lang.Throwable -> L19
            goto L87
        L6e:
            java.lang.String r8 = "mCursorDrawable"
            java.lang.reflect.Field r8 = r2.getDeclaredField(r8)     // Catch: java.lang.Throwable -> L19
            r8.setAccessible(r1)     // Catch: java.lang.Throwable -> L19
            r0 = 2
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r0]     // Catch: java.lang.Throwable -> L19
            r2 = 0
            r0[r2] = r7     // Catch: java.lang.Throwable -> L19
            r0[r1] = r7     // Catch: java.lang.Throwable -> L19
            r8.set(r3, r0)     // Catch: java.lang.Throwable -> L19
            goto L87
        L83:
            return
        L84:
            r7.printStackTrace()
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.a(android.widget.TextView, int):void");
    }

    private final Drawable a(Context context, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 21) {
            return context2.getDrawable(i2);
        }
        return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDrawable(i2);
    }

    private final Drawable a(Drawable drawable, int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i2);
        } else {
            drawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return drawable;
    }

    private final void a(String str) {
        if (str != null) {
            int a2 = ColorUtils.a(str);
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            lynxEditText.setHintTextColor(a2);
        }
    }

    public void p() {
        String str = this.d;
        if (str != null) {
            if (this.e == null) {
                LynxEditText lynxEditText = this.b;
                if (lynxEditText == null) {
                    l.c("mEditText");
                }
                lynxEditText.setHint((CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Integer num = this.e;
            if (num != null) {
                spannableString.setSpan(new AbsoluteSizeSpan(num.intValue(), false), 0, spannableString.length(), 33);
                LynxEditText lynxEditText2 = this.b;
                if (lynxEditText2 == null) {
                    l.c("mEditText");
                }
                lynxEditText2.setHint((CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
    }

    public final void q() {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.requestFocus();
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "lynxContext");
        jVar.h().b((LynxBaseUI) ZeusTransformUtils.preCheckCast(this, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void r() {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.clearFocus();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.a.a
    public boolean isFocusable() {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        return lynxEditText.isFocusable();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.a.a
    public void onFocusChanged(boolean hasFocus, boolean isFocusTransition) {
        if (!isFocusTransition || this.z) {
            if (hasFocus && !this.t) {
                setFocus(true);
            } else {
                setFocus(false);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.setPadding(this.mBorderLeftWidth + this.mPaddingLeft, this.mBorderTopWidth + this.mPaddingTop, this.mBorderRightWidth + this.mPaddingRight, this.mBorderBottomWidth + this.mPaddingBottom);
        if (s() && this.F) {
            setFocus(true);
            this.F = false;
        }
    }

    public final boolean s() {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        int bottom = lynxEditText.getBottom();
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        if (bottom > lynxEditText2.getTop()) {
            LynxEditText lynxEditText3 = this.b;
            if (lynxEditText3 == null) {
                l.c("mEditText");
            }
            int right = lynxEditText3.getRight();
            LynxEditText lynxEditText4 = this.b;
            if (lynxEditText4 == null) {
                l.c("mEditText");
            }
            if (right > lynxEditText4.getLeft()) {
                return true;
            }
        }
        return false;
    }

    public final LynxEditText t() {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        return lynxEditText;
    }

    private final void a(String str, Integer num, Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        if (lynxEditText.getText() == null) {
            if (callback2 != null) {
                callback2.invoke(1, "Input is not ready.");
                return;
            }
            return;
        }
        this.p = true;
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        Editable text = lynxEditText2.getText();
        if (text == null) {
            l.a();
        }
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        Editable text2 = lynxEditText3.getText();
        if (text2 == null) {
            l.a();
        }
        text.replace(0, text2.length(), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.p = false;
        if (num != null && num.intValue() >= 0) {
            int intValue = num.intValue();
            LynxEditText lynxEditText4 = this.b;
            if (lynxEditText4 == null) {
                l.c("mEditText");
            }
            Editable text3 = lynxEditText4.getText();
            if (text3 == null) {
                l.a();
            }
            if (intValue <= text3.length()) {
                LynxEditText lynxEditText5 = this.b;
                if (lynxEditText5 == null) {
                    l.c("mEditText");
                }
                lynxEditText5.setSelection(num.intValue());
            }
        }
        if (callback2 != null) {
            callback2.invoke(0, "Success.");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getOverflow() {
        if (Build.VERSION.SDK_INT <= 20) {
            return 3;
        }
        return super.getOverflow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(int i2) {
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            LynxEditText lynxEditText = this.b;
            if (lynxEditText == null) {
                l.c("mEditText");
            }
            TextPaint paint = lynxEditText.getPaint();
            l.b(paint, "textPaint");
            paint.setTypeface(Typeface.create(paint.getTypeface(), i2, false));
            return;
        }
        if (i2 != 100 && i2 != 200 && i2 != 300 && i2 != 400 && (i2 == 500 || i2 == 600 || i2 == 700 || i2 == 800 || i2 == 900)) {
            i3 = 1;
        }
        LynxEditText lynxEditText2 = this.b;
        if (lynxEditText2 == null) {
            l.c("mEditText");
        }
        LynxEditText lynxEditText3 = this.b;
        if (lynxEditText3 == null) {
            l.c("mEditText");
        }
        lynxEditText2.setTypeface(Typeface.create(lynxEditText3.getTypeface(), i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000*\u0001\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ies/xelement/input/LynxBaseInputView$showSoftInputRetryRunnable;", "Ljava/lang/Runnable;", "maxRetryTimes", "", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "runnableView", "Lcom/bytedance/ies/xelement/input/LynxBaseInputView;", "(ILcom/lynx/tasm/behavior/LynxContext;Lcom/bytedance/ies/xelement/input/LynxBaseInputView;)V", "mImmResultReceiver", "com/bytedance/ies/xelement/input/LynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1", "Lcom/bytedance/ies/xelement/input/LynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1;", "retryCounter", "run", "", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements Runnable {
        private int a;
        private final a b;
        private int c;
        private final j d;
        private final LynxBaseInputView e;

        public i(int i, j jVar, LynxBaseInputView lynxBaseInputView) {
            j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(jVar2, "context");
            l.d(lynxBaseInputView, "runnableView");
            this.c = i;
            this.d = jVar2;
            this.e = lynxBaseInputView;
            this.b = new a(null);
        }

        /* compiled from: LynxBaseInputView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"com/bytedance/ies/xelement/input/LynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1", "Landroid/os/ResultReceiver;", "onReceiveResult", "", "resultCode", "", "resultData", "Landroid/os/Bundle;", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a extends ResultReceiver {
            a(Handler handler) {
                super(handler);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) {
                if (resultCode == 0) {
                    Log.i("LynxBaseInputView", "input call keyboard with RESULT_UNCHANGED_SHOWN");
                    return;
                }
                if (resultCode == 1) {
                    Log.i("LynxBaseInputView", "input call keyboard with RESULT_UNCHANGED_HIDDEN");
                } else if (resultCode == 2) {
                    Log.i("LynxBaseInputView", "input call keyboard with RESULT_SHOWN");
                } else {
                    if (resultCode != 3) {
                        return;
                    }
                    Log.i("LynxBaseInputView", "input call keyboard with RESULT_HIDDEN");
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            Object systemService = this.d.getSystemService("input_method");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            if (!((InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showSoftInput(this.e.getView(), 1, (ResultReceiver) ZeusTransformUtils.preCheckCast(this.b, ResultReceiver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (i = this.a) < this.c) {
                this.a = i + 1;
                ((EditText) ZeusTransformUtils.preCheckCast(this.e.getView(), EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).post((Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                this.a = 0;
            }
        }
    }

    private final void w() {
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(jVar, "lynxContext");
        i iVar = new i(3, jVar, this);
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.post((Runnable) ZeusTransformUtils.preCheckCast(iVar, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void x() {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.post((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxBaseInputView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object systemService = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxBaseInputView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("input_method");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            ((InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hideSoftInputFromWindow(LynxBaseInputView.a(LynxBaseInputView.this).getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Typeface typeface) {
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.setTypeface(typeface);
    }

    public final void v() {
        Rect f2 = this.D.getF();
        boolean z = ((double) (f2.bottom - f2.top)) / ((double) this.D.getG()) < 0.8d;
        if (!this.A || z) {
            return;
        }
        LynxEditText lynxEditText = this.b;
        if (lynxEditText == null) {
            l.c("mEditText");
        }
        lynxEditText.clearFocus();
    }
}
