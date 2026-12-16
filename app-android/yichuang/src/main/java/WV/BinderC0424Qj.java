package WV;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class BinderC0424Qj extends Binder implements InterfaceC2273yt {
    public static final /* synthetic */ int j = 0;
    public EditorInfo a;
    public int b;
    public int c;
    public String d;
    public Rect e;
    public Point f;
    public C1508mv g;
    public C0554Vj h;
    public final HandlerC0398Pj i;

    public BinderC0424Qj() {
        attachInterface(this, "android.widget.directwriting.IDirectWritingServiceCallback");
        this.i = new HandlerC0398Pj(this, Looper.getMainLooper());
    }

    public final org.chromium.gfx.mojom.Rect n(float[] fArr) {
        float f;
        float f2;
        float f3 = fArr[0];
        Rect rect = this.e;
        float f4 = rect.left;
        float f5 = rect.right;
        if (f4 > f5) {
            f = f5;
        } else {
            f = f4;
        }
        if (f4 <= f5) {
            f4 = f5;
        }
        if (f3 < f) {
            f3 = f;
        } else if (f3 > f4) {
            f3 = f4;
        }
        float f6 = fArr[1];
        float f7 = rect.top;
        float f8 = rect.bottom;
        if (f7 > f8) {
            f2 = f8;
        } else {
            f2 = f7;
        }
        if (f7 <= f8) {
            f7 = f8;
        }
        if (f6 < f2) {
            f6 = f2;
        } else if (f6 > f7) {
            f6 = f7;
        }
        float[] fArr2 = {f3, f6};
        org.chromium.gfx.mojom.Rect rect2 = new org.chromium.gfx.mojom.Rect();
        rect2.b = (int) fArr2[0];
        rect2.c = (int) fArr2[1];
        rect2.d = 0;
        rect2.e = 0;
        return rect2;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str;
        int i3;
        C1508mv c1508mv;
        ViewGroup viewGroup;
        InputMethodManager inputMethodManager;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.widget.directwriting.IDirectWritingServiceCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.widget.directwriting.IDirectWritingServiceCallback");
            return true;
        }
        if (i == 1) {
            parcel2.writeNoException();
            parcel2.writeInt(3);
            return true;
        }
        if (i == 2) {
            parcel2.writeNoException();
            return true;
        }
        if (i == 11) {
            parcel.readFloat();
            parcel.readFloat();
            parcel2.writeNoException();
            return true;
        }
        if (i == 12) {
            HandlerC0398Pj handlerC0398Pj = this.i;
            handlerC0398Pj.sendMessage(handlerC0398Pj.obtainMessage(202));
            parcel2.writeNoException();
            return true;
        }
        if (i != 91) {
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            switch (i) {
                case 21:
                    CharSequence charSequence = (CharSequence) AbstractC2209xt.a(parcel, creator);
                    int readInt = parcel.readInt();
                    HandlerC0398Pj handlerC0398Pj2 = this.i;
                    Message obtainMessage = handlerC0398Pj2.obtainMessage(101);
                    obtainMessage.obj = charSequence;
                    obtainMessage.arg1 = readInt;
                    handlerC0398Pj2.sendMessage(obtainMessage);
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.readInt();
                    parcel2.writeNoException();
                    return true;
                default:
                    switch (i) {
                        case 31:
                            int i4 = this.b;
                            parcel2.writeNoException();
                            parcel2.writeInt(i4);
                            return true;
                        case 32:
                            int i5 = this.c;
                            parcel2.writeNoException();
                            parcel2.writeInt(i5);
                            return true;
                        case 33:
                            parcel.readFloat();
                            parcel.readFloat();
                            parcel2.writeNoException();
                            parcel2.writeInt(0);
                            return true;
                        case 34:
                            String str2 = this.d;
                            str = str2 != null ? str2 : "";
                            parcel2.writeNoException();
                            parcel2.writeInt(1);
                            TextUtils.writeToParcel(str, parcel2, 1);
                            return true;
                        case 35:
                            parcel2.writeNoException();
                            parcel2.writeInt(0);
                            return true;
                        default:
                            switch (i) {
                                case 41:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 42:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 43:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 44:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 45:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 46:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 47:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 48:
                                    Rect rect = this.e;
                                    i3 = rect != null ? rect.right : 0;
                                    parcel2.writeNoException();
                                    parcel2.writeInt(i3);
                                    return true;
                                case 49:
                                    Rect rect2 = this.e;
                                    i3 = rect2 != null ? rect2.left : 0;
                                    parcel2.writeNoException();
                                    parcel2.writeInt(i3);
                                    return true;
                                case 50:
                                    Rect rect3 = this.e;
                                    i3 = rect3 != null ? rect3.top : 0;
                                    parcel2.writeNoException();
                                    parcel2.writeInt(i3);
                                    return true;
                                case 51:
                                    Rect rect4 = this.e;
                                    i3 = rect4 != null ? rect4.bottom : 0;
                                    parcel2.writeNoException();
                                    parcel2.writeInt(i3);
                                    return true;
                                case 52:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 53:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                case 54:
                                    parcel2.writeNoException();
                                    parcel2.writeInt(0);
                                    return true;
                                default:
                                    switch (i) {
                                        case 71:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 72:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeFloat(0.0f);
                                            return true;
                                        case 73:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeFloat(0.0f);
                                            return true;
                                        case 74:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 75:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 76:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 77:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 78:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 79:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 80:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 81:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 82:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 83:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 84:
                                            parcel.readInt();
                                            parcel2.writeNoException();
                                            parcel2.writeInt(0);
                                            return true;
                                        case 85:
                                            parcel.readInt();
                                            Rect rect5 = new Rect(0, 0, 0, 0);
                                            parcel2.writeNoException();
                                            AbstractC2209xt.b(parcel2, rect5);
                                            return true;
                                        default:
                                            switch (i) {
                                                case 101:
                                                    EditorInfo editorInfo = this.a;
                                                    str = editorInfo != null ? editorInfo.privateImeOptions : "";
                                                    parcel2.writeNoException();
                                                    parcel2.writeString(str);
                                                    return true;
                                                case 102:
                                                    EditorInfo editorInfo2 = this.a;
                                                    i3 = editorInfo2 != null ? editorInfo2.imeOptions : 0;
                                                    parcel2.writeNoException();
                                                    parcel2.writeInt(i3);
                                                    return true;
                                                case 103:
                                                    EditorInfo editorInfo3 = this.a;
                                                    i3 = editorInfo3 != null ? editorInfo3.inputType : 0;
                                                    parcel2.writeNoException();
                                                    parcel2.writeInt(i3);
                                                    return true;
                                                default:
                                                    Parcelable.Creator creator2 = Bundle.CREATOR;
                                                    switch (i) {
                                                        case 111:
                                                            int readInt2 = parcel.readInt();
                                                            HandlerC0398Pj handlerC0398Pj3 = this.i;
                                                            Message obtainMessage2 = handlerC0398Pj3.obtainMessage(201);
                                                            obtainMessage2.arg1 = readInt2;
                                                            handlerC0398Pj3.sendMessage(obtainMessage2);
                                                            parcel2.writeNoException();
                                                            return true;
                                                        case 112:
                                                            String readString = parcel.readString();
                                                            Bundle bundle = (Bundle) AbstractC2209xt.a(parcel, creator2);
                                                            if (bundle != null && (c1508mv = this.g) != null && (viewGroup = c1508mv.a.g.b) != null && (inputMethodManager = (InputMethodManager) viewGroup.getContext().getSystemService("input_method")) != null) {
                                                                inputMethodManager.sendAppPrivateCommand(viewGroup, readString, bundle);
                                                                if (bundle.getBoolean("showKeyboard")) {
                                                                    HandlerC0398Pj handlerC0398Pj4 = this.i;
                                                                    handlerC0398Pj4.sendMessage(handlerC0398Pj4.obtainMessage(301));
                                                                }
                                                            }
                                                            parcel2.writeNoException();
                                                            return true;
                                                        case 113:
                                                            HandlerC0398Pj handlerC0398Pj5 = this.i;
                                                            handlerC0398Pj5.sendMessage(handlerC0398Pj5.obtainMessage(302));
                                                            parcel2.writeNoException();
                                                            return true;
                                                        default:
                                                            switch (i) {
                                                                case 901:
                                                                    parcel.readString();
                                                                    Bundle bundle2 = (Bundle) AbstractC2209xt.a(parcel, creator2);
                                                                    parcel2.writeNoException();
                                                                    AbstractC2209xt.b(parcel2, bundle2);
                                                                    return true;
                                                                case 902:
                                                                    String readString2 = parcel.readString();
                                                                    Bundle bundle3 = (Bundle) AbstractC2209xt.a(parcel, creator2);
                                                                    HandlerC0398Pj handlerC0398Pj6 = this.i;
                                                                    Message obtainMessage3 = handlerC0398Pj6.obtainMessage(401);
                                                                    obtainMessage3.obj = readString2;
                                                                    obtainMessage3.setData(bundle3);
                                                                    handlerC0398Pj6.sendMessage(obtainMessage3);
                                                                    parcel2.writeNoException();
                                                                    AbstractC2209xt.b(parcel2, bundle3);
                                                                    return true;
                                                                case 903:
                                                                    this.h.a.getClass();
                                                                    parcel2.writeNoException();
                                                                    parcel2.writeInt(0);
                                                                    return true;
                                                                default:
                                                                    return super.onTransact(i, parcel, parcel2, i2);
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        parcel.readInt();
        PointF pointF = this.f == null ? new PointF() : new PointF(this.f);
        parcel2.writeNoException();
        AbstractC2209xt.b(parcel2, pointF);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
