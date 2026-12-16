package WV;

import android.util.Log;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EA implements A3 {
    @Override // WV.A3
    public final void a(C2285z3 c2285z3) {
        char c;
        int i;
        String str;
        EnumC2157x3 enumC2157x3;
        int i2 = c2285z3.i;
        char c2 = 6;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                c = 0;
                            } else {
                                c = 6;
                            }
                        } else {
                            c = 5;
                        }
                    } else {
                        c = 4;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 2;
            }
        } else {
            c = 1;
        }
        char c3 = 7;
        if (c == 0) {
            c = 7;
        }
        if ((c == 5 && Log.isLoggable("AppDoctorLogger", 6)) || Log.isLoggable("AppDoctorLogger", 4)) {
            StringBuilder sb = new StringBuilder("AppDoctorEvent<");
            if ((c2285z3.e & 1) != 0) {
                sb.append("package_name='");
                sb.append(c2285z3.f);
                sb.append("' ");
            }
            if ((c2285z3.e & 2) != 0) {
                sb.append("process_name='");
                sb.append(c2285z3.g);
                sb.append("' ");
            }
            sb.append("fix='");
            EnumC0454Rn b = EnumC0454Rn.b(c2285z3.h);
            if (b == null) {
                b = EnumC0454Rn.p;
            }
            sb.append(b.a());
            sb.append("' status='");
            int i3 = c2285z3.i;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 != 5) {
                                    i = 0;
                                } else {
                                    i = 6;
                                }
                            } else {
                                i = 5;
                            }
                        } else {
                            i = 4;
                        }
                    } else {
                        i = 3;
                    }
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            if (i == 0) {
                i = 7;
            }
            switch (AbstractC2244yQ.c(i)) {
                case 0:
                    str = "UNSPECIFIED";
                    break;
                case 1:
                    str = "PROPOSED";
                    break;
                case 2:
                    str = "COMPLETED";
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    str = "SKIPPED";
                    break;
                case 4:
                    str = "FAILED";
                    break;
                case 5:
                    str = "IN_PROGRESS";
                    break;
                case 6:
                    str = Integer.toString(AbstractC2221y3.a(i));
                    break;
                default:
                    str = Integer.toString(AbstractC2221y3.a(i));
                    break;
            }
            sb.append(str);
            sb.append("' entryPoint='");
            int i4 = c2285z3.j;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        enumC2157x3 = null;
                    } else {
                        enumC2157x3 = EnumC2157x3.d;
                    }
                } else {
                    enumC2157x3 = EnumC2157x3.c;
                }
            } else {
                enumC2157x3 = EnumC2157x3.b;
            }
            if (enumC2157x3 == null) {
                enumC2157x3 = EnumC2157x3.e;
            }
            sb.append(enumC2157x3.a());
            sb.append("'>");
            int i5 = c2285z3.i;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 != 5) {
                                    c2 = 0;
                                }
                            } else {
                                c2 = 5;
                            }
                        } else {
                            c2 = 4;
                        }
                    } else {
                        c2 = 3;
                    }
                } else {
                    c2 = 2;
                }
            } else {
                c2 = 1;
            }
            if (c2 != 0) {
                c3 = c2;
            }
            if (c3 == 5) {
                Log.e("AppDoctorLogger", sb.toString());
            } else {
                Log.i("AppDoctorLogger", sb.toString());
            }
        }
    }
}
