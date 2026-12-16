package WV;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.usagereporting.UsageReportingOptInOptions;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0866cx extends AbstractBinderC0597Xa implements InterfaceC0735av {
    public final /* synthetic */ C2183xT a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0866cx(C2183xT c2183xT) {
        super("com.google.android.gms.usagereporting.internal.IUsageReportingCallbacks");
        this.a = c2183xT;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.xL, java.lang.Object] */
    @Override // WV.InterfaceC0735av
    public final void A(Status status, UsageReportingOptInOptions usageReportingOptInOptions) {
        YG yg = new YG(usageReportingOptInOptions);
        ?? obj = new Object();
        obj.a = yg;
        IT.a(status, obj, this.a);
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                Status status = (Status) AbstractC0367Oe.a(parcel, Status.CREATOR);
                UsageReportingOptInOptions usageReportingOptInOptions = (UsageReportingOptInOptions) AbstractC0367Oe.a(parcel, UsageReportingOptInOptions.CREATOR);
                AbstractBinderC0597Xa.K(parcel);
                A(status, usageReportingOptInOptions);
                return true;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 4:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 5:
                Status status2 = (Status) AbstractC0367Oe.a(parcel, Status.CREATOR);
                AbstractBinderC0597Xa.K(parcel);
                l(status2);
                return true;
            case 6:
                parcel.createStringArrayList();
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 7:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 8:
                parcel.readInt();
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 9:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented");
            case 10:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented");
            case 11:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 12:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 13:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 14:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            case 15:
                AbstractBinderC0597Xa.K(parcel);
                throw new IllegalStateException("Not implemented.");
            default:
                return false;
        }
    }

    @Override // WV.InterfaceC0735av
    public void l(Status status) {
        throw new IllegalStateException("Not implemented.");
    }
}
